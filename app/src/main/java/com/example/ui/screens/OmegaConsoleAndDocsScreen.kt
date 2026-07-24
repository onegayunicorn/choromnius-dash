package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.TelemetryLog
import com.example.ui.components.CodeTerminal
import com.example.ui.theme.QuantumAmber
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumRose
import com.example.ui.theme.QuantumViolet
import com.example.ui.viewmodel.ChoromniusViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OmegaConsoleAndDocsScreen(
    viewModel: ChoromniusViewModel,
    modifier: Modifier = Modifier
) {
    val logs by viewModel.telemetryLogs.collectAsState()
    val levelFilter by viewModel.telemetryLevelFilter.collectAsState()
    val docsText = viewModel.ecosystemDocs

    var subTabState by remember { mutableIntStateOf(0) } // 0 = Telemetry Console, 1 = Documentation
    var commandInput by remember { mutableStateOf("") }

    val levels = listOf("ALL", "OMEGA", "INFO", "WARN", "AI_SYNC")

    val filteredLogs = logs.filter { log ->
        if (levelFilter == "ALL") true else log.level == levelFilter
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "OMEGA API & ECOSYSTEM DOCUMENTATION",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = QuantumCyan,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text = "Developer Console & Telemetry Stream",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Inner Sub Tabs
        TabRow(
            selectedTabIndex = subTabState,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = QuantumCyan,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[subTabState]),
                    color = QuantumCyan
                )
            }
        ) {
            Tab(
                selected = subTabState == 0,
                onClick = { subTabState = 0 },
                modifier = Modifier.testTag("subtab_console"),
                text = { Text("Omega Console", fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = subTabState == 1,
                onClick = { subTabState = 1 },
                modifier = Modifier.testTag("subtab_docs"),
                text = { Text("Ecosystem Docs", fontFamily = FontFamily.Monospace) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (subTabState == 0) {
            // Telemetry Console Tab
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                // CLI Command Input
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = commandInput,
                                onValueChange = { commandInput = it },
                                placeholder = { Text("Execute Omega command (e.g. omega status)...") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("input_cli_command"),
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = QuantumCyan,
                                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                                )
                            )
                            IconButton(
                                onClick = {
                                    viewModel.injectTestOmegaLog(commandInput)
                                    commandInput = ""
                                },
                                modifier = Modifier.testTag("btn_send_cli_command")
                            ) {
                                Icon(Icons.Default.Send, contentDescription = "Send Command", tint = QuantumCyan)
                            }
                        }
                    }
                }

                // Filter & Clear Row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            levels.forEach { lvl ->
                                val sel = levelFilter == lvl
                                FilterChip(
                                    selected = sel,
                                    onClick = { viewModel.telemetryLevelFilter.value = lvl },
                                    label = { Text(lvl, fontSize = 10.sp, fontFamily = FontFamily.Monospace) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = QuantumCyan,
                                        selectedLabelColor = Color.Black
                                    )
                                )
                            }
                        }

                        IconButton(
                            onClick = { viewModel.clearAllLogs() },
                            modifier = Modifier.testTag("btn_clear_logs")
                        ) {
                            Icon(Icons.Default.DeleteSweep, contentDescription = "Clear Logs", tint = QuantumRose)
                        }
                    }
                }

                // Log Items
                items(filteredLogs, key = { it.id }) { log ->
                    TelemetryLogCard(log = log)
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        } else {
            // Documentation Tab
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    CodeTerminal(
                        headerTitle = "CHOROMNIUS_ECOSYSTEM_DOCUMENTATION.md",
                        contentCode = docsText
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun TelemetryLogCard(log: TelemetryLog) {
    val levelColor = when (log.level) {
        "OMEGA" -> QuantumCyan
        "WARN" -> QuantumAmber
        "AI_SYNC" -> QuantumViolet
        else -> QuantumEmerald
    }

    val timeStr = SimpleDateFormat("HH:mm:ss.SSS", Locale.US).format(Date(log.timestampMs))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(10.dp)),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .padding(top = 4.dp, end = 10.dp)
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(levelColor)
            )
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "[${log.level}] ${log.engineName}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = levelColor,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = timeStr,
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = log.message,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontFamily = FontFamily.Monospace
                )
                if (log.rawPayload.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = log.rawPayload,
                        fontSize = 11.sp,
                        color = QuantumCyan.copy(alpha = 0.8f),
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}
