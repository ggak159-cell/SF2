package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

enum class Screen(val title: String, val icon: ImageVector) {
    OVERVIEW("Overview", Icons.Default.Info),
    CLASSES("Classes", Icons.Default.Code),
    ARENA("Arena", Icons.Default.PlayArrow),
    AI("AI Analyst", Icons.Default.SmartToy),
    PERKS("Perks", Icons.Default.Star),
    RESOURCES("Resources", Icons.Default.MenuBook),
    LICENSE("License & Policy", Icons.Default.Gavel)
}

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var currentScreen by remember { mutableStateOf(Screen.OVERVIEW) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text("SF2 Combat Hub & MIT Policy") },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    },
                    bottomBar = {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            listOf(
                                Screen.OVERVIEW,
                                Screen.CLASSES,
                                Screen.ARENA,
                                Screen.AI,
                                Screen.PERKS,
                                Screen.RESOURCES,
                                Screen.LICENSE
                            ).forEach { screen ->
                                NavigationBarItem(
                                    icon = { Icon(screen.icon, contentDescription = screen.title) },
                                    label = { Text(screen.title, maxLines = 1) },
                                    selected = currentScreen == screen,
                                    onClick = { currentScreen = screen }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (currentScreen) {
                            Screen.OVERVIEW -> OverviewScreen()
                            Screen.CLASSES -> ClassExplorerScreen()
                            Screen.ARENA -> CombatArenaScreen()
                            Screen.AI -> AiAnalystScreen()
                            Screen.PERKS -> PerksScreen()
                            Screen.RESOURCES -> EducationalResourcesScreen()
                            Screen.LICENSE -> MitLicensePolicyScreen()
                        }
                    }
                }
            }
        }
    }
}
