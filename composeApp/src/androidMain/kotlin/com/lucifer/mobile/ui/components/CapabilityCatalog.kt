package com.lucifer.mobile.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lucifer.mobile.ui.effects.SigilRule
import com.lucifer.mobile.ui.effects.cathedralBackdrop
import com.lucifer.mobile.ui.effects.glassSurface
import com.lucifer.mobile.ui.theme.BlackCathedral
import com.lucifer.mobile.ui.theme.Morningstar
import com.lucifer.mobile.ui.theme.shard

/**
 * Capability catalog: every capability the app exposes, grouped by user intent
 * (UI_DESIGN.md section 4.2).
 *
 * Honesty note: no capability currently reports live state into this screen.
 * Every entry is therefore labeled UNVERIFIED. Do not upgrade a label to
 * READY/RUNNING here without wiring a real signal — a catalog that guesses
 * state is worse than one that admits it does not know.
 */

private data class CatalogEntry(val name: String, val description: String)
private data class CatalogGroup(val intent: String, val entries: List<CatalogEntry>)

private val CATALOG: List<CatalogGroup> = listOf(
    CatalogGroup("THINK", listOf(
        CatalogEntry("Chat and deep reasoning", "Full assistant conversation with reasoning controls."),
        CatalogEntry("Four Horsemen council", "Conquest / War / Famine / Death multi-perspective deliberation."),
        CatalogEntry("Omega Theory corpus", "Offline knowledge base access."),
        CatalogEntry("Research and source reading", "Read and summarize sources."),
        CatalogEntry("Surface awareness and device facts", "What the device can see and do right now."),
        CatalogEntry("Reasoning trace and confidence", "Inspect how a conclusion was reached.")
    )),
    CatalogGroup("OPERATE", listOf(
        CatalogEntry("Local terminal", "Run commands on this device."),
        CatalogEntry("Termux execution and PTY", "Interactive shell sessions."),
        CatalogEntry("Linux VM over SSH", "Commands on the configured desktop VM."),
        CatalogEntry("Shizuku shell", "Elevated shell via Shizuku when granted."),
        CatalogEntry("Floating terminal companion", "Terminal overlay over other apps."),
        CatalogEntry("App launcher and Settings shortcuts", "Open installed apps and Android Settings pages.")
    )),
    CatalogGroup("BUILD", listOf(
        CatalogEntry("Workflow blueprints", "Reusable multi-step task templates."),
        CatalogEntry("Local website staging", "Stage and preview a site locally."),
        CatalogEntry("API starter staging", "Scaffold a new API service."),
        CatalogEntry("Recovery-assisted debugging", "Guided fault isolation with checkpoints."),
        CatalogEntry("Formal verification workflow", "Lean 4 verification run from the device."),
        CatalogEntry("Task review and reflection", "Post-task review and recorded lessons.")
    )),
    CatalogGroup("REMEMBER", listOf(
        CatalogEntry("Local conversation memory", "On-device memory with search."),
        CatalogEntry("Drive-backed memory", "Retrieval from Drive when configured."),
        CatalogEntry("Learned skills", "Skills distilled from past sessions."),
        CatalogEntry("Reference skill library", "Bundled reference skills."),
        CatalogEntry("Soul and agent files", "Agent identity and configuration documents.")
    )),
    CatalogGroup("RESEARCH", listOf(
        CatalogEntry("Read-only browser", "Browse pages without script execution."),
        CatalogEntry("Interactive WebView", "Full browser mode; warns and confirms first."),
        CatalogEntry("Heartbeat research drafts", "Background research produced by heartbeat runs."),
        CatalogEntry("Recovery research with citations", "Cited research during recovery flows.")
    )),
    CatalogGroup("PROTECT", listOf(
        CatalogEntry("Tor transport selection", "Route traffic over Tor when available."),
        CatalogEntry("Network OFF / egress kill switch", "Hard-stop all app egress."),
        CatalogEntry("Egress ledger", "Record of what left the device."),
        CatalogEntry("Privacy diagnostics", "Inspect permission and exposure state."),
        CatalogEntry("Biometric gate and owner actions", "Owner-only actions behind biometrics."),
        CatalogEntry("Shizuku / Dhizuku status", "Elevated-access daemon status."),
        CatalogEntry("World / managed profile", "Managed-profile boundary and status.")
    )),
    CatalogGroup("VERIFY", listOf(
        CatalogEntry("Lean verification server", "Remote Lean 4 check via the configured endpoint."),
        CatalogEntry("Source preparation and pinned review", "Pin a commit before verifying."),
        CatalogEntry("check / sorry / axioms / build / gates / verify", "Individual verification operations."),
        CatalogEntry("Verification logs and quota", "Run history, quota, endpoint and key scopes.")
    )),
    CatalogGroup("ASSETS", listOf(
        CatalogEntry("EVM wallet creation", "Create address and look up native balance."),
        CatalogEntry("Supported chains and wallet status", "Which chains and wallets are configured."),
        CatalogEntry("No-send / no-recovery-export warning", "This wallet cannot send funds and keys cannot be exported for recovery.")
    ))
)

@Composable
fun CapabilityCatalog(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .cathedralBackdrop()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("CAPABILITY CATALOG", style = Morningstar.overline(11).copy(color = Morningstar.Gilded))
            Text("THE INDEX", style = Morningstar.overline(8).copy(color = Morningstar.Smoke))
        }
        SigilRule()
        Text(
            "State labels are UNVERIFIED until each capability reports live state. Nothing here is executable from this screen.",
            color = Morningstar.GildedDim,
            fontSize = 11.sp
        )
        CATALOG.forEach { group ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .glassSurface(shape = shard(BlackCathedral.PanelCut), accent = BlackCathedral.HairlineGilded)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    group.intent,
                    style = Morningstar.overline(11).copy(color = Morningstar.Gilded, letterSpacing = 3.sp)
                )
                SigilRule(color = BlackCathedral.HairlineGilded)
                group.entries.forEach { entry ->
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp)
                    ) {
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                entry.name,
                                color = Morningstar.Bone,
                                fontSize = 13.sp,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                "UNVERIFIED",
                                style = Morningstar.overline(7).copy(color = Morningstar.GildedDim)
                            )
                        }
                        Text(entry.description, color = Morningstar.Ash, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
