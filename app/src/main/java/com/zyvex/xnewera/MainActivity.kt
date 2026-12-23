package com.zyvex.xnewera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF070B13)
private val Panel = Color(0xFF111B2A)
private val Panel2 = Color(0xFF19283A)
private val Blue = Color(0xFF168BFF)
private val Cyan = Color(0xFF38D9F5)
private val Muted = Color(0xFF91A3B8)
private data class Tool(val icon: String, val title: String, val detail: String, val group: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(7, 11, 19)
        window.navigationBarColor = android.graphics.Color.rgb(7, 11, 19)
        setContent { XNewEraApp() }
    }
}

@Composable
private fun XNewEraApp() {
    val tools = listOf(
        Tool("♫", "X Music Player", "Pemutar musik lokal dan kontrol media", "Media"),
        Tool("◉", "Dynamic Island", "Panel notifikasi dan media", "Overlay"),
        Tool("▱", "Floating Windows", "Panel pintasan mengambang", "Overlay"),
        Tool("FPS", "FPS Monitor", "Pantau FPS jika perangkat mengizinkan", "Gaming"),
        Tool("⌖", "Crosshair", "Overlay visual yang dapat diatur", "Gaming"),
        Tool("🎮", "Game Profiles", "Profil dan pintasan tiap game", "Gaming"),
        Tool("ϟ", "Game Booster", "Mode performa sesuai kemampuan perangkat", "Gaming"),
        Tool("◌", "Ping Monitor", "Pantau ping, jitter, dan packet loss", "Network"),
        Tool("⇅", "Network Monitor", "Kecepatan jaringan dan penggunaan data", "Network"),
        Tool("▣", "Resolution & DPI", "Pengaturan layar dan pemulihan", "Display"),
        Tool("✣", "Touch Tools", "Tes multi-touch dan sensor sentuh", "Display"),
        Tool("◈", "Gyroscope", "Tes dan pantau sensor giroskop", "Display"),
        Tool("♨", "X Cooler", "Pantau suhu dan beban perangkat", "System"),
        Tool("▤", "Battery Monitor", "Status baterai dan pengisian", "System"),
        Tool("▦", "Device Info", "RAM, penyimpanan, Android, dan kernel", "System"),
        Tool("⬡", "X Module Store", "Katalog dan pengelola modul ZIP", "Modules"),
        Tool("⌘", "Shizuku / ADB", "Status koneksi dan panduan izin", "System"),
        Tool("⏱", "Focus Mode", "Mode Gaming, Study, dan Work", "System")
    )
    val groups = listOf("All", "Gaming", "Media", "Overlay", "Display", "Network", "System", "Modules")
    var selectedGroup by remember { mutableStateOf("All") }
    var selectedTool by remember { mutableStateOf<Tool?>(null) }
    var selectedTab by remember { mutableStateOf("Home") }
    val visible = tools.filter { selectedGroup == "All" || it.group == selectedGroup }

    MaterialTheme(colorScheme = darkColorScheme(primary = Blue, secondary = Cyan, background = Bg, surface = Panel)) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.weight(1f)) {
                        Text("X NEW ERA", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                        Text("DEVICE & GAMING CONTROL", color = Muted, fontSize = 9.sp, letterSpacing = 2.sp)
                    }
                    Surface(color = Panel2, shape = RoundedCornerShape(50)) {
                        Text("ZYVEX  •  FREE", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                    }
                }
                Spacer(Modifier.height(16.dp))
                if (selectedTab == "Home") {
                    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Panel), modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.background(Brush.linearGradient(listOf(Color(0xFF123C70), Color(0xFF10283F), Panel))).padding(19.dp)) {
                            Text("XNE PERFORMANCE HUB", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                            Spacer(Modifier.height(12.dp))
                            Text("YOUR DEVICE.\nYOUR CONTROL.", color = Color.White, fontSize = 26.sp, lineHeight = 30.sp, fontWeight = FontWeight.Black)
                            Spacer(Modifier.height(7.dp))
                            Text("Satu tempat untuk alat gaming dan pemantauan perangkat.", color = Color(0xFFB8C8D9), fontSize = 11.sp)
                            Spacer(Modifier.height(16.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Metric("MODE", "BALANCE")
                                Metric("TOOLS", tools.size.toString())
                                Metric("EDITION", "FREE")
                            }
                        }
                    }
                    Spacer(Modifier.height(17.dp))
                    Text("CONTROL CENTER", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text("Pilih kategori atau buka alat", color = Muted, fontSize = 11.sp)
                    Spacer(Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        items(groups) { group ->
                            FilterChip(selected = selectedGroup == group, onClick = { selectedGroup = group }, label = { Text(group, fontSize = 10.sp) })
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(9.dp), horizontalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.weight(1f)) {
                        items(visible) { tool ->
                            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(17.dp), modifier = Modifier.fillMaxWidth().clickable { selectedTool = tool }) {
                                Column(Modifier.padding(13.dp)) {
                                    Surface(color = Panel2, shape = RoundedCornerShape(10.dp)) {
                                        Box(Modifier.sizeIn(minWidth = 38.dp, minHeight = 36.dp).padding(horizontal = 9.dp), contentAlignment = Alignment.Center) {
                                            Text(tool.icon, color = Cyan, fontSize = if (tool.icon.length > 2) 11.sp else 19.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                    Spacer(Modifier.height(9.dp))
                                    Text(tool.title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(3.dp))
                                    Text(tool.detail, color = Muted, fontSize = 9.sp, lineHeight = 12.sp, minLines = 2)
                                    Spacer(Modifier.height(7.dp))
                                    Text("BUKA  →", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                } else {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(selectedTab.uppercase(), color = Cyan, fontSize = 20.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.height(8.dp))
                        Text("Bagian ini sedang disiapkan.", color = Muted, fontSize = 12.sp)
                        Text("Fungsi sistem akan diaktifkan bertahap dan diuji di perangkat.", color = Muted, fontSize = 10.sp)
                    }
                }
                Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), horizontalArrangement = Arrangement.SpaceAround) {
                    listOf("Home", "Gaming", "Modules", "Settings").forEach { tab ->
                        Text(tab, color = if (selectedTab == tab) Cyan else Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable {
                            selectedTab = tab
                            if (tab == "Gaming") selectedGroup = "Gaming"
                            if (tab == "Modules") selectedGroup = "Modules"
                        }.padding(8.dp))
                    }
                }
            }
            selectedTool?.let { tool ->
                AlertDialog(onDismissRequest = { selectedTool = null }, containerColor = Panel,
                    title = { Text(tool.title, color = Color.White, fontWeight = FontWeight.Bold) },
                    text = { Text(tool.detail + ".\n\nFitur ini sudah masuk rancangan X New Era, tetapi fungsi perangkatnya belum diaktifkan pada build awal.", color = Muted, fontSize = 12.sp) },
                    confirmButton = { TextButton(onClick = { selectedTool = null }) { Text("Mengerti", color = Cyan) } })
            }
        }
    }
}

@Composable
private fun Metric(label: String, value: String) {
    Surface(color = Color(0x332B9DFF), shape = RoundedCornerShape(10.dp)) {
        Column(Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
            Text(label, color = Muted, fontSize = 8.sp, fontWeight = FontWeight.Bold)
            Text(value, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}
