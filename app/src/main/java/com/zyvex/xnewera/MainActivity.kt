package com.zyvex.xnewera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val Background = Color(0xFF080A10)
private val Panel = Color(0xFF141925)
private val PanelLight = Color(0xFF1B2332)
private val Accent = Color(0xFFFF3155)
private val Cyan = Color(0xFF35D8F2)
private val Muted = Color(0xFF929DB0)

private data class ToolItem(val symbol: String, val name: String, val description: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { XNewEraApp() }
    }
}

@Composable
private fun XNewEraApp() {
    var showLoading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(2400)
        showLoading = false
    }

    val tools = listOf(
        ToolItem("⌖", "Floating Crosshair", "Custom screen reticle"),
        ToolItem("ROG", "ROG Gaming Panel", "Gaming control dashboard"),
        ToolItem("◉", "Dynamic Island", "Live alerts and media capsule"),
        ToolItem("▣", "Floating Apps", "Movable mini windows"),
        ToolItem("↓", "Link Downloader", "Download and choose save folder"),
        ToolItem("⌁", "FPS Overlay", "On-screen frame-rate display"),
        ToolItem("⌕", "Diagnostic Center", "Device checks and help"),
        ToolItem("▤", "App Manager", "Installed app information"),
        ToolItem("▦", "Storage Analyzer", "Storage usage overview"),
        ToolItem("ゲーム", "Game Profiles", "Individual game presets"),
        ToolItem("ϟ", "Battery Monitor", "Battery and temperature"),
        ToolItem("↻", "Update Center", "App and module updates"),
        ToolItem("⬡", "Module Store", "Browse XNE ZIP modules"),
        ToolItem("▶", "Game Launcher", "Your game shortcuts"),
        ToolItem("◫", "Device Monitor", "RAM, temperature and network"),
        ToolItem("▧", "Resolution & DPI", "Display settings and restore"),
        ToolItem("✣", "Touch Tools", "Touch and sensor utilities"),
        ToolItem("⌘", "Command Shell", "ADB and command tools"),
        ToolItem("✦", "XNE Intelligence", "Guides and troubleshooting"),
        ToolItem("⚙", "Settings", "App preferences")
    )

    MaterialTheme {
        if (showLoading) {
            LoadingScreen()
        } else Surface(Modifier.fillMaxSize(), color = Background) {
            Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("X NEW ERA", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 1.4.sp)
                        Text("GAMING CONTROL SYSTEM", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                    Surface(color = Color(0xFF202A38), shape = RoundedCornerShape(50)) {
                        Text("BETA PREVIEW", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp))
                    }
                }

                Spacer(Modifier.height(18.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(
                        Modifier
                            .background(Brush.linearGradient(listOf(Color(0xFF392033), Color(0xFF172B42), Color(0xFF121925))))
                            .padding(20.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = Color(0x44FF3155), shape = RoundedCornerShape(8.dp)) {
                                Text("XNE / PERFORMANCE", color = Color(0xFFFF8DA2), fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp))
                            }
                            Spacer(Modifier.weight(1f))
                            Surface(color = Color(0x332DD8F2), shape = CircleShape, modifier = Modifier.size(9.dp)) {}
                        }
                        Spacer(Modifier.height(14.dp))
                        Text("YOUR GAME.\nYOUR CONTROL.", color = Color.White, fontSize = 27.sp, lineHeight = 31.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.height(7.dp))
                        Text("All your gaming tools in one place.", color = Color(0xFFB8C4D4), fontSize = 12.sp)
                        Spacer(Modifier.height(17.dp))
                        Button(
                            onClick = { },
                            colors = ButtonDefaults.buttonColors(containerColor = Accent),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("✦   ONE-TAP BOOST", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                        }
                        Text("Preview only · optimization actions are not active yet", color = Color(0xFF9BA8BA), fontSize = 9.sp)
                    }
                }

                Spacer(Modifier.height(16.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickStat("DEVICE", "OPPO A5x", Modifier.weight(1f))
                    QuickStat("MODE", "READY", Modifier.weight(1f))
                    QuickStat("TOOLS", "20+", Modifier.weight(1f))
                }

                Spacer(Modifier.height(20.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("CONTROL CENTER", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text("Choose a tool to explore", color = Muted, fontSize = 11.sp)
                    }
                    Text("ALL FEATURES", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
                Spacer(Modifier.height(10.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(tools) { item ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Panel),
                            shape = RoundedCornerShape(17.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(13.dp)) {
                                Surface(color = PanelLight, shape = RoundedCornerShape(11.dp)) {
                                    Text(item.symbol, color = Cyan, fontSize = 17.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp))
                                }
                                Spacer(Modifier.height(10.dp))
                                Text(item.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp, lineHeight = 15.sp)
                                Spacer(Modifier.height(4.dp))
                                Text(item.description, color = Muted, fontSize = 10.sp, lineHeight = 13.sp)
                                Spacer(Modifier.height(9.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(color = Color(0x33FF3155), shape = CircleShape, modifier = Modifier.size(6.dp)) {}
                                    Spacer(Modifier.size(5.dp))
                                    Text("COMING SOON", color = Color(0xFFFF8297), fontSize = 8.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.7.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun LoadingScreen() {
    val transition = androidx.compose.animation.core.rememberInfiniteTransition(label = "xne-loader")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            animation = androidx.compose.animation.core.tween(1250, easing = androidx.compose.animation.core.LinearEasing)
        ),
        label = "ring-rotation"
    )
    val progress by androidx.compose.animation.core.animateFloatAsState(
        targetValue = 1f,
        animationSpec = androidx.compose.animation.core.tween(2200),
        label = "loading-progress"
    )

    Surface(Modifier.fillMaxSize(), color = Background) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 42.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(116.dp)) {
                CircularProgressIndicator(
                    modifier = Modifier.fillMaxSize().rotate(rotation),
                    color = Accent,
                    trackColor = PanelLight,
                    strokeWidth = 3.dp
                )
                Surface(
                    modifier = Modifier.size(78.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = Panel
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("X", color = Cyan, fontSize = 43.sp, fontWeight = FontWeight.Black)
                    }
                }
            }
            Spacer(Modifier.height(27.dp))
            Text("X NEW ERA", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
            Spacer(Modifier.height(6.dp))
            Text("GAMING CONTROL SYSTEM", color = Muted, fontSize = 9.sp, letterSpacing = 2.2.sp)
            Spacer(Modifier.height(34.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(3.dp),
                color = Accent,
                trackColor = PanelLight
            )
            Spacer(Modifier.height(12.dp))
            Text("INITIALIZING EXPERIENCE...", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
            Spacer(Modifier.height(8.dp))
            Text("PLEASE WAIT", color = Muted, fontSize = 8.sp, letterSpacing = 1.5.sp)
        }
    }
}

@Composable
private fun QuickStat(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Column(Modifier.padding(horizontal = 11.dp, vertical = 10.dp)) {
            Text(label, color = Muted, fontSize = 8.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Spacer(Modifier.height(4.dp))
            Text(value, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}
