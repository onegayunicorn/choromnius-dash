package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.EngineState
import com.example.data.model.EngineStatus
import com.example.ui.components.CoherenceMeterBar
import com.example.ui.components.MetricGaugeCard
import com.example.ui.components.StateBadge
import com.example.ui.theme.QuantumAmber
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumRose
import com.example.ui.theme.QuantumViolet
import com.example.ui.viewmodel.ChoromniusViewModel

@Composable
fun EngineDashboardScreen(
    viewModel: ChoromniusViewModel,
    modifier: Modifier = Modifier
) {
    val engines by viewModel.engines.collectAsState()

    val activeEnginesCount = engines.count { it.state == EngineState.ONLINE || it.state == EngineState.QUANTUM_LOCK }
    val avgCoherence = if (engines.isNotEmpty()) engines.map { it.coherencePercent }.average().toFloat() else 99.9f
    val totalQubits = engines.sumOf { it.qubitsAllocated }
    val totalPowerMw = engines.sumOf { it.powerMw.toDouble() }.toFloat()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            // Hero Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, QuantumCyan.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.choromnius_hero_1784864560372),
                    contentDescription = "Choromnius Core Hero Banner",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xEE0B0E14))
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = "CHOROMNIUS MONOREPO v4.0.0",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = QuantumCyan,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "Sovereign Quantum Compute Engines",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        // Metrics Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricGaugeCard(
                    title = "Active Cores",
                    valueStr = "$activeEnginesCount/${engines.size}",
                    unit = "",
                    accentColor = QuantumCyan,
                    modifier = Modifier.weight(1f)
                )
                MetricGaugeCard(
                    title = "Avg Coherence",
                    valueStr = String.format("%.2f", avgCoherence),
                    unit = "%",
                    accentColor = QuantumEmerald,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricGaugeCard(
                    title = "Total Qubits",
                    valueStr = "$totalQubits",
                    unit = "qubits",
                    accentColor = QuantumViolet,
                    modifier = Modifier.weight(1f)
                )
                MetricGaugeCard(
                    title = "Power Draw",
                    valueStr = String.format("%.0f", totalPowerMw),
                    unit = "mW",
                    accentColor = QuantumRose,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Text(
                text = "ENGINE ECOSYSTEM CONTROLLER",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Engine Cards
        items(engines, key = { it.id }) { engine ->
            EngineItemCard(
                engine = engine,
                onToggleState = { viewModel.toggleEngineState(engine.id) },
                onClockChange = { viewModel.updateEngineClock(engine.id, it) },
                onQubitChange = { viewModel.updateEngineQubits(engine.id, it) },
                onRecalibrate = { viewModel.recalibrateEngine(engine.id) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun EngineItemCard(
    engine: EngineStatus,
    onToggleState: () -> Unit,
    onClockChange: (Float) -> Unit,
    onQubitChange: (Int) -> Unit,
    onRecalibrate: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("engine_card_${engine.id}")
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f), RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Memory,
                        contentDescription = "Engine Icon",
                        tint = QuantumCyan,
                        modifier = Modifier.padding(end = 10.dp)
                    )
                    Column {
                        Text(
                            text = engine.name,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = engine.subtitle,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                StateBadge(state = engine.state)
            }

            Spacer(modifier = Modifier.height(12.dp))

            CoherenceMeterBar(
                coherencePercent = engine.coherencePercent,
                label = "Coherence Ratio (${engine.fluxState})"
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "CLOCK FREQUENCY",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = String.format("%.1f GHz", engine.clockFreqGhz),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = QuantumCyan,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Slider(
                    value = engine.clockFreqGhz,
                    onValueChange = onClockChange,
                    valueRange = 5.0f..32.0f,
                    modifier = Modifier.width(140.dp),
                    colors = SliderDefaults.colors(
                        thumbColor = QuantumCyan,
                        activeTrackColor = QuantumCyan
                    )
                )

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "QUBITS",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "${engine.qubitsAllocated}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = QuantumEmerald,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onRecalibrate,
                    modifier = Modifier.testTag("btn_recalibrate_${engine.id}"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = QuantumAmber)
                ) {
                    Icon(
                        imageVector = Icons.Default.Autorenew,
                        contentDescription = "Recalibrate",
                        modifier = Modifier.padding(end = 4.dp)
                    )
                    Text("Recalibrate", fontSize = 12.sp)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (engine.state == EngineState.STANDBY) "POWER OFF" else "POWER ON",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (engine.state == EngineState.STANDBY) Color.Gray else QuantumCyan,
                        fontFamily = FontFamily.Monospace,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Switch(
                        checked = engine.state != EngineState.STANDBY,
                        onCheckedChange = { onToggleState() },
                        modifier = Modifier.testTag("switch_power_${engine.id}"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = QuantumCyan,
                            checkedTrackColor = QuantumCyan.copy(alpha = 0.3f)
                        )
                    )
                }
            }
        }
    }
}
