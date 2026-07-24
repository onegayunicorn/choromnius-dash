package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.BlochSphereCanvas
import com.example.ui.components.MetricGaugeCard
import com.example.ui.components.WaveformCanvas
import com.example.ui.theme.QuantumAmber
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumViolet
import com.example.ui.viewmodel.ChoromniusViewModel

@Composable
fun QuantumLabScreen(
    viewModel: ChoromniusViewModel,
    modifier: Modifier = Modifier
) {
    val qState by viewModel.quantumState.collectAsState()
    val isSimulating by viewModel.isSimulating.collectAsState()
    val presets by viewModel.presets.collectAsState()

    var showSaveDialog by remember { mutableStateOf(false) }
    var presetNameInput by remember { mutableStateOf("") }
    var presetDescInput by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "QUANTUM WORKBENCH & SUPERPOSITION LAB",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = QuantumCyan,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = "State Vector & Phase Interference Simulator",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        // Live Quantum State Telemetry Bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MetricGaugeCard(
                    title = "Epoch Index",
                    valueStr = "#${qState.epochIndex}",
                    unit = "",
                    accentColor = QuantumCyan,
                    modifier = Modifier.weight(1f)
                )
                MetricGaugeCard(
                    title = "Step Latency",
                    valueStr = String.format("%.2f", qState.stepLatencyNs),
                    unit = "ns",
                    accentColor = QuantumEmerald,
                    modifier = Modifier.weight(1f)
                )
                MetricGaugeCard(
                    title = "Entanglement",
                    valueStr = String.format("%.0f", qState.entanglementDegree * 100),
                    unit = "%",
                    accentColor = QuantumViolet,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Simulation Action Bar
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { viewModel.toggleSimulation() },
                        modifier = Modifier.testTag("btn_toggle_simulation"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = QuantumCyan)
                    ) {
                        Icon(
                            imageVector = if (isSimulating) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Toggle Simulation",
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Text(if (isSimulating) "Pause Run" else "Resume Run", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = { showSaveDialog = true },
                        modifier = Modifier.testTag("btn_save_preset"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = "Save Preset",
                            tint = QuantumEmerald,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Text("Save Preset", color = QuantumEmerald)
                    }
                }
            }
        }

        // Bloch Sphere Visualizer
        item {
            Text(
                text = "BLOCH SPHERICAL VECTOR (|ψ⟩ = cos(θ/2)|0⟩ + e^iφ sin(θ/2)|1⟩)",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontFamily = FontFamily.Monospace
            )
            Spacer(modifier = Modifier.height(4.dp))
            BlochSphereCanvas(state = qState)
        }

        // Waveform Interference Canvas
        item {
            Text(
                text = "QUANTUM WAVEFUNCTION INTERFERENCE PATTERN",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontFamily = FontFamily.Monospace
            )
            Spacer(modifier = Modifier.height(4.dp))
            WaveformCanvas(phaseRad = qState.phaseAngleRad, noiseRatio = qState.noiseRatioPercent)
        }

        // Qubit & Noise Sliders
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f), RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "ALLOCATED QUBITS: ${qState.qubitCount}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace,
                            color = QuantumCyan
                        )
                        Text(
                            text = "2^${qState.qubitCount} Hilbert Dimensions",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Slider(
                        value = qState.qubitCount.toFloat(),
                        onValueChange = { viewModel.setQubitCount(it.toInt()) },
                        valueRange = 8f..128f,
                        steps = 14,
                        modifier = Modifier.testTag("slider_qubits"),
                        colors = SliderDefaults.colors(thumbColor = QuantumCyan, activeTrackColor = QuantumCyan)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "SIMULATED NOISE: ${String.format("%.2f", qState.noiseRatioPercent)}%",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace,
                            color = QuantumAmber
                        )
                    }

                    Slider(
                        value = qState.noiseRatioPercent,
                        onValueChange = { viewModel.setNoiseRatio(it) },
                        valueRange = 0.01f..2.0f,
                        modifier = Modifier.testTag("slider_noise"),
                        colors = SliderDefaults.colors(thumbColor = QuantumAmber, activeTrackColor = QuantumAmber)
                    )
                }
            }
        }

        // Saved Presets List
        if (presets.isNotEmpty()) {
            item {
                Text(
                    text = "SAVED ROOM PRESETS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = FontFamily.Monospace
                )
            }

            items(presets, key = { it.id }) { preset ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .border(1.dp, QuantumViolet.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = preset.name,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = QuantumCyan,
                            fontFamily = FontFamily.Monospace
                        )
                        Text(
                            text = "${preset.qubitCount} Qubits • Target Coherence: ${preset.targetCoherence}%",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Save Preset Dialog
    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            title = { Text("Save Quantum Preset to Room DB", fontSize = 16.sp, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = presetNameInput,
                        onValueChange = { presetNameInput = it },
                        label = { Text("Preset Name") },
                        singleLine = true,
                        modifier = Modifier.testTag("input_preset_name")
                    )
                    OutlinedTextField(
                        value = presetDescInput,
                        onValueChange = { presetDescInput = it },
                        label = { Text("Description") },
                        singleLine = true,
                        modifier = Modifier.testTag("input_preset_desc")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.saveCurrentSimulationAsPreset(presetNameInput, presetDescInput)
                        showSaveDialog = false
                        presetNameInput = ""
                        presetDescInput = ""
                    },
                    modifier = Modifier.testTag("btn_confirm_save_preset"),
                    colors = ButtonDefaults.buttonColors(containerColor = QuantumCyan)
                ) {
                    Text("Save to DB")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSaveDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
