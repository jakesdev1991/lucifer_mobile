package com.lucifer.mobile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lucifer.mobile.ui.theme.BlackCathedral
import com.lucifer.mobile.ui.theme.Morningstar
import com.lucifer.mobile.ui.theme.ShardShape

data class HubEntry(val id: Int, val label: String)

/**
 * Secondary chamfered tab row shown under the primary bar inside a hub (WORK / VAULT / TOOLS).
 *
 * Black Cathedral styling: obsidian strata, 1dp gilded hairline on the active shard, crimson
 * needle beneath the active label. Plain press-state swap, no animation loops — reduced-motion safe.
 * The row scrolls horizontally; a trailing spacer guarantees the last tab (e.g. AGENTS) is never
 * clipped by the viewport edge.
 */
@Composable
fun HubSelector(
    entries: List<HubEntry>,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val chipShape = remember { ShardShape(BlackCathedral.ChipCut) }

    Column(modifier = modifier.fillMaxWidth().background(
        Brush.verticalGradient(
            0f to BlackCathedral.MarbleDeep,
            1f to Morningstar.Obsidian
        )
    )) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        entries.forEach { entry ->
            val active = entry.id == selectedId
            Box(
                modifier = Modifier
                    .height(36.dp)
                    .clip(chipShape)
                    .background(
                        if (active) {
                            Brush.verticalGradient(
                                0f to Color(0xFF221C14),
                                0.55f to Color(0xFF171310),
                                1f to Color(0xFF100E0C)
                            )
                        } else {
                            Brush.verticalGradient(
                                0f to BlackCathedral.GlassMid,
                                1f to BlackCathedral.GlassLow
                            )
                        }
                    )
                    .border(
                        width = 1.dp,
                        brush = if (active) {
                            Brush.verticalGradient(
                                0f to BlackCathedral.FiligreeHi,
                                0.5f to BlackCathedral.HairlineGilded,
                                1f to Color(0x14C9A227)
                            )
                        } else {
                            Brush.verticalGradient(
                                0f to BlackCathedral.Hairline,
                                1f to Color(0x0AFFFFFF)
                            )
                        },
                        shape = chipShape
                    )
                    .clickable { onSelect(entry.id) }
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = entry.label.uppercase(),
                        style = Morningstar.overline(10).copy(
                            color = if (active) Morningstar.Gilded else Morningstar.Ash
                        )
                    )
                    // Active liturgical needle: a crimson thread under the lit label.
                    Box(
                        modifier = Modifier
                            .padding(top = 3.dp)
                            .width(if (active) 18.dp else 0.dp)
                            .height(1.dp)
                            .background(
                                if (active) Morningstar.Crimson else Color.Transparent
                            )
                    )
                }
            }
        }
        // Trailing spacer so the final tab is never flush against the clip edge.
        Spacer(modifier = Modifier.width(4.dp))
    }
    // Hairline shelf edge separating the hub rail from the panel below.
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(
                Brush.horizontalGradient(
                    0f to Color.Transparent,
                    0.12f to BlackCathedral.HairlineGilded,
                    0.5f to BlackCathedral.Hairline,
                    0.88f to BlackCathedral.HairlineGilded,
                    1f to Color.Transparent
                )
            )
    )
    }
}
