package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MonorepoPackage
import com.example.ui.theme.QuantumAmber
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.theme.QuantumViolet
import com.example.ui.viewmodel.ChoromniusViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MonorepoExplorerScreen(
    viewModel: ChoromniusViewModel,
    modifier: Modifier = Modifier
) {
    val packages by viewModel.packages.collectAsState()
    val categoryFilter by viewModel.monorepoCategoryFilter.collectAsState()
    val searchQuery by viewModel.monorepoSearchQuery.collectAsState()
    val selectedPkg by viewModel.selectedPackage.collectAsState()

    val categories = listOf("All", "apps/", "packages/", "infra/", "models/", "Specialized")

    val filteredPackages = packages.filter { pkg ->
        val matchesCat = when (categoryFilter) {
            "All" -> true
            "Specialized" -> pkg.isSpecialized
            else -> pkg.category == categoryFilter
        }
        val matchesSearch = pkg.name.contains(searchQuery, ignoreCase = true) ||
                pkg.description.contains(searchQuery, ignoreCase = true)
        matchesCat && matchesSearch
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "MONOREPO ARCHITECTURE EXPLORER",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = QuantumCyan,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = "Extracted Sovereign Packages & Modules",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        // Search Bar
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.monorepoSearchQuery.value = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_monorepo_search"),
                placeholder = { Text("Search packages or dependencies...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = QuantumCyan) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.monorepoSearchQuery.value = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = QuantumCyan,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )
        }

        // Category Filter Chips
        item {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                categories.forEach { cat ->
                    val selected = categoryFilter == cat
                    FilterChip(
                        selected = selected,
                        onClick = { viewModel.monorepoCategoryFilter.value = cat },
                        label = { Text(cat, fontSize = 12.sp, fontFamily = FontFamily.Monospace) },
                        modifier = Modifier.testTag("chip_cat_$cat"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = QuantumCyan,
                            selectedLabelColor = Color.Black
                        )
                    )
                }
            }
        }

        // Package Cards
        items(filteredPackages, key = { it.id }) { pkg ->
            PackageCardItem(
                pkg = pkg,
                onClick = { viewModel.selectedPackage.value = pkg }
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Inspector Dialog
    selectedPkg?.let { pkg ->
        PackageInspectorDialog(
            pkg = pkg,
            onDismiss = { viewModel.selectedPackage.value = null }
        )
    }
}

@Composable
fun PackageCardItem(
    pkg: MonorepoPackage,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("package_card_${pkg.id}")
            .clickable { onClick() }
            .border(
                width = 1.dp,
                color = if (pkg.isSpecialized) QuantumAmber.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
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
                        imageVector = if (pkg.isSpecialized) Icons.Default.FolderSpecial else Icons.Default.Folder,
                        contentDescription = "Folder",
                        tint = if (pkg.isSpecialized) QuantumAmber else QuantumCyan,
                        modifier = Modifier.padding(end = 10.dp)
                    )
                    Column {
                        Text(
                            text = pkg.name,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = FontFamily.Monospace
                        )
                        Text(
                            text = "${pkg.category} • ${pkg.extractedPath}",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(QuantumCyan.copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = pkg.version,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = QuantumCyan,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = pkg.description,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${pkg.fileCount} files • ${pkg.lineCount} lines",
                    fontSize = 11.sp,
                    color = QuantumEmerald,
                    fontFamily = FontFamily.Monospace
                )

                if (pkg.dependencies.isNotEmpty()) {
                    Text(
                        text = "Deps: ${pkg.dependencies.joinToString(", ")}",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}

@Composable
fun PackageInspectorDialog(
    pkg: MonorepoPackage,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text(
                    text = pkg.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    color = QuantumCyan
                )
                Text(
                    text = "Package Inspector • ${pkg.category}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = pkg.description, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Extracted Target Path: ${pkg.extractedPath}",
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                    color = QuantumEmerald
                )
                Text(
                    text = "Version Identifier: ${pkg.version}",
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Total Code Files: ${pkg.fileCount}",
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Total Source Lines: ${pkg.lineCount}",
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace
                )
                if (pkg.dependencies.isNotEmpty()) {
                    Text(
                        text = "Monorepo Internal Dependencies:\n- " + pkg.dependencies.joinToString("\n- "),
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        color = QuantumViolet
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("btn_close_inspector")
            ) {
                Text("Close", color = QuantumCyan)
            }
        }
    )
}
