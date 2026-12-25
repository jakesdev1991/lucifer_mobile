package com.lucifer.mobile.browser

import android.content.Context
import android.util.Base64
import com.lucifer.mobile.security.SecretStore
import org.json.JSONObject

/**
 * Per-site login vault for the interactive browser.
 *
 * One SecretStore file per host under `credentials/sites/`, each holding `{host, username, password}`
 * as AES-256-GCM ciphertext under the app's Android Keystore key. The plaintext password exists only
 * in memory for the moment it is typed into the page. Nothing here is exported, logged, or synced.
 *
 * The interactive browser is the only consumer. Passwords are filled into the page on explicit user
 * action and are never submitted automatically — submitting is the site's button or a consented CLICK.
 */
class SiteCredentialStore(private val context: Context) {

    data class Entry(val host: String, val username: String)

    fun list(): List<Entry> =
        (dir().listFiles { file -> file.isFile && file.name.endsWith(".cred") } ?: emptyArray())
            .mapNotNull { file -> read(file)?.let { Entry(it.getString("host"), it.getString("username")) } }
            .sortedBy { it.host }

    fun has(host: String): Boolean =
        normalize(host)?.let { java.io.File(context.filesDir, rel(it)).isFile } ?: false

    /** Returns (username, password) for [host], or null. Decrypts on demand; callers must not log it. */
    fun credentials(host: String): Pair<String, String>? {
        val key = normalize(host) ?: return null
        val json = SecretStore.read(context, rel(key)) ?: return null
        return runCatching {
            val obj = JSONObject(json)
            obj.getString("username") to obj.getString("password")
        }.getOrNull()
    }

    fun save(host: String, username: String, password: String): Boolean {
        val key = normalize(host) ?: return false
        if (username.isBlank() || password.isBlank()) return false
        val json = JSONObject()
            .put("host", key)
            .put("username", username)
            .put("password", password)
            .toString()
        return SecretStore.write(context, rel(key), json)
    }

    fun delete(host: String) {
        normalize(host)?.let { SecretStore.delete(context, rel(it)) }
    }

    private fun read(file: java.io.File): JSONObject? =
        runCatching { JSONObject(SecretStore.read(context, "credentials/sites/${file.name}") ?: "") }.getOrNull()

    private fun dir() = java.io.File(context.filesDir, "credentials/sites")

    private fun rel(host: String): String {
        val name = Base64.encodeToString(host.toByteArray(Charsets.UTF_8), Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)
        return "credentials/sites/$name.cred"
    }

    private fun normalize(host: String): String? = SiteWriteConsent.normalizeHost(host)
}
