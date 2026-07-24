package com.example.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Adjust
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.screens.AISynchronizationScreen
import com.example.ui.screens.EngineDashboardScreen
import com.example.ui.screens.MonorepoExplorerScreen
import com.example.ui.screens.OmegaConsoleAndDocsScreen
import com.example.ui.screens.QuantumLabScreen
import com.example.ui.screens.SigilumConsoleScreen
import com.example.ui.theme.ChoromniusTheme
import com.example.ui.theme.QuantumCyan
import com.example.ui.theme.QuantumEmerald
import com.example.ui.viewmodel.AppTab
import com.example.ui.viewmodel.ChoromniusViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChoromniusApp(
    viewModel: ChoromniusViewModel = viewModel()
) {
    val currentTab by viewModel.selectedTab.collectAsState()

    ChoromniusTheme(darkTheme = true) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.choromnius_icon_1784864547689),
                                contentDescription = "Choromnius Core Emblem",
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .border(1.dp, MaterialTheme.colorScheme.primary, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "CHOROMNIUS",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(QuantumEmerald.copy(alpha = 0.2f))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                    .border(1.dp, QuantumEmerald.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
                            ) {
                                Text(
                                    text = "v4.0.0",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = QuantumEmerald,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground
                    )
                )
            },
            bottomBar = {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    AppTab.entries.forEach { tab ->
                        val selected = currentTab == tab
                        val icon = when (tab) {
                            AppTab.ENGINES -> Icons.Default.Memory
                            AppTab.MONOREPO -> Icons.Default.Folder
                            AppTab.QUANTUM_LAB -> Icons.Default.Adjust
                            AppTab.SIGILUM -> Icons.Default.Key
                            AppTab.AI_SYNC -> Icons.Default.AutoAwesome
                            AppTab.OMEGA_DOCS -> Icons.Default.Terminal
                        }

                        NavigationBarItem(
                            selected = selected,
                            onClick = { viewModel.selectedTab.value = tab },
                            modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}"),
                            icon = { Icon(imageVector = icon, contentDescription = tab.title) },
                            label = {
                                Text(
                                    text = tab.title,
                                    fontSize = 9.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MaterialTheme.colorScheme.background)
            ) {
                when (currentTab) {
                    AppTab.ENGINES -> EngineDashboardScreen(viewModel = viewModel)
                    AppTab.MONOREPO -> MonorepoExplorerScreen(viewModel = viewModel)
                    AppTab.QUANTUM_LAB -> QuantumLabScreen(viewModel = viewModel)
                    AppTab.SIGILUM -> SigilumConsoleScreen(viewModel = viewModel)
                    AppTab.AI_SYNC -> AISynchronizationScreen(viewModel = viewModel)
                    AppTab.OMEGA_DOCS -> OmegaConsoleAndDocsScreen(viewModel = viewModel)
                }
            }
        }
    }
}

