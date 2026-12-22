package com.zyvex.xnewera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF08090D)
private val Panel = Color(0xFF151821)
private val Accent = Color(0xFFFF304F)
private val Muted = Color(0xFF9AA3B2)

private data class ToolItem(val name: String, val description: String, val status: String = "PLANNED")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { XNewEraApp() }
    }
}

@Composable
private fun XNewEraApp() {
    val tools = listOf(
        ToolItem("Floating Crosshair", "Customizable screen reticle overlay"),
        ToolItem("ROG Gaming Dashboard", "XNE game control and monitoring panel"),
        ToolItem("Dynamic Island", "Live notification and media capsule"),
        ToolItem("Floating Apps", "Movable mini windows for supported tools"),
        ToolItem("Link File Downloader", "Download supported links and choose save folder"),
        ToolItem("Diagnostic Center", "Device checks and troubleshooting"),
        ToolItem("FPS Counter Overlay", "Optional in-game FPS display"),
        ToolItem("App Manager", "Installed apps and app information"),
        ToolItem("Storage Analyzer", "Storage usage and large-file overview"),
        ToolItem("Game Profile Manager", "Separate profiles for each game"),
        ToolItem("Battery Monitor", "Battery level, temperature and charging"),
        ToolItem("Update Center", "App and module version checks"),
        ToolItem("Module Store", "Browse and inspect XNE ZIP modules"),
        ToolItem("Game Launcher", "Manage game shortcuts"),
        ToolItem("Device Monitor", "RAM, temperature and network"),
        ToolItem("Resolution & DPI", "Display settings and restore"),
        ToolItem("Touch Tools", "Touch and sensor utilities"),
        ToolItem("Module Center", "Manage XNE ZIP modules"),
        ToolItem("Command Shell", "ADB and command tools"),
        ToolItem("Intelligence", "Guides and troubleshooting"),
        ToolItem("Settings", "App preferences")
    )

    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = Background) {
            Column(Modifier.padding(20.dp)) {
                Text("X NEW ERA", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                Text("GAMING & DEVICE CONTROL CENTER", color = Muted, fontSize = 11.sp)
                Spacer(Modifier.height(24.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("PERFORMANCE CENTER", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Your tools. One control center.", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        Text("Feature preview — system actions are not active yet.", color = Muted, fontSize = 13.sp)
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { },
                            colors = ButtonDefaults.buttonColors(containerColor = Accent),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("ONE-TAP BOOST · PREVIEW") }
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text("TOOLS & FEATURES", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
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
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(14.dp)) {
                                Text(item.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Spacer(Modifier.height(5.dp))
                                Text(item.description, color = Muted, fontSize = 11.sp)
                                Spacer(Modifier.height(9.dp))
                                Text(item.status, color = Accent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
