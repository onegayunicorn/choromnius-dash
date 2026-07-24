package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.sigil.CodexDataRepository
import com.example.data.sigil.KameaEngine
import com.example.data.sigil.PlanetaryHoursEngine
import com.example.data.sigil.SigilCrypto
import com.example.data.sigil.SigilEncryptedContainer
import com.example.ui.components.SigilCanvas
import com.example.ui.theme.HighDensityPrimary
import com.example.ui.theme.HighDensityPrimaryContainer
import com.example.ui.theme.QuantumAmber
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumViolet
import com.example.ui.viewmodel.ChoromniusViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SigilumConsoleScreen(
    viewModel: ChoromniusViewModel,
    modifier: Modifier = Modifier
) {
    val currentSigil by viewModel.currentSigil.collectAsState()
    val selectedPlanet by viewModel.selectedPlanet.collectAsState()
    val timelineHistory by viewModel.timelineHistory.collectAsState()
    val timelineStep by viewModel.timelineStep.collectAsState()
    val currentPhase by viewModel.currentPhase.collectAsState()

    var subTabState by remember { mutableIntStateOf(0) } // 0=Sigil Forge & Timeline, 1=Sigil Encryption, 2=Planetary Hours, 3=CodexΩ

    var inputSigilName by remember { mutableStateOf("Choromnius") }
    var inputPayloadToEncrypt by remember { mutableStateOf("Hermetic State Vector Secret Alpha-Omega") }

    var encryptedContainer by remember { mutableStateOf<SigilEncryptedContainer?>(null) }
    var decryptedTextResult by remember { mutableStateOf<String?>(null) }
    var cryptoErrorMsg by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "CHOROMNIUS SIGILUM CONSOLE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Hermetic Matrix & Symbolic Security Layer",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(HighDensityPrimaryContainer)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "HIGH DENSITY",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontFamily = FontFamily.Monospace
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Sub Navigation Bar
        TabRow(
            selectedTabIndex = subTabState,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[subTabState]),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        ) {
            Tab(
                selected = subTabState == 0,
                onClick = { subTabState = 0 },
                modifier = Modifier.testTag("tab_sigil_forge"),
                text = { Text("Forge & Timeline", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = subTabState == 1,
                onClick = { subTabState = 1 },
                modifier = Modifier.testTag("tab_sigil_crypto"),
                text = { Text("Encryption", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = subTabState == 2,
                onClick = { subTabState = 2 },
                modifier = Modifier.testTag("tab_planetary_hours"),
                text = { Text("Planetary Hours", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
            Tab(
                selected = subTabState == 3,
                onClick = { subTabState = 3 },
                modifier = Modifier.testTag("tab_codex_omega"),
                text = { Text("CodexΩ", fontSize = 11.sp, fontFamily = FontFamily.Monospace) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        when (subTabState) {
            0 -> {
                // Sigil Forge & Timeline View
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    // Planet Picker Row
                    item {
                        Text(
                            text = "PLANETARY KAMEA & ARCHETYPES",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = FontFamily.Monospace
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(KameaEngine.PLANETARY_CORRESPONDENCES) { p ->
                                val selected = p.planet == selectedPlanet
                                FilterChip(
                                    selected = selected,
                                    onClick = { viewModel.setPlanet(p.planet) },
                                    label = { Text("${p.symbol} ${p.planet} (${p.kameaSize}×${p.kameaSize})", fontSize = 11.sp, fontFamily = FontFamily.Monospace) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }
                    }

                    // Interactive Input & Forge Bar
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedTextField(
                                        value = inputSigilName,
                                        onValueChange = { inputSigilName = it },
                                        label = { Text("Sigil Name / Concept") },
                                        singleLine = true,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("input_sigil_name"),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(
                                        onClick = { viewModel.forgeSigil(inputSigilName, selectedPlanet) },
                                        modifier = Modifier.testTag("btn_forge_sigil"),
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                    ) {
                                        Icon(Icons.Default.AutoAwesome, contentDescription = "Forge", modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Forge")
                                    }
                                }
                            }
                        }
                    }

                    // Sigil Canvas & Gematria Details
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Canvas
                            Box(modifier = Modifier.weight(1f)) {
                                SigilCanvas(sigil = currentSigil)
                            }

                            // Gematria & Verification Badge
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(16.dp))
                                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "HERMETIC GEMATRIA",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = QuantumCyan,
                                    fontFamily = FontFamily.Monospace
                                )

                                currentSigil?.let { sig ->
                                    GematriaMetricRow("Standard Value", "${sig.gematria.standardValue}", QuantumAmber)
                                    GematriaMetricRow("Reduction", "${sig.gematria.reductionValue}", QuantumCyan)
                                    GematriaMetricRow("Mispar Gadol", "${sig.gematria.misparGadol}", QuantumViolet)

                                    val verification = KameaEngine.verifyKamea(KameaEngine.getKameaGrid(sig.planet))
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(QuantumEmerald.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                            .padding(6.dp)
                                    ) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = "Verified", tint = QuantumEmerald, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "Kamea Verified: Σ=${verification.second}",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = QuantumEmerald,
                                            fontFamily = FontFamily.Monospace
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Hermetic Timeline Morphing Section
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "HERMETIC TIMELINE MORPHING",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontFamily = FontFamily.Monospace
                                        )
                                        Text(
                                            text = "Step $timelineStep • Phase $currentPhase",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }

                                    Button(
                                        onClick = { viewModel.morphTimeline() },
                                        modifier = Modifier.testTag("btn_morph_timeline"),
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                    ) {
                                        Icon(Icons.Default.Refresh, contentDescription = "Morph", modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Morph Timeline")
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                // Timeline Steps Stack
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(timelineHistory) { entry ->
                                        Card(
                                            colors = CardDefaults.cardColors(
                                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                                            ),
                                            shape = RoundedCornerShape(10.dp),
                                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(10.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally
                                            ) {
                                                Text(
                                                    text = "Step #${entry.step}",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = QuantumCyan,
                                                    fontFamily = FontFamily.Monospace
                                                )
                                                Text(
                                                    text = entry.phase,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = "${entry.sigil.name}",
                                                    fontSize = 10.sp,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(24.dp)) }
                }
            }

            1 -> {
                // Symbolic Encryption View
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "SYMBOLIC SIGIL ENCRYPTION LAYER",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontFamily = FontFamily.Monospace
                                )
                                Text(
                                    text = "Derives 256-bit AES key material from active sigil gematria & kamea path.",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                OutlinedTextField(
                                    value = inputPayloadToEncrypt,
                                    onValueChange = { inputPayloadToEncrypt = it },
                                    label = { Text("Secret Payload String") },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("input_payload_encrypt"),
                                    singleLine = true,
                                    shape = RoundedCornerShape(10.dp)
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Button(
                                        onClick = {
                                            currentSigil?.let { sig ->
                                                encryptedContainer = SigilCrypto.encrypt(inputPayloadToEncrypt, sig)
                                                decryptedTextResult = null
                                                cryptoErrorMsg = null
                                            }
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_encrypt_payload"),
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                    ) {
                                        Icon(Icons.Default.Lock, contentDescription = "Encrypt", modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Encrypt Payload")
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            encryptedContainer?.let { container ->
                                                currentSigil?.let { sig ->
                                                    try {
                                                        decryptedTextResult = SigilCrypto.decrypt(container, sig)
                                                        cryptoErrorMsg = null
                                                    } catch (e: Exception) {
                                                        cryptoErrorMsg = e.message
                                                    }
                                                }
                                            }
                                        },
                                        enabled = encryptedContainer != null,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_decrypt_payload"),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Icon(Icons.Default.LockOpen, contentDescription = "Decrypt", modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Decrypt")
                                    }
                                }
                            }
                        }
                    }

                    // Encryption Container Result Card
                    encryptedContainer?.let { container ->
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "ENCRYPTED CONTAINER DATA",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = QuantumCyan,
                                        fontFamily = FontFamily.Monospace
                                    )

                                    GematriaMetricRow("Key Preview", container.derivedKeyPreview, QuantumAmber)
                                    GematriaMetricRow("Cipher Base64", container.cipherTextBase64, QuantumEmerald)
                                    GematriaMetricRow("IV Hex", container.ivHex, QuantumViolet)
                                    GematriaMetricRow("Sigil Signature", container.signatureHex, QuantumCyan)

                                    decryptedTextResult?.let { dec ->
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(QuantumEmerald.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                                .padding(8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(Icons.Default.CheckCircle, contentDescription = "OK", tint = QuantumEmerald)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = "Decrypted Output: \"$dec\"",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = QuantumEmerald,
                                                fontFamily = FontFamily.Monospace
                                            )
                                        }
                                    }

                                    cryptoErrorMsg?.let { err ->
                                        Text(
                                            text = "Error: $err",
                                            fontSize = 12.sp,
                                            color = Color.Red,
                                            fontFamily = FontFamily.Monospace
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(24.dp)) }
                }
            }

            2 -> {
                // Planetary Hours View
                val hoursList = remember { PlanetaryHoursEngine.getPlanetaryHoursForToday() }
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    item {
                        Text(
                            text = "CHALDEAN PLANETARY HOURS SCHEDULE (24-HR)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    items(hoursList) { slot ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    width = if (slot.isActive) 2.dp else 1.dp,
                                    color = if (slot.isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (slot.isActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = slot.planetSymbol,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (slot.isActive) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = "Hour #${slot.hourNumber} • ${slot.planetName}",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (slot.isActive) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "${slot.startTimeFormatted} - ${slot.endTimeFormatted} (${if (slot.isDayHour) "Day" else "Night"})",
                                            fontSize = 11.sp,
                                            color = if (slot.isActive) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                if (slot.isActive) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(MaterialTheme.colorScheme.primary)
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "ACTIVE HOUR",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            fontFamily = FontFamily.Monospace
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(24.dp)) }
                }
            }

            3 -> {
                // CodexΩ View
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    item {
                        Text(
                            text = "KCD2 ALCHEMY CODEX FOLIOS & 72 SHEM NAMES",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    items(CodexDataRepository.FOLIOS) { folio ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp)),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = folio.title,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontFamily = FontFamily.Monospace
                                )
                                Text(
                                    text = folio.contentsSummary,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    folio.elements.forEach { elem ->
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(elem, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Latin: ${folio.LatinInscription}",
                                    fontSize = 11.sp,
                                    color = QuantumAmber,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(24.dp)) }
                }
            }
        }
    }
}

@Composable
fun GematriaMetricRow(label: String, value: String, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = color,
            fontFamily = FontFamily.Monospace
        )
    }
}
