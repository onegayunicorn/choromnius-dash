package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CodeTerminal
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumViolet
import com.example.ui.viewmodel.ChoromniusViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AISynchronizationScreen(
    viewModel: ChoromniusViewModel,
    modifier: Modifier = Modifier
) {
    val promptInput by viewModel.aiPromptInput.collectAsState()
    val isAiLoading by viewModel.isAiLoading.collectAsState()
    val aiResponseText by viewModel.aiResponseText.collectAsState()
    val aiScripts by viewModel.aiScripts.collectAsState()

    val quickPrompts = listOf(
        "Optimize Quantum Coherence",
        "Chronos Temporal Flux Script",
        "HuggingFace CodexCoder Weights Sync",
        "Meta2-Mythos Symbolic Logic Patch"
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "HUGGINGFACE CODEXCODER AI SYNCHRONIZATION",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = QuantumCyan,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = "Sovereign Neural Script & Diagnostics Generator",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        // Quick Prompt Chips
        item {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                quickPrompts.forEach { qPrompt ->
                    OutlinedButton(
                        onClick = {
                            viewModel.aiPromptInput.value = qPrompt
                            viewModel.generateAiScriptOrDiagnostic(qPrompt)
                        },
                        modifier = Modifier.testTag("btn_quick_prompt_${qPrompt.take(10)}"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Quick AI Action",
                            tint = QuantumCyan,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Text(qPrompt, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }

        // Prompt Input & Generate Button
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f), RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = promptInput,
                        onValueChange = { viewModel.aiPromptInput.value = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_ai_prompt"),
                        placeholder = { Text("Ask CodexCoder AI to generate or optimize simulation code...") },
                        maxLines = 4,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = QuantumCyan,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { viewModel.generateAiScriptOrDiagnostic() },
                        enabled = !isAiLoading && promptInput.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_generate_ai_script"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = QuantumCyan)
                    ) {
                        if (isAiLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.padding(end = 8.dp),
                                color = MaterialTheme.colorScheme.onPrimary,
                                strokeWidth = 2.dp
                            )
                            Text("Synchronizing AI Weights...", fontWeight = FontWeight.Bold)
                        } else {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = "Generate",
                                modifier = Modifier.padding(end = 6.dp)
                            )
                            Text("Generate Script / Diagnostic", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Current AI Output Terminal
        if (aiResponseText.isNotBlank()) {
            item {
                Text(
                    text = "GENERATED AI SYNCHRONIZATION OUTPUT",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(modifier = Modifier.height(4.dp))
                CodeTerminal(
                    headerTitle = "CodexCoder-v4 :: Output Terminal",
                    contentCode = aiResponseText
                )
            }
        }

        // Previous Session Scripts
        if (aiScripts.isNotEmpty()) {
            item {
                Text(
                    text = "SYNCHRONIZED SCRIPT SNAPSHOTS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = FontFamily.Monospace
                )
            }

            items(aiScripts, key = { it.id }) { script ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .border(1.dp, QuantumViolet.copy(alpha = 0.3f), RoundedCornerShape(14.dp)),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Code,
                                    contentDescription = "Script",
                                    tint = QuantumEmerald,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Text(
                                    text = script.title,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = QuantumCyan,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                            Text(
                                text = script.status,
                                fontSize = 10.sp,
                                color = QuantumEmerald,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
