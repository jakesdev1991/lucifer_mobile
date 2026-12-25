package com.lucifer.mobile.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.lucifer.mobile.config.AppConfig
import com.lucifer.mobile.config.McpServerStore
import com.lucifer.mobile.omni_bridge.llm.NemotronClient
import com.lucifer.mobile.privilege.DhizukuBridge
import com.lucifer.mobile.privilege.LocalOwnerOps
import com.lucifer.mobile.privilege.PrivilegeGate
import com.lucifer.mobile.security.KeyVault
import com.lucifer.mobile.shizuku.ShizukuAccess
import com.lucifer.mobile.ui.effects.SigilRule
import com.lucifer.mobile.ui.effects.glassSurface
import com.lucifer.mobile.ui.theme.Morningstar
import com.lucifer.mobile.ui.theme.shard
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Black Cathedral cards for the pre-Pixel pages: keystore, LiteLLM routing,
 * owner-added MCP servers, and one-tap Shizuku/Dhizuku enablement.
 * Secrets are only ever shown masked (name + last 4); values are entered on
 * the device and stored through Android Keystore encryption.
 */

@Composable
private fun CathedralCard(title: String, icon: @Composable () -> Unit, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().glassSurface(shard(13.dp), Morningstar.Edge).padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            icon()
            Text(title, style = Morningstar.overline(10).copy(color = Morningstar.Bone),
                modifier = Modifier.padding(start = 12.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        SigilRule()
        Spacer(modifier = Modifier.height(10.dp))
        content()
    }
}

@Composable
private fun CathedralField(
    value: String, onChange: (String) -> Unit, placeholder: String,
    modifier: Modifier = Modifier.fillMaxWidth(), password: Boolean = false, singleLine: Boolean = true
) {
    TextField(
        value = value, onValueChange = onChange, modifier = modifier, singleLine = singleLine,
        maxLines = if (singleLine) 1 else 6,
        visualTransformation = if (password) PasswordVisualTransformation()
            else androidx.compose.ui.text.input.VisualTransformation.None,
        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
            keyboardType = if (password) KeyboardType.Password else KeyboardType.Text),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Morningstar.Void, unfocusedContainerColor = Morningstar.Void,
            focusedTextColor = Morningstar.Bone, unfocusedTextColor = Morningstar.Bone,
            cursorColor = Morningstar.Info, focusedIndicatorColor = Morningstar.Crimson,
            unfocusedIndicatorColor = Color.Transparent, disabledIndicatorColor = Color.Transparent
        ),
        placeholder = { Text(placeholder, color = Morningstar.Whisper) }
    )
}

@Composable
private fun CathedralButton(text: String, enabled: Boolean = true, onClick: () -> Unit) {
    Button(
        onClick = onClick, enabled = enabled,
        colors = ButtonDefaults.buttonColors(containerColor = Morningstar.Blood, contentColor = Morningstar.Bone)
    ) { Text(text, fontSize = 12.sp, fontFamily = Morningstar.Body, fontWeight = FontWeight.Bold) }
}

@Composable
private fun Body(text: String, color: Color = Morningstar.Ash) {
    Text(text, color = color, fontSize = 12.sp, fontFamily = Morningstar.Body)
}

// ── Keystore ────────────────────────────────────────────────────────────────

@Composable
fun KeystoreCard() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var entries by remember { mutableStateOf<List<KeyVault.Entry>>(emptyList()) }
    var name by remember { mutableStateOf("") }
    var value by remember { mutableStateOf("") }
    var bundle by remember { mutableStateOf("") }
    var passphrase by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }

    fun refresh() { scope.launch { entries = withContext(Dispatchers.IO) { KeyVault.list(context) } } }
    androidx.compose.runtime.LaunchedEffect(context) { refresh() }

    CathedralCard("KEYSTORE · NAMED KEYS", icon = {
        Icon(Icons.Filled.Lock, contentDescription = "Keystore", tint = Morningstar.Gilded, modifier = Modifier.size(24.dp))
    }) {
        Body("Keys are encrypted with an AES-256 Android Keystore key and shown masked — name and last 4 only. " +
            "MCP servers and other tools reference a key by name; the value never leaves the vault except to its destination.")
        Spacer(modifier = Modifier.height(8.dp))
        if (entries.isEmpty()) Body("No named keys yet.", Morningstar.Whisper)
        entries.forEach { entry ->
            Row(Modifier.fillMaxWidth().padding(vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("${entry.name}  ${entry.masked}", color = Morningstar.Bone,
                    fontSize = 12.sp, fontFamily = Morningstar.MonoTail)
                CathedralButton("DELETE") {
                    scope.launch {
                        withContext(Dispatchers.IO) { KeyVault.delete(context, entry.name) }
                        status = "Deleted ${entry.name}."; refresh()
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CathedralField(name, { name = it }, "Key name, e.g. outlook-nvidia-1", Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            CathedralField(value, { value = it }, "Key value (hidden)", Modifier.weight(1f), password = true)
            CathedralButton("ADD KEY", enabled = name.isNotBlank() && value.isNotBlank()) {
                scope.launch {
                    val ok = withContext(Dispatchers.IO) { KeyVault.put(context, name.trim(), value) }
                    status = if (ok) "Stored ${name.trim()}." else "Could not store — name must be letters/digits/._- and value non-empty."
                    if (ok) { name = ""; value = "" }
                    refresh()
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Body("Provisioning import — paste a JSON bundle on this device only. Plain: {\"name\":\"value\"}. " +
            "Encrypted: AES-GCM-PBKDF2 bundle plus its passphrase. Nothing is fetched or sent anywhere.")
        Spacer(modifier = Modifier.height(6.dp))
        CathedralField(bundle, { bundle = it }, "Paste bundle JSON", singleLine = false)
        Spacer(modifier = Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            CathedralField(passphrase, { passphrase = it }, "Passphrase (encrypted bundles only)",
                Modifier.weight(1f), password = true)
            CathedralButton("IMPORT", enabled = bundle.isNotBlank()) {
                scope.launch {
                    val result = withContext(Dispatchers.IO) { KeyVault.importBundle(context, bundle, passphrase) }
                    status = when {
                        result == null -> "Import failed — bundle unparsable or wrong passphrase. Nothing stored."
                        else -> "Imported ${result.first} key(s), skipped ${result.second}."
                    }
                    if (result != null) { bundle = ""; passphrase = "" }
                    refresh()
                }
            }
        }
        if (status.isNotBlank()) { Spacer(modifier = Modifier.height(6.dp)); Body(status, Morningstar.Gilded) }
    }
}

// ── LiteLLM routing order + test ────────────────────────────────────────────

@Composable
fun LiteLlmRoutingCard() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var orderText by remember {
        mutableStateOf((AppConfig.readText(context, AppConfig.LITELLM_MODEL_ORDER)
            ?: NemotronClient.DEFAULT_PROXY_ORDER.joinToString("\n")))
    }
    var status by remember { mutableStateOf("") }
    var testing by remember { mutableStateOf(false) }

    CathedralCard("LITELLM · MODEL ROUTING + TEST", icon = {
        Icon(Icons.Filled.Wifi, contentDescription = "LiteLLM routing", tint = Morningstar.Success, modifier = Modifier.size(24.dp))
    }) {
        Body("When the proxy URL above is set, models are tried in this order — one proxy alias per line. " +
            "First success wins; a dead proxy is reported, never silently bypassed to direct.")
        Spacer(modifier = Modifier.height(6.dp))
        CathedralField(orderText, { orderText = it }, "One alias per line", singleLine = false)
        Spacer(modifier = Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CathedralButton("SAVE ORDER") {
                val lines = orderText.lines().map { it.trim() }.filter { it.isNotEmpty() }
                val ok = if (lines.isEmpty()) AppConfig.delete(context, AppConfig.LITELLM_MODEL_ORDER)
                    else AppConfig.write(context, AppConfig.LITELLM_MODEL_ORDER, lines.joinToString("\n"))
                status = when {
                    !ok -> "SAVE FAILED"
                    lines.isEmpty() -> "Order cleared — built-in default applies."
                    else -> "Routing order saved (${lines.size} model(s))."
                }
            }
            CathedralButton(if (testing) "TESTING…" else "TEST CONNECTION", enabled = !testing) {
                testing = true
                scope.launch {
                    status = withContext(Dispatchers.IO) { NemotronClient(context).probeProxy() }
                    testing = false
                }
            }
        }
        if (status.isNotBlank()) { Spacer(modifier = Modifier.height(6.dp)); Body(status, Morningstar.Gilded) }
    }
}

// ── Add-MCP ─────────────────────────────────────────────────────────────────

@Composable
fun McpServersCard() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var servers by remember { mutableStateOf<List<McpServerStore.Server>>(emptyList()) }
    var name by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var keyRef by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }

    fun refresh() { scope.launch { servers = withContext(Dispatchers.IO) { McpServerStore.list(context) } } }
    androidx.compose.runtime.LaunchedEffect(context) { refresh() }

    CathedralCard("MCP SERVERS · ADD YOUR OWN", icon = {
        Icon(Icons.Filled.Build, contentDescription = "MCP servers", tint = Morningstar.Info, modifier = Modifier.size(24.dp))
    }) {
        Body("Saved to config/mcp_servers.json on this device. The auth field names a Keystore entry — " +
            "the secret itself is never written into the MCP config.")
        Spacer(modifier = Modifier.height(8.dp))
        if (servers.isEmpty()) Body("No owner-added MCP servers yet.", Morningstar.Whisper)
        servers.forEach { server ->
            Row(Modifier.fillMaxWidth().padding(vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(server.name, color = Morningstar.Bone, fontSize = 12.sp,
                        fontFamily = Morningstar.Body, fontWeight = FontWeight.Bold)
                    Text(server.url + if (server.keyRef.isNotBlank()) "  ·  key: ${server.keyRef} (masked in Keystore)" else "  ·  no auth key",
                        color = Morningstar.Ash, fontSize = 11.sp, fontFamily = Morningstar.MonoTail)
                }
                CathedralButton("REMOVE") {
                    scope.launch {
                        withContext(Dispatchers.IO) { McpServerStore.delete(context, server.name) }
                        status = "Removed ${server.name}."; refresh()
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        CathedralField(name, { name = it }, "Server name, e.g. lucifermcp")
        Spacer(modifier = Modifier.height(6.dp))
        CathedralField(url, { url = it }, "URL, e.g. http://100.x.y.z:8000/mcp")
        Spacer(modifier = Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            CathedralField(keyRef, { keyRef = it }, "Auth key name from Keystore (optional)", Modifier.weight(1f))
            CathedralButton("ADD MCP", enabled = name.isNotBlank() && url.isNotBlank()) {
                scope.launch {
                    val ok = withContext(Dispatchers.IO) {
                        McpServerStore.put(context, McpServerStore.Server(name, url, keyRef))
                    }
                    status = if (ok) "Saved ${name.trim()}." else "Could not save — check name, http(s) URL, and key name."
                    if (ok) { name = ""; url = ""; keyRef = "" }
                    refresh()
                }
            }
        }
        if (status.isNotBlank()) { Spacer(modifier = Modifier.height(6.dp)); Body(status, Morningstar.Gilded) }
    }
}

// ── One-tap Shizuku / Dhizuku / device-owner ────────────────────────────────

@Composable
fun PrivilegeEnableCard() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var shizuku by remember { mutableStateOf(ShizukuAccess.status()) }
    var dhizuku by remember { mutableStateOf(DhizukuBridge.status(context)) }
    var owner by remember { mutableStateOf(LocalOwnerOps.isOwner(context)) }
    var shizukuOn by remember { mutableStateOf(PrivilegeGate.shizukuEnabled(context)) }
    var ownerOn by remember { mutableStateOf(PrivilegeGate.ownerEnabled(context)) }
    var status by remember { mutableStateOf("") }

    fun refresh() {
        scope.launch {
            val s = withContext(Dispatchers.IO) { ShizukuAccess.status() }
            val d = withContext(Dispatchers.IO) { DhizukuBridge.status(context) }
            val o = withContext(Dispatchers.IO) { LocalOwnerOps.isOwner(context) }
            shizuku = s; dhizuku = d; owner = o
            shizukuOn = PrivilegeGate.shizukuEnabled(context)
            ownerOn = PrivilegeGate.ownerEnabled(context)
        }
    }
    // Return-state detection: coming back from Shizuku/Dhizuku/system screens re-reads reality.
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) refresh()
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    CathedralCard("SHIZUKU + DHIZUKU · ONE TAP", icon = {
        Icon(Icons.Filled.Build, contentDescription = "Privilege", tint = Morningstar.Warning, modifier = Modifier.size(24.dp))
    }) {
        SystemStatusRow("Shizuku", shizuku.message,
            if (shizuku.ready) Morningstar.Success else Morningstar.Warning)
        SystemStatusRow("Dhizuku", dhizuku.message,
            if (dhizuku.ready) Morningstar.Success else Morningstar.Warning)
        SystemStatusRow("Lucifer device/profile owner", if (owner) "YES" else "NO",
            if (owner) Morningstar.Success else Morningstar.Ash)
        Spacer(modifier = Modifier.height(6.dp))
        Body("One tap does everything Android lets an app do: flips Lucifer's own enable switch, " +
            "requests the Shizuku/Dhizuku grant, or opens the exact app screen that finishes it. " +
            "Two steps Android physically forces outside any app: first-time Wireless-debugging pairing " +
            "for Shizuku, and device-owner provisioning (fresh/reset device, or Dhizuku already holding it).")
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CathedralButton("ENABLE SHIZUKU") {
                PrivilegeGate.setShizukuEnabled(context, true); shizukuOn = true
                status = when {
                    shizuku.ready -> "Shizuku is on and granted. Done."
                    shizuku.binderAvailable -> {
                        ShizukuAccess.requestPermission()
                        "Grant dialog requested — approve it, then come back. Status re-reads itself."
                    }
                    ShizukuAccess.openShizuku(context) ->
                        "Opened Shizuku — tap Start there (pair Wireless debugging once if it asks), then come back."
                    else -> "Shizuku app not installed. Install it, then tap ENABLE again."
                }
                refresh()
            }
            CathedralButton("ENABLE DHIZUKU / OWNER") {
                PrivilegeGate.setOwnerEnabled(context, true); ownerOn = true
                status = when {
                    dhizuku.ready || owner -> "Device-owner path is on. Done."
                    dhizuku.installed && DhizukuBridge.requestPermission(context) ->
                        "Approval requested in Dhizuku — approve it, then come back. Status re-reads itself."
                    dhizuku.installed && DhizukuBridge.openApp(context) ->
                        "Opened Dhizuku — finish its setup / approve Lucifer there, then come back."
                    else -> "Dhizuku not installed. Either install Dhizuku and provision it as device owner, " +
                        "or provision Lucifer directly on a fresh/reset device: " +
                        "adb shell dpm set-device-owner com.lucifer.mobile/.privilege.LuciferDeviceAdmin"
                }
                refresh()
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Body("Allow Shizuku actions", Morningstar.Bone)
            Switch(checked = shizukuOn, onCheckedChange = {
                PrivilegeGate.setShizukuEnabled(context, it); shizukuOn = it
            })
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Body("Allow device-owner actions", Morningstar.Bone)
            Switch(checked = ownerOn, onCheckedChange = {
                PrivilegeGate.setOwnerEnabled(context, it); ownerOn = it
            })
        }
        Body("Switches default off and gate state-changing actions only; read-only status always shows. " +
            "No new Android permissions are requested by this page.", Morningstar.Whisper)
        if (status.isNotBlank()) { Spacer(modifier = Modifier.height(6.dp)); Body(status, Morningstar.Gilded) }
    }
}
