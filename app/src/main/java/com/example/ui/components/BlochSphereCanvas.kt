package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.example.data.model.QuantumState
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumRose
import com.example.ui.theme.QuantumViolet

@Composable
fun BlochSphereCanvas(
    state: QuantumState,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(260.dp)
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(16.dp))
            .padding(12.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = Math.min(size.width, size.height) * 0.38f

            // Outer sphere ring
            drawCircle(
                color = QuantumCyan.copy(alpha = 0.3f),
                radius = radius,
                center = center,
                style = Stroke(width = 2.dp.toPx())
            )

            // Equatorial ellipse
            drawOval(
                color = QuantumViolet.copy(alpha = 0.25f),
                topLeft = Offset(center.x - radius, center.y - radius * 0.35f),
                size = androidx.compose.ui.geometry.Size(radius * 2f, radius * 0.7f),
                style = Stroke(
                    width = 1.5.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                )
            )

            // Z-axis (North/South poles |0> / |1>)
            drawLine(
                color = Color.White.copy(alpha = 0.4f),
                start = Offset(center.x, center.y - radius * 1.2f),
                end = Offset(center.x, center.y + radius * 1.2f),
                strokeWidth = 1.5.dp.toPx()
            )

            // X-axis & Y-axis
            drawLine(
                color = Color.White.copy(alpha = 0.2f),
                start = Offset(center.x - radius * 1.2f, center.y),
                end = Offset(center.x + radius * 1.2f, center.y),
                strokeWidth = 1.dp.toPx()
            )

            // Bloch Vector Calculation
            // |psi> = cos(theta/2)|0> + e^(i phi) sin(theta/2)|1>
            val phi = state.phaseAngleRad
            val theta = Math.acos(state.alphaReal.coerceIn(-1f, 1f).toDouble()) * 2

            val vecX = radius * Math.sin(theta) * Math.cos(phi.toDouble())
            val vecY = radius * Math.sin(theta) * Math.sin(phi.toDouble()) * 0.35 // perspective compression
            val vecZ = radius * Math.cos(theta)

            val vectorEnd = Offset(
                (center.x + vecX).toFloat(),
                (center.y - vecZ + vecY).toFloat()
            )

            // Draw State Vector
            drawLine(
                color = QuantumCyan,
                start = center,
                end = vectorEnd,
                strokeWidth = 3.5.dp.toPx()
            )

            // Vector Tip Dot
            drawCircle(
                color = QuantumRose,
                radius = 6.dp.toPx(),
                center = vectorEnd
            )

            // Draw Phase Projection Arc
            val projection = Offset(vectorEnd.x, center.y + vecY.toFloat())
            drawLine(
                color = QuantumEmerald.copy(alpha = 0.6f),
                start = vectorEnd,
                end = projection,
                strokeWidth = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)
            )

            // Text labels for |0> and |1>
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = 28f
                typeface = android.graphics.Typeface.MONOSPACE
                isAntiAlias = true
            }

            drawContext.canvas.nativeCanvas.drawText("|0⟩", center.x + 12f, center.y - radius * 1.2f + 10f, paint)
            drawContext.canvas.nativeCanvas.drawText("|1⟩", center.x + 12f, center.y + radius * 1.2f, paint)
            
            paint.color = android.graphics.Color.CYAN
            paint.textSize = 22f
            drawContext.canvas.nativeCanvas.drawText("|ψ⟩", vectorEnd.x + 10f, vectorEnd.y - 10f, paint)
        }
    }
}
