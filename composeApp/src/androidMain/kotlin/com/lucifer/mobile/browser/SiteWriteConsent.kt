package com.lucifer.mobile.browser

import android.content.Context
import java.net.URI
import java.util.Locale

/**
 * Per-site "writes allowed" grants for the interactive browser.
 *
 * The interactive WebView can post, message, buy and delete on the user's behalf. Re-asking on
 * every single click trains the user to tap through the sheet without reading it, which is worse
 * than useless. So the contract is: the first mutating action on a given host asks; once granted,
 * that host is remembered; every other host still asks. Revocation is one tap in the panel.
 *
 * Scope is the registrable host as typed by the user (lowercased, `www.` stripped). Subdomains are
 * separate grants on purpose: consenting to example.com says nothing about mail.example.com.
 *
 * A blank or unparsable host is never granted and never silently allowed — the caller must fall
 * back to asking.
 */
class SiteWriteConsent(context: Context) {

    private val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun isGranted(host: String?): Boolean {
        val key = keyFor(host) ?: return false
        return prefs.getBoolean(key, false)
    }

    fun grant(host: String?) {
        val key = keyFor(host) ?: return
        prefs.edit().putBoolean(key, true).apply()
    }

    fun revoke(host: String?) {
        val key = keyFor(host) ?: return
        prefs.edit().remove(key).apply()
    }

    fun grantedHosts(): Set<String> =
        prefs.all.keys.mapNotNull { it.removePrefix(KEY_PREFIX).takeIf(String::isNotBlank) }.toSet()

    private fun keyFor(host: String?): String? =
        host?.let { normalizeHost(it) }?.let { KEY_PREFIX + it }

    companion object {
        private const val PREFS = "lucifer_browser_consent"
        private const val KEY_PREFIX = "write:"

        /** Extract a normalized host from a URL, or null when there is none. */
        fun hostFor(url: String?): String? {
            if (url.isNullOrBlank()) return null
            return try {
                normalizeHost(URI(url.trim()).host)
            } catch (_: Exception) {
                null
            }
        }

        fun normalizeHost(host: String): String? {
            val h = host.trim().lowercase(Locale.US).removePrefix("www.").trimEnd('.')
            return h.ifBlank { null }
        }
    }
}
