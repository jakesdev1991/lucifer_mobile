package com.lucifer.mobile.security

import android.content.Context

/**
 * First-launch provisioning: if a provisioning bundle asset is present in
 * this build, seed its keys into [KeyVault] exactly once, then never again.
 * The bundle is a build-time artifact, gitignored and never committed.
 * WARNING: anything in an APK asset is extractable by anyone holding the
 * APK. This build is for the owner device only; do not distribute it.
 */
object FirstRunProvisioning {
    private const val PREFS = "provisioning"
    private const val DONE = "seeded_v1"
    private const val ASSET = "provisioning.json"

    fun seedIfNeeded(context: Context) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (prefs.getBoolean(DONE, false)) return
        val text = try {
            context.assets.open(ASSET).bufferedReader().use { it.readText() }
        } catch (e: Exception) {
            null
        }
        if (text != null) {
            KeyVault.importBundle(context, text, "")
        }
        prefs.edit().putBoolean(DONE, true).apply()
    }
}
