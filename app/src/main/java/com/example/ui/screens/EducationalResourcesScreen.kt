package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class EducationalArticle(
    val title: String,
    val category: String,
    val readTime: String,
    val content: String
)

@Composable
fun EducationalResourcesScreen(modifier: Modifier = Modifier) {
    val articles = listOf(
        EducationalArticle(
            title = "Introduction to Android APK Architecture & DEX Structure",
            category = "Core Fundamentals",
            readTime = "6 min read",
            content = """An Android Application Package (APK) is an archive file containing the compiled bytecode (classes.dex), application resources, AndroidManifest.xml, and native shared libraries (.so files). 

Key Educational Concepts (Read-Only):
1. DEX Bytecode: Android apps execute Dalvik Executable (DEX) bytecode within the Android Runtime (ART). Tools like jadx or apktool allow decompilation into Smali or Java for code analysis and security auditing.
2. Native Libraries: Performance-critical components, game engines (like Unity IL2CPP), and cryptography are often compiled as native C/C++ libraries located in lib/<abi>/libil2cpp.so.
3. Security & Integrity: Understanding APK internals helps security researchers identify vulnerabilities, analyze obfuscation techniques, and verify application integrity."""
        ),
        EducationalArticle(
            title = "Unity IL2CPP Mechanics & C# Metadata Recovery",
            category = "Advanced Analysis",
            readTime = "8 min read",
            content = """Unity's Intermediate Language to C++ (IL2CPP) backend converts C# intermediate language (IL) bytecode into native C++ source code before compiling it into a native shared library (libil2cpp.so).

Key Educational Concepts (Read-Only):
1. global-metadata.dat: Stores all class definitions, method names, field offsets, and type metadata required by the IL2CPP runtime.
2. Metadata Dumping: Tools parse global-metadata.dat alongside libil2cpp.so memory structures or symbol tables to reconstruct C# class definitions (e.g., dump.cs), enabling static code analysis of game logic, state machines, and combat loops.
3. RVA (Relative Virtual Address): Method offsets within the binary mapped in memory for disassembly and patching research."""
        ),
        EducationalArticle(
            title = "Ethical Reverse Engineering & Security Best Practices",
            category = "Ethics & Compliance",
            readTime = "5 min read",
            content = """Reverse engineering is an educational and analytical practice used for interoperability, security auditing, vulnerability research, and understanding software architecture.

Key Ethical Principles (Read-Only):
1. Educational Purpose: Analysis must be performed in controlled, non-production environments strictly for educational, academic, and security research.
2. Intellectual Property Respect: Decompiled code and proprietary assets remain the intellectual property of their respective creators. This application and its documentation serve solely as an offline reference tool.
3. Responsible Disclosure: Discoveries of software flaws or vulnerabilities should be reported responsibly to vendors."""
        ),
        EducationalArticle(
            title = "Combat Logic & State Machine Architecture in Unity Games",
            category = "Game Development",
            readTime = "7 min read",
            content = """Modern mobile action games rely on robust state machines and frame-based update loops to manage gameplay entities, AI behavior trees, and physics synchronization.

Key Educational Concepts (Read-Only):
1. FixedUpdate vs Update: Physics calculations and collision detection occur in fixed time intervals (FixedUpdate), whereas rendering and UI updates happen per frame (Update).
2. Entity Component System (ECS): Separating game data (Components) from game logic (Systems) optimizes performance across diverse mobile hardware architectures."""
        )
    )

    var selectedArticle by remember { mutableStateOf<EducationalArticle?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Educational Resources (Read-Only)",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "Academic & Technical Research Documentation",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "All articles are provided in read-only format for study and analysis.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
        }

        items(articles) { article ->
            Card(
                onClick = { selectedArticle = article },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Badge(containerColor = MaterialTheme.colorScheme.secondaryContainer) {
                            Text(article.category, fontSize = 11.sp, modifier = Modifier.padding(4.dp))
                        }
                        Text(article.readTime, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = article.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = article.content.take(120) + "...",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                        maxLines = 2
                    )
                }
            }
        }
    }

    selectedArticle?.let { article ->
        AlertDialog(
            onDismissRequest = { selectedArticle = null },
            title = {
                Column {
                    Text(article.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(article.category, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                }
            },
            text = {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp)
                ) {
                    item {
                        Text(
                            text = article.content,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedArticle = null }) {
                    Text("Close (Read-Only)")
                }
            }
        )
    }
}
