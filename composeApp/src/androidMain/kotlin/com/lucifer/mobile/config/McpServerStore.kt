package com.lucifer.mobile.config

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * Owner-added MCP servers, persisted as one JSON file via [AppConfig]
 * (atomic writes). The auth secret itself is never in this file: [keyRef]
 * names a [com.lucifer.mobile.security.KeyVault] entry, resolved at call time.
 */
object McpServerStore {
    private val FILE get() = AppConfig.MCP_SERVERS
    private val NAME = Regex("^[A-Za-z0-9][A-Za-z0-9._-]{0,63}$")

    data class Server(val name: String, val url: String, val keyRef: String)

    fun list(context: Context): List<Server> {
        val raw = AppConfig.readText(context, FILE) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).mapNotNull { i ->
                val o = arr.optJSONObject(i) ?: return@mapNotNull null
                val name = o.optString("name"); val url = o.optString("url")
                if (name.isBlank() || url.isBlank()) null
                else Server(name, url, o.optString("keyRef"))
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun valid(server: Server): Boolean =
        NAME.matches(server.name.trim()) &&
            (server.url.trim().startsWith("http://") || server.url.trim().startsWith("https://")) &&
            (server.keyRef.isBlank() || NAME.matches(server.keyRef.trim()))

    /** Add or replace by name. False when invalid or the write fails. */
    fun put(context: Context, server: Server): Boolean {
        val clean = Server(server.name.trim(), server.url.trim(), server.keyRef.trim())
        if (!valid(clean)) return false
        return save(context, list(context).filterNot { it.name == clean.name } + clean)
    }

    fun delete(context: Context, name: String): Boolean =
        save(context, list(context).filterNot { it.name == name })

    private fun save(context: Context, servers: List<Server>): Boolean {
        if (servers.isEmpty()) return AppConfig.delete(context, FILE)
        val arr = JSONArray()
        servers.sortedBy { it.name.lowercase() }.forEach { s ->
            arr.put(JSONObject().put("name", s.name).put("url", s.url).put("keyRef", s.keyRef))
        }
        return AppConfig.write(context, FILE, arr.toString())
    }
}
