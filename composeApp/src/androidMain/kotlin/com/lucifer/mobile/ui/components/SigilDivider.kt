package com.lucifer.mobile.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.lucifer.mobile.ui.theme.BlackCathedral
import com.lucifer.mobile.ui.theme.Morningstar

/**
 * Reusable sigil divider (UI_DESIGN.md §3.4): a thin hairline interrupted by a small
 * eight-point star mark. Additive component; does not replace any existing divider.
 *
 * @param accent mark color; defaults to gilded (identity). Pass Crimson for live/alert seams.
 */
@Composable
fun SigilDivider(
    modifier: Modifier = Modifier,
    accent: Color = Morningstar.Gilded,
    lineColor: Color = BlackCathedral.Hairline,
    markRadius: Dp = 5.dp,
    height: Dp = 18.dp
) {
    Canvas(modifier = modifier.fillMaxWidth().height(height)) {
        val cy = size.height / 2f
        val cx = size.width / 2f
        val mark = markRadius.toPx()
        val gap = mark + 6.dp.toPx()

        // Hairlines either side of the mark
        drawLine(lineColor, Offset(0f, cy), Offset(cx - gap, cy), strokeWidth = BlackCathedral.Stroke.toPx())
        drawLine(lineColor, Offset(cx + gap, cy), Offset(size.width, cy), strokeWidth = BlackCathedral.Stroke.toPx())

        // Eight-point star (two superimposed squares rotated 45°)
        val star = Path().apply {
            for (i in 0 until 8) {
                val outer = if (i % 2 == 0) mark else mark * 0.42f
                val angle = Math.toRadians((i * 45.0) - 90.0)
                val x = cx + (outer * kotlin.math.cos(angle)).toFloat()
                val y = cy + (outer * kotlin.math.sin(angle)).toFloat()
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
            close()
        }
        drawPath(star, color = accent, style = Stroke(width = 1.2f))
        drawCircle(accent.copy(alpha = 0.9f), radius = 1.4.dp.toPx(), center = Offset(cx, cy))
    }
}
