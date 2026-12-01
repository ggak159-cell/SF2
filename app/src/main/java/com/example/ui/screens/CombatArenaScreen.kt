package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

@Composable
fun CombatArenaScreen(modifier: Modifier = Modifier) {
    var playerHp by remember { mutableFloatStateOf(100f) }
    var opponentHp by remember { mutableFloatStateOf(100f) }
    var shadowEnergy by remember { mutableFloatStateOf(0f) }
    var battleLog by remember { mutableStateOf("Fight Started! Choose your attack.") }

    val infiniteTransition = rememberInfiniteTransition(label = "shadow")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Shadow Arena Simulation",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Shadow Warrior vs Titan",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Health & Energy Status
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Shadow (You): ${playerHp.toInt()}%", fontWeight = FontWeight.Bold)
                    Text("Titan (Boss): ${opponentHp.toInt()}%", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { playerHp / 100f },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { opponentHp / 100f },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = MaterialTheme.colorScheme.error,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Shadow Magic Energy", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    Text("${shadowEnergy.toInt()}%", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { shadowEnergy / 100f },
                    modifier = Modifier.fillMaxWidth().height(6.dp),
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Visual Arena Canvas
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Background grid / arena floor
                    drawLine(Color.Gray, Offset(0f, h * 0.75f), Offset(w, h * 0.75f), strokeWidth = 4f)

                    // Player (Shadow Silhouette)
                    drawCircle(Color.Black, radius = 35f * pulse, center = Offset(w * 0.3f, h * 0.6f))
                    drawRect(Color.Black, topLeft = Offset(w * 0.27f, h * 0.65f), size = androidx.compose.ui.geometry.Size(40f, 90f))

                    // Opponent (Titan Boss)
                    drawCircle(Color.Red, radius = 45f, center = Offset(w * 0.7f, h * 0.55f))
                    drawRect(Color.Red, topLeft = Offset(w * 0.65f, h * 0.62f), size = androidx.compose.ui.geometry.Size(60f, 100f))
                }

                // Battle Log Overlay
                Surface(
                    color = Color.Black.copy(alpha = 0.7f),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(12.dp)
                ) {
                    Text(
                        text = battleLog,
                        color = Color.White,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Action Controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val damage = Random.nextInt(8, 18).toFloat()
                    opponentHp = (opponentHp - damage).coerceAtLeast(0f)
                    shadowEnergy = (shadowEnergy + 15f).coerceAtMost(100f)
                    val perkProc = Random.nextFloat() < 0.2f
                    if (perkProc) {
                        opponentHp = (opponentHp - 10f).coerceAtLeast(0f)
                        battleLog = "Frenzy Proc! Dealt ${damage.toInt()} + 10 bonus damage!"
                    } else {
                        battleLog = "Slash attack dealt ${damage.toInt()} damage!"
                    }
                    if (opponentHp <= 0f) battleLog = "Victory! Titan defeated!"
                },
                enabled = opponentHp > 0f && playerHp > 0f,
                modifier = Modifier.weight(1f)
            ) {
                Text("Slash")
            }

            Button(
                onClick = {
                    val damage = Random.nextInt(12, 25).toFloat()
                    opponentHp = (opponentHp - damage).coerceAtLeast(0f)
                    shadowEnergy = (shadowEnergy + 20f).coerceAtMost(100f)
                    battleLog = "Heavy Kick dealt ${damage.toInt()} damage!"
                    if (opponentHp <= 0f) battleLog = "Victory! Titan defeated!"
                },
                enabled = opponentHp > 0f && playerHp > 0f,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("Kick")
            }

            Button(
                onClick = {
                    if (shadowEnergy >= 100f) {
                        opponentHp = (opponentHp - 45f).coerceAtLeast(0f)
                        shadowEnergy = 0f
                        battleLog = "SHADOW MAGIC BLAST! Dealt 45 massive damage!"
                        if (opponentHp <= 0f) battleLog = "Victory! Titan defeated!"
                    } else {
                        battleLog = "Not enough shadow energy! Need 100%."
                    }
                },
                enabled = opponentHp > 0f && playerHp > 0f && shadowEnergy >= 100f,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Icon(Icons.Default.FlashOn, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Blast")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = {
                playerHp = 100f
                opponentHp = 100f
                shadowEnergy = 0f
                battleLog = "Fight restarted. Choose your attack."
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset Fight")
        }
    }
}
