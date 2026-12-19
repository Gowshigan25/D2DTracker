package com.d2dtracker.presentation.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * The D2D Tracker brand mark: a concentric "target" ring with an amber
 * achievement dot and checkmark in the centre — used on the launcher icon,
 * splash screen, and anywhere else the brand needs to show up in-app.
 */
@Composable
fun AppLogo(
    modifier: Modifier = Modifier,
    size: androidx.compose.ui.unit.Dp = 96.dp,
    ringColor: Color = Color.White,
    gapColor: Color = Color(0xFF1A237E),
    accentColor: Color = Color(0xFFE65100)
) {
    Canvas(modifier = modifier.size(size)) {
        val radius = this.size.minDimension / 2f
        val center = androidx.compose.ui.geometry.Offset(this.size.width / 2f, this.size.height / 2f)

        // Outer ring
        drawCircle(color = ringColor, radius = radius, center = center)
        drawCircle(color = gapColor, radius = radius * 0.78f, center = center)
        drawCircle(color = ringColor, radius = radius * 0.55f, center = center)

        // Accent achievement dot
        val dotRadius = radius * 0.25f
        drawCircle(color = accentColor, radius = dotRadius, center = center)

        // Checkmark inside the dot
        val checkColor = Color.White
        val strokeWidth = dotRadius * 0.34f
        val p1 = androidx.compose.ui.geometry.Offset(center.x - dotRadius * 0.45f, center.y + dotRadius * 0.02f)
        val p2 = androidx.compose.ui.geometry.Offset(center.x - dotRadius * 0.08f, center.y + dotRadius * 0.4f)
        val p3 = androidx.compose.ui.geometry.Offset(center.x + dotRadius * 0.55f, center.y - dotRadius * 0.45f)
        drawLine(color = checkColor, start = p1, end = p2, strokeWidth = strokeWidth, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        drawLine(color = checkColor, start = p2, end = p3, strokeWidth = strokeWidth, cap = androidx.compose.ui.graphics.StrokeCap.Round)
    }
}
