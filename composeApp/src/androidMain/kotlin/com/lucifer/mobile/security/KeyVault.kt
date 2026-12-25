package com.lucifer.mobile.security

import android.content.Context
import android.util.Base64
import org.json.JSONObject
import java.io.File
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

/**
 * Named keys on top of [SecretStore] (AES-256 Android Keystore, GCM).
 *
 * Each key lives at `keys/<name>.txt`, encrypted at rest. The UI only ever sees
 * name + last 4 characters; values are read back solely by code that presents
 * them to their destination (e.g. an MCP auth header).
 *
 * Provisioning is on-device entry only: the owner pastes a bundle in Settings.
 * Two bundle shapes are accepted:
 *  - plain:     {"name": "value", ...}  or  {"keys": {"name": "value", ...}}
 *  - encrypted: {"v":1,"alg":"AES-GCM-PBKDF2","salt":b64,"iv":b64,"ct":b64}
 *    where ct decrypts (PBKDF2-HMAC-SHA256, 210k rounds, passphrase typed on
 *    the device) to the plain shape. Nothing secret ships in the APK or repo.
 */
object KeyVault {
    private const val DIR = "keys"
    private val NAME = Regex("^[A-Za-z0-9][A-Za-z0-9._-]{0,63}$")

    data class Entry(val name: String, val masked: String)

    fun validName(name: String): Boolean = NAME.matches(name.trim())

    private fun path(name: String) = "$DIR/${name.trim()}.txt"

    fun list(context: Context): List<Entry> {
        val dir = File(context.filesDir, DIR)
        val files = dir.listFiles { f -> f.isFile && f.name.endsWith(".txt") } ?: return emptyList()
        return files.mapNotNull { f ->
            val name = f.name.removeSuffix(".txt")
            if (!validName(name)) return@mapNotNull null
            val value = SecretStore.read(context, path(name)) ?: return@mapNotNull null
            Entry(name, mask(value))
        }.sortedBy { it.name.lowercase() }
    }

    fun mask(value: String): String =
        if (value.length <= 4) "••••" else "••••" + value.takeLast(4)

    fun put(context: Context, name: String, value: String): Boolean {
        if (!validName(name) || value.isBlank()) return false
        return SecretStore.write(context, path(name), value.trim())
    }

    fun get(context: Context, name: String): String? =
        if (validName(name)) SecretStore.read(context, path(name))?.trim()?.takeIf { it.isNotEmpty() } else null

    fun delete(context: Context, name: String) {
        if (validName(name)) SecretStore.delete(context, path(name))
    }

    /** Import a pasted bundle. Returns (imported, skipped) or null if unparsable. */
    fun importBundle(context: Context, text: String, passphrase: String): Pair<Int, Int>? {
        val root = try { JSONObject(text.trim()) } catch (_: Exception) { return null }
        val plain: JSONObject = if (root.optString("alg") == "AES-GCM-PBKDF2") {
            if (passphrase.isEmpty()) return null
            val decrypted = decryptBundle(root, passphrase) ?: return null
            try { JSONObject(decrypted) } catch (_: Exception) { return null }
        } else root
        val keys = plain.optJSONObject("keys") ?: plain
        var imported = 0
        var skipped = 0
        val names = keys.keys()
        while (names.hasNext()) {
            val name = names.next()
            val value = keys.optString(name, "")
            if (put(context, name, value)) imported++ else skipped++
        }
        return imported to skipped
    }

    private fun decryptBundle(root: JSONObject, passphrase: String): String? = try {
        val salt = Base64.decode(root.getString("salt"), Base64.DEFAULT)
        val iv = Base64.decode(root.getString("iv"), Base64.DEFAULT)
        val ct = Base64.decode(root.getString("ct"), Base64.DEFAULT)
        val spec = PBEKeySpec(passphrase.toCharArray(), salt, 210_000, 256)
        val keyBytes = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, SecretKeySpec(keyBytes, "AES"), GCMParameterSpec(128, iv))
        cipher.doFinal(ct).toString(Charsets.UTF_8)
    } catch (_: Exception) {
        null
    }

    /** Encrypt a plain bundle for transport; used by tests/docs, passphrase never stored. */
    fun encryptBundle(plainJson: String, passphrase: String): String {
        val random = SecureRandom()
        val salt = ByteArray(16).also { random.nextBytes(it) }
        val spec = PBEKeySpec(passphrase.toCharArray(), salt, 210_000, 256)
        val keyBytes = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, SecretKeySpec(keyBytes, "AES"))
        val ct = cipher.doFinal(plainJson.toByteArray(Charsets.UTF_8))
        return JSONObject()
            .put("v", 1).put("alg", "AES-GCM-PBKDF2")
            .put("salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            .put("iv", Base64.encodeToString(cipher.iv, Base64.NO_WRAP))
            .put("ct", Base64.encodeToString(ct, Base64.NO_WRAP))
            .toString()
    }
}
