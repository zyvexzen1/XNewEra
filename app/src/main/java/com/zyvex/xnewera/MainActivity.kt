package com.zyvex.xnewera

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.StatFs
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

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
    val context = LocalContext.current
    val tools = remember {
        listOf(
            Tool("♫", "X Music Player", "Pilih dan putar audio lokal", "Media"),
            Tool("◉", "Dynamic Island", "Panel media/notifikasi; perlu izin khusus", "Overlay"),
            Tool("▱", "Floating Windows", "Pintasan mengambang; perlu izin overlay", "Overlay"),
            Tool("FPS", "FPS Monitor", "Pemantauan FPS lintas aplikasi dibatasi Android", "Gaming"),
            Tool("⌖", "Crosshair", "Overlay visual; perlu izin tampil di atas aplikasi", "Gaming"),
            Tool("🎮", "Game Profiles", "Daftar profil game dan catatan pengaturan", "Gaming"),
            Tool("ϟ", "Game Booster", "Pintasan pengaturan; tidak menjamin FPS meningkat", "Gaming"),
            Tool("◌", "Ping Monitor", "Tes latensi koneksi internet", "Network"),
            Tool("⇅", "Network Monitor", "Status dan penggunaan jaringan", "Network"),
            Tool("▣", "Resolution & DPI", "Panduan perubahan melalui ADB/Shizuku", "Display"),
            Tool("✣", "Touch Tools", "Area uji sentuhan dan multitouch", "Display"),
            Tool("◈", "Gyroscope", "Pemeriksaan sensor giroskop perangkat", "Display"),
            Tool("♨", "X Cooler", "Pantau kondisi suhu yang tersedia", "System"),
            Tool("▤", "Battery Monitor", "Informasi level dan status baterai", "System"),
            Tool("▦", "Device Info", "Informasi perangkat, RAM, dan penyimpanan", "System"),
            Tool("⬡", "X Module Store", "Manajemen katalog ZIP lokal; cek kompatibilitas", "Modules"),
            Tool("⌘", "Shizuku / ADB", "Panduan koneksi dan batas izin", "System"),
            Tool("⏱", "Focus Mode", "Panduan fokus; DND memerlukan izin pengguna", "System")
        )
    }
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
                when (selectedTab) {
                    "Home", "Gaming", "Modules" -> {
                        if (selectedTab == "Home") {
                            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Panel), modifier = Modifier.fillMaxWidth()) {
                                Column(Modifier.background(Brush.linearGradient(listOf(Color(0xFF123C70), Color(0xFF10283F), Panel))).padding(19.dp)) {
                                    Text("XNE PERFORMANCE HUB", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                                    Spacer(Modifier.height(12.dp))
                                    Text("YOUR DEVICE.\nYOUR CONTROL.", color = Color.White, fontSize = 26.sp, lineHeight = 30.sp, fontWeight = FontWeight.Black)
                                    Spacer(Modifier.height(7.dp))
                                    Text("Gaming utilities, pemantauan, dan kontrol perangkat.", color = Color(0xFFB8C8D9), fontSize = 11.sp)
                                    Spacer(Modifier.height(16.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Metric("MODE", "BALANCE")
                                        Metric("TOOLS", tools.size.toString())
                                        Metric("EDITION", "FREE")
                                    }
                                }
                            }
                            Spacer(Modifier.height(17.dp))
                        } else {
                            Text(selectedTab.uppercase(), color = Cyan, fontSize = 18.sp, fontWeight = FontWeight.Black)
                            Text(if (selectedTab == "Gaming") "Pilih alat gaming" else "Katalog modul", color = Muted, fontSize = 11.sp)
                            Spacer(Modifier.height(10.dp))
                            selectedGroup = if (selectedTab == "Gaming") "Gaming" else "Modules"
                        }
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
                    }
                    "Reseller APK" -> ResellerPage(context)
                    "Settings" -> DeviceSummary(context)
                }
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceAround) {
                    listOf("Home", "Gaming", "Modules", "Reseller APK", "Settings").forEach { tab ->
                        Text(tab, color = if (selectedTab == tab) Cyan else Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable {
                            selectedTab = tab
                            when (tab) {
                                "Home" -> selectedGroup = "All"
                                "Gaming" -> selectedGroup = "Gaming"
                                "Modules" -> selectedGroup = "Modules"
                            }
                        }.padding(horizontal = 3.dp, vertical = 8.dp))
                    }
                }
            }
            selectedTool?.let { tool ->
                AlertDialog(onDismissRequest = { selectedTool = null }, containerColor = Panel,
                    title = { Text(tool.title, color = Color.White, fontWeight = FontWeight.Bold) },
                    text = { Text(tool.detail + ".\n\nBagian ini masih dalam pengembangan. Aplikasi akan menampilkan status tidak tersedia jika Android atau perangkat tidak memberi akses; tidak ada klaim optimasi palsu.", color = Muted, fontSize = 12.sp) },
                    confirmButton = { TextButton(onClick = { selectedTool = null }) { Text("Mengerti", color = Cyan) } })
            }
        }
    }
}

@Composable
private fun ResellerPage(context: Context) {
    val downloadLink = "https://github.com/zyvexzen1/XNewEra/actions"
    Column(Modifier.fillMaxWidth().padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("RESELLER APK", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Black)
        Text("Bagikan tautan resmi X New Era kepada pengguna.", color = Muted, fontSize = 12.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("OFFICIAL DISTRIBUTION", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text("X New Era — ZYVEX", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text("Gunakan tautan resmi agar pengguna mendapatkan build yang diterbitkan dari repositori proyek.", color = Muted, fontSize = 11.sp)
                Button(onClick = {
                    val send = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "X New Era APK")
                        putExtra(Intent.EXTRA_TEXT, "Download X New Era APK resmi: $downloadLink")
                    }
                    context.startActivity(Intent.createChooser(send, "Bagikan X New Era"))
                }, modifier = Modifier.fillMaxWidth()) { Text("BAGIKAN LINK APK") }
                OutlinedButton(onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                    clipboard.setPrimaryClip(android.content.ClipData.newPlainText("X New Era APK", downloadLink))
                }, modifier = Modifier.fillMaxWidth()) { Text("SALIN LINK RESMI") }
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("STATUS PROGRAM", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text("Distribusi link aktif", color = Color.White, fontWeight = FontWeight.Bold)
                Text("Pelacakan reseller, komisi, pembayaran, dan statistik penjualan belum tersedia karena membutuhkan server dan database. Halaman ini tidak menghitung komisi palsu.", color = Muted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun DeviceSummary(context: Context) {
    val batteryIntent = remember { context.registerReceiver(null, android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED)) }
    val level = batteryIntent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
    val scale = batteryIntent?.getIntExtra(BatteryManager.EXTRA_SCALE, 100) ?: 100
    val percent = if (level >= 0 && scale > 0) (level * 100 / scale).toString() + "%" else "Tidak tersedia"
    val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
    val memory = ActivityManager.MemoryInfo()
    activityManager.getMemoryInfo(memory)
    val ram = String.format(Locale.US, "%.1f GB", memory.totalMem / 1073741824.0)
    val stat = StatFs(Environment.getDataDirectory().path)
    val total = stat.totalBytes / 1073741824.0
    val free = stat.availableBytes / 1073741824.0
    Column(Modifier.fillMaxWidth().padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("DEVICE STATUS", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black)
        InfoCard("DEVICE", Build.MANUFACTURER + " " + Build.MODEL)
        InfoCard("ANDROID", "Android " + Build.VERSION.RELEASE + " · SDK " + Build.VERSION.SDK_INT)
        InfoCard("BATTERY", percent)
        InfoCard("TOTAL RAM", ram)
        InfoCard("INTERNAL STORAGE", String.format(Locale.US, "%.1f GB total · %.1f GB tersedia", total, free))
        InfoCard("BUILD", Build.DISPLAY)
        Text("Angka berasal dari API Android yang tersedia dan dapat berbeda dari kapasitas pemasaran perangkat.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun InfoCard(label: String, value: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Text(label, color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(value, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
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
