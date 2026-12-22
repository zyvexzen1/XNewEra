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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { XNewEraApp() }
    }
}

@Composable
private fun XNewEraApp() {
    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = Background) {
            Column(Modifier.padding(20.dp)) {
                Text("X NEW ERA", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                Text("GAMING & DEVICE CONTROL CENTER", color = Muted, fontSize = 11.sp)
                Spacer(Modifier.height(24.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(18.dp)) {
                        Text("PERFORMANCE CENTER", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Ready when you are.", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        Text("Device optimization tools in one place.", color = Muted, fontSize = 13.sp)
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = { }, colors = ButtonDefaults.buttonColors(containerColor = Accent), shape = RoundedCornerShape(12.dp)) { Text("ONE-TAP BOOST") }
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text("TOOLS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.height(10.dp))
                val tools = listOf(
                    "Game Launcher" to "Manage game shortcuts",
                    "Device Monitor" to "RAM, battery and temperature",
                    "Resolution & DPI" to "Display settings and restore",
                    "Touch Tools" to "Touch and sensor utilities",
                    "Module Center" to "Manage XNE ZIP modules",
                    "Command Shell" to "ADB and command tools",
                    "Intelligence" to "Guides and troubleshooting",
                    "Settings" to "App preferences"
                )
                LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(tools) { item ->
                        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp)) {
                                Text(item.first, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Spacer(Modifier.height(5.dp))
                                Text(item.second, color = Muted, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
