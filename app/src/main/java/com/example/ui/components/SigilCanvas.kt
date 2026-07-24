package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.data.sigil.ForgedSigil
import com.example.ui.theme.HighDensityOutline
import com.example.ui.theme.HighDensityPrimary
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumViolet

@Composable
fun SigilCanvas(
    sigil: ForgedSigil?,
    modifier: Modifier = Modifier,
    accentColor: Color = QuantumCyan,
    showGrid: Boolean = true
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
            .padding(12.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            val gridLines = sigil?.kameaSize ?: 3

            // Draw Kamea Grid Lines
            if (showGrid) {
                val stepX = width / gridLines
                val stepY = height / gridLines

                for (i in 1 until gridLines) {
                    // Vertical
                    drawLine(
                        color = HighDensityOutline.copy(alpha = 0.35f),
                        start = Offset(i * stepX, 0f),
                        end = Offset(i * stepX, height),
                        strokeWidth = 1.dp.toPx()
                    )
                    // Horizontal
                    drawLine(
                        color = HighDensityOutline.copy(alpha = 0.35f),
                        start = Offset(0f, i * stepY),
                        end = Offset(width, i * stepY),
                        strokeWidth = 1.dp.toPx()
                    )
                }
            }

            // If sigil exists, draw Agrippa path
            if (sigil != null && sigil.points.isNotEmpty()) {
                val points = sigil.points.map { pt ->
                    Offset(pt.x * width, pt.y * height)
                }

                val path = Path()
                path.moveTo(points[0].x, points[0].y)

                for (i in 1 until points.size) {
                    path.lineTo(points[i].x, points[i].y)
                }

                // Draw Path line
                drawPath(
                    path = path,
                    color = accentColor,
                    style = Stroke(
                        width = 3.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )

                // Start Circle on First Node
                drawCircle(
                    color = QuantumEmerald,
                    radius = 7.dp.toPx(),
                    center = points[0]
                )
                drawCircle(
                    color = Color.White,
                    radius = 3.dp.toPx(),
                    center = points[0]
                )

                // Intermediary nodes
                for (i in 1 until points.size - 1) {
                    drawCircle(
                        color = accentColor,
                        radius = 4.dp.toPx(),
                        center = points[i]
                    )
                }

                // End Bar / Terminal on Last Node
                if (points.size > 1) {
                    val lastPt = points.last()
                    val prevPt = points[points.size - 2]
                    val dx = lastPt.x - prevPt.x
                    val dy = lastPt.y - prevPt.y
                    val len = Math.hypot(dx.toDouble(), dy.toDouble()).toFloat()

                    if (len > 0f) {
                        val perpX = (-dy / len) * 12.dp.toPx()
                        val perpY = (dx / len) * 12.dp.toPx()

                        drawLine(
                            color = QuantumViolet,
                            start = Offset(lastPt.x - perpX, lastPt.y - perpY),
                            end = Offset(lastPt.x + perpX, lastPt.y + perpY),
                            strokeWidth = 4.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }
    }
}
