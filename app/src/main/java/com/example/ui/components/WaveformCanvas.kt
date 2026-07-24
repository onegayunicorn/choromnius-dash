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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumViolet

@Composable
fun WaveformCanvas(
    phaseRad: Float,
    noiseRatio: Float,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(140.dp)
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(16.dp))
            .padding(8.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val midY = height / 2f

            // Baseline
            drawLine(
                color = Color.White.copy(alpha = 0.15f),
                start = Offset(0f, midY),
                end = Offset(width, midY),
                strokeWidth = 1.dp.toPx()
            )

            val pathPrimary = Path()
            val pathSecondary = Path()

            pathPrimary.moveTo(0f, midY)
            pathSecondary.moveTo(0f, midY)

            val points = 100
            val dx = width / points

            for (i in 0..points) {
                val x = i * dx
                val angle = (i * 0.12f) + phaseRad
                
                // Add controlled quantum noise
                val noise = (Math.random().toFloat() - 0.5f) * noiseRatio * 40f
                
                val y1 = midY + Math.sin(angle.toDouble()).toFloat() * (height * 0.35f) + noise
                val y2 = midY + Math.cos((angle * 1.5f).toDouble()).toFloat() * (height * 0.25f) - noise

                if (i == 0) {
                    pathPrimary.moveTo(x, y1)
                    pathSecondary.moveTo(x, y2)
                } else {
                    pathPrimary.lineTo(x, y1)
                    pathSecondary.lineTo(x, y2)
                }
            }

            drawPath(
                path = pathSecondary,
                color = QuantumViolet.copy(alpha = 0.6f),
                style = Stroke(width = 2.dp.toPx())
            )

            drawPath(
                path = pathPrimary,
                color = QuantumCyan,
                style = Stroke(width = 2.5.dp.toPx())
            )
        }
    }
}
