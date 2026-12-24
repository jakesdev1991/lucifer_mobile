package com.lucifer.mobile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lucifer.mobile.ui.theme.Morningstar

data class HubEntry(val id: Int, val label: String)

/**
 * Secondary chip row shown under the primary tab bar when a hub tab
 * (WORK / VAULT / TOOLS) is selected. Each chip selects a surface inside
 * the hub. Plain color-swap selection; no animation (reduced-motion safe).
 */
@Composable
fun HubSelector(
    entries: List<HubEntry>,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(Morningstar.Obsidian)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        entries.forEach { entry ->
            val active = entry.id == selectedId
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (active) Morningstar.Gilded else Morningstar.GlassRaised)
                    .clickable { onSelect(entry.id) }
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = entry.label.uppercase(),
                    color = if (active) Morningstar.Obsidian else Morningstar.Gilded,
                    fontSize = 11.sp,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
