package com.zyvex.xnewera

import android.app.ActivityManager
import android.app.NotificationManager
import android.content.ComponentName
import android.provider.Settings
import android.net.Uri
import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.media.MediaPlayer
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.StatFs
import android.provider.OpenableColumns
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.InetSocketAddress
import java.net.Socket
import java.util.Locale
import rikka.shizuku.Shizuku
import kotlinx.coroutines.withTimeout

private val Bg = Color(0xFF070B13)
private val Panel = Color(0xFF111B2A)
private val Panel2 = Color(0xFF19283A)
private val Blue = Color(0xFF168BFF)
private val Cyan = Color(0xFF38D9F5)
internal val Muted = Color(0xFF91A3B8)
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
            Tool("♫", "X Music Player", "Putar audio lokal dari penyimpanan", "Media"),
            Tool("◉", "Dynamic Island", "Notifikasi, baterai, suhu, dan indikator mengambang", "Overlay"),
            Tool("▱", "Floating Windows", "Panel informasi mengambang yang dapat dipindahkan", "Overlay"),
            Tool("FPS", "FPS Monitor", "Pemantauan FPS lintas aplikasi dibatasi Android", "Gaming"),
            Tool("⌖", "Crosshair", "Overlay crosshair (izin overlay)", "Gaming"),
            Tool("🎮", "X Space Game", "Pusat profil gaming dan preset kontrol", "Gaming"),
            Tool("ϟ", "Battery Balance / Xtreme", "Pilihan profil penggunaan baterai", "System"),
            Tool("✣", "X Touch Smooth", "Pengujian respons sentuhan lokal", "Display"),
            Tool("⌘", "Command Library", "Kumpulan diagnostik Shizuku terbatas", "System"),
            Tool("ϟ", "Game Control", "Panel profil dan preset gaming", "Gaming"),
            Tool("◌", "Ping Monitor", "Uji koneksi TCP ke server publik", "Network"),
            Tool("⇅", "Network Monitor", "Status koneksi dan penggunaan jaringan", "Network"),
            Tool("▣", "Resolution & DPI", "Panduan ADB/Shizuku; belum mengubah sistem", "Display"),
            Tool("✣", "Touch Tools", "Tes ketukan layar di area aplikasi", "Display"),
            Tool("◈", "Gyroscope", "Baca sensor giroskop jika tersedia", "Display"),
            Tool("♨", "X Cooler", "Pantau suhu baterai jika Android menyediakannya", "System"),
            Tool("▤", "Battery Monitor", "Status baterai dan pengisian", "System"),
            Tool("▦", "Device Info", "RAM, penyimpanan, Android, dan perangkat", "System"),
            Tool("⬡", "X Module Store", "Katalog dan pengelola paket modul XNE", "Modules"),
            Tool("⌘", "Shizuku / ADB", "Status Shizuku dan alat shell diagnostik", "System"),
            Tool("⚙", "Permissions Center", "Floating, notifikasi, dan Jangan Ganggu", "System"),
            Tool("⏱", "Focus Mode", "Panduan pengaturan fokus perangkat", "System")
        )
    }
    val groups = listOf("All", "Gaming", "Media", "Overlay", "Display", "Network", "System", "Modules")
    var selectedGroup by remember { mutableStateOf("All") }
    var selectedTab by remember { mutableStateOf("Home") }
    var selectedTool by remember { mutableStateOf<Tool?>(null) }
    val visible = tools.filter { selectedGroup == "All" || it.group == selectedGroup }

    MaterialTheme(colorScheme = darkColorScheme(primary = Blue, secondary = Cyan, background = Bg, surface = Panel)) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(top = 5.dp)) {
                    Surface(
                        shape = RoundedCornerShape(15.dp),
                        color = Color(0xFF12395B),
                        modifier = Modifier.size(46.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("X", color = Cyan, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        }
                    }
                    Spacer(Modifier.width(11.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("X NEW ERA", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Black, letterSpacing = 1.2.sp)
                        Text("DEVICE CONTROL CENTER", color = Muted, fontSize = 9.sp, letterSpacing = 1.7.sp)
                    }
                    Surface(color = Color(0xFF102A3D), shape = RoundedCornerShape(50), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1C5874))) {
                        Row(Modifier.padding(horizontal = 11.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            Box(Modifier.size(6.dp).background(Cyan, RoundedCornerShape(50)))
                            Text("BETA", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                        }
                    }
                }
                Spacer(Modifier.height(17.dp))
                when (selectedTab) {
                    "Home", "Gaming" -> {
                        if (selectedTab == "Home") {
                            Card(
                                shape = RoundedCornerShape(25.dp),
                                colors = CardDefaults.cardColors(containerColor = Panel),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Box {
                                    Box(Modifier.matchParentSize().background(Brush.linearGradient(listOf(Color(0xFF123D68), Color(0xFF10283D), Color(0xFF101A29)))))
                                    Box(Modifier.align(Alignment.TopEnd).padding(top = 10.dp, end = 16.dp).size(104.dp).background(Color(0x2238D9F5), RoundedCornerShape(52.dp)))
                                    Column(Modifier.padding(19.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                                            Surface(color = Color(0x3338D9F5), shape = RoundedCornerShape(6.dp)) {
                                                Text("CONTROL HUB", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.3.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
                                            }
                                            Text("•", color = Color(0xFF6E91AE), fontSize = 12.sp)
                                            Text("PERSONAL DEVICE", color = Color(0xFFB8C8D9), fontSize = 8.sp, letterSpacing = 1.sp)
                                        }
                                        Spacer(Modifier.height(13.dp))
                                        Text("TAKE CONTROL\nOF YOUR DEVICE.", color = Color.White, fontSize = 24.sp, lineHeight = 28.sp, fontWeight = FontWeight.Black, letterSpacing = 0.2.sp)
                                        Spacer(Modifier.height(5.dp))
                                        Text("Gaming tools, system insights and floating controls.", color = Color(0xFFB8C8D9), fontSize = 10.sp, lineHeight = 15.sp)
                                        Spacer(Modifier.height(17.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                                            Metric("TOOLS", tools.size.toString())
                                            Metric("PROFILE", "BALANCED")
                                            Metric("VERSION", "0.3")
                                        }
                                    }
                                }
                            }
                            Spacer(Modifier.height(14.dp))
                        } else {
                            Text(selectedTab.uppercase(), color = Cyan, fontSize = 18.sp, fontWeight = FontWeight.Black)
                            Text("Pilih alat yang tersedia", color = Muted, fontSize = 11.sp)
                        }
                        Text("CONTROL CENTER", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                            items(groups) { group ->
                                FilterChip(selected = selectedGroup == group, onClick = { selectedGroup = group }, label = { Text(group, fontSize = 10.sp) })
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(9.dp), horizontalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.weight(1f)) {
                            items(visible) { tool ->
                                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(17.dp), modifier = Modifier.fillMaxWidth().clickable {
                                    selectedTab = when (tool.title) {
                                        "Game Control" -> "Game Control"
                                        "Shizuku / ADB", "Permissions Center" -> "Permissions"
                                        "Floating Windows", "Dynamic Island" -> "Overlay"
                                        "X Music Player" -> "Music"
                                        "Ping Monitor" -> "Ping"
                                        "Touch Tools" -> "Touch Test"
                                        "Gyroscope" -> "Gyroscope"
                                        "Device Info", "Battery Monitor" -> "Device"
                                        "X Module Store" -> "Modules"
                                        "Reseller APK" -> "Reseller APK"
                                        else -> { selectedTool = tool; selectedTab }
                                    }
                                }) {
                                    Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(0.dp)) {
                                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                                            Surface(
                                                color = Color(0xFF18334B),
                                                shape = RoundedCornerShape(12.dp),
                                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF244D69))
                                            ) {
                                                Box(Modifier.size(42.dp), contentAlignment = Alignment.Center) {
                                                    Text(tool.icon, color = Cyan, fontSize = if (tool.icon.length > 2) 10.sp else 20.sp, fontWeight = FontWeight.ExtraBold)
                                                }
                                            }
                                            Text("↗", color = Color(0xFF66849D), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                        }
                                        Spacer(Modifier.height(12.dp))
                                        Text(tool.title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                                        Spacer(Modifier.height(4.dp))
                                        Text(tool.detail, color = Muted, fontSize = 9.sp, lineHeight = 13.sp, minLines = 2, maxLines = 2)
                                        Spacer(Modifier.height(11.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                            Box(Modifier.size(5.dp).background(Cyan, RoundedCornerShape(50)))
                                            Text("OPEN TOOL", color = Cyan, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                    "Game Control", "X Space Game" -> GameControlPage()
                    "Overlay" -> OverlayPage()
                    "Music" -> MusicPage()
                    "Ping" -> PingPage()
                    "Touch Test" -> TouchTestPage()
                    "Gyroscope" -> GyroscopePage()
                    "Device" -> DeviceSummary(context)
                    "Modules" -> ModulePage()
                    "Reseller APK" -> ResellerPage(context)
                    "Settings" -> PermissionsPage(context)
                    "Command Library" -> PermissionsPage(context)
                    "Permissions" -> PermissionsPage(context)
                }
                Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    listOf("Home", "Gaming", "Modules", "Settings").forEach { tab ->
                        Text(tab, color = if (selectedTab == tab) Cyan else Muted, fontSize = 8.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable {
                            selectedTab = tab
                            selectedGroup = when (tab) {
                                "Gaming" -> "Gaming"
                                "Modules" -> "Modules"
                                else -> "All"
                            }
                        }.padding(vertical = 8.dp, horizontal = 2.dp))
                    }
                }
            }
            selectedTool?.let { tool ->
                AlertDialog(onDismissRequest = { selectedTool = null }, containerColor = Panel,
                    title = { Text(tool.title, color = Color.White, fontWeight = FontWeight.Bold) },
                    text = { Text(tool.detail + ".\n\nGunakan tab khusus untuk fitur yang sudah aktif. Fitur sistem lanjutan masih membutuhkan izin dan implementasi tambahan.", color = Muted, fontSize = 12.sp) },
                    confirmButton = { TextButton(onClick = { selectedTool = null }) { Text("Mengerti", color = Cyan) } })
            }
        }
    }
}



@Composable
private fun PermissionsPage(context: Context) {
    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    var refresh by remember { mutableIntStateOf(0) }
    var shellOutput by remember { mutableStateOf("Pilih perintah diagnostik untuk melihat hasil.") }
    var running by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val overlayGranted = remember(refresh) { Settings.canDrawOverlays(context) }
    val dndGranted = remember(refresh) {
        if (Build.VERSION.SDK_INT >= 23) notificationManager.isNotificationPolicyAccessGranted else false
    }
    val notificationGranted = remember(refresh) {
        val enabled = Settings.Secure.getString(context.contentResolver, "enabled_notification_listeners") ?: ""
        enabled.split(":").any { it.contains(context.packageName) && it.contains(XNotificationListener::class.java.name) }
    }
    val shizukuRunning = remember(refresh) { runCatching { Shizuku.pingBinder() }.getOrDefault(false) }
    val shizukuGranted = remember(refresh) {
        shizukuRunning && runCatching { Shizuku.checkSelfPermission() == android.content.pm.PackageManager.PERMISSION_GRANTED }.getOrDefault(false)
    }
    val commands = listOf(
        "Info perangkat" to "getprop ro.product.manufacturer; getprop ro.product.model; getprop ro.build.version.release",
        "Status baterai" to "dumpsys battery",
        "Penggunaan RAM" to "cat /proc/meminfo",
        "Penyimpanan /data" to "df -h /data",
        "Suhu / thermal" to "dumpsys thermalservice",
        "Resolusi layar" to "wm size",
        "Kepadatan layar (DPI)" to "wm density",
        "Kecerahan layar" to "settings get system screen_brightness",
        "Status daya" to "dumpsys power",
        "Informasi CPU" to "cat /proc/cpuinfo"
    )
    PageTitle("PERMISSIONS & ACCESS", "Izin Android, Shizuku, dan Wireless ADB")
    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth().heightIn(max = 610.dp)) {
        item {
            CardBlock {
                PermissionRow("Floating Windows", "Tampil di atas aplikasi lain", overlayGranted) {
                    context.startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:${context.packageName}")))
                }
                PermissionRow("Notification Access", "Akses notifikasi perangkat", notificationGranted) {
                    context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                }
                PermissionRow("Jangan Ganggu (DND)", "Mengubah mode prioritas / semua suara", dndGranted) {
                    context.startActivity(Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS))
                }
                OutlinedButton(onClick = { refresh++ }, modifier = Modifier.fillMaxWidth()) { Text("PERBARUI STATUS IZIN") }
                if (dndGranted) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = {
                            if (Build.VERSION.SDK_INT >= 23) notificationManager.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_PRIORITY)
                            refresh++
                        }, modifier = Modifier.weight(1f)) { Text("AKTIFKAN DND") }
                        OutlinedButton(onClick = {
                            if (Build.VERSION.SDK_INT >= 23) notificationManager.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_ALL)
                            refresh++
                        }, modifier = Modifier.weight(1f)) { Text("MATIKAN DND") }
                    }
                }
            }
        }
        item {
            CardBlock {
                Text("SHIZUKU / WIRELESS ADB", color = Cyan, fontWeight = FontWeight.Black)
                InfoCard("STATUS SERVER", if (shizukuRunning) "Shizuku aktif" else "Belum aktif")
                InfoCard("IZIN X NEW ERA", if (shizukuGranted) "Diizinkan" else "Belum diberikan")
                Button(onClick = {
                    try {
                        if (!Shizuku.pingBinder()) {
                            context.packageManager.getLaunchIntentForPackage("moe.shizuku.privileged.api")?.let { context.startActivity(it) } ?: context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://shizuku.rikka.app/download/")) )
                        } else if (!shizukuGranted) {
                            Shizuku.requestPermission(4102)
                        }
                    } catch (_: Exception) {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://shizuku.rikka.app/download/")))
                    }
                }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (!shizukuRunning) "BUKA / PASANG SHIZUKU" else if (!shizukuGranted) "MINTA IZIN SHIZUKU" else "SHIZUKU TERHUBUNG")
                }
                OutlinedButton(onClick = { refresh++ }, modifier = Modifier.fillMaxWidth()) { Text("CEK KONEKSI SHIZUKU") }
                Text("Non-root: mulai server Shizuku lewat Wireless debugging di Android 11+. Setelah HP restart, server biasanya perlu dimulai lagi. Shizuku memakai hak ADB/shell, bukan otomatis root.", color = Muted, fontSize = 10.sp, lineHeight = 15.sp)
            }
        }
        item {
            CardBlock {
                Text("SHELL DIAGNOSTIC COMMANDS", color = Cyan, fontWeight = FontWeight.Black)
                Text("Perintah baca informasi perangkat. Hanya aktif jika Shizuku berjalan dan izin X New Era diberikan.", color = Muted, fontSize = 10.sp)
                commands.forEach { (label, command) ->
                    OutlinedButton(
                        enabled = shizukuGranted && !running,
                        onClick = {
                            running = true
                            shellOutput = "Menjalankan: $label..."
                            scope.launch {
                                try {
                                    shellOutput = withContext(Dispatchers.IO) {
                                        withTimeout(15000) { runShizukuDiagnostic(command) }
                                    }
                                } catch (e: Exception) {
                                    shellOutput = "Perintah gagal: ${e.message ?: e.javaClass.simpleName}"
                                } finally {
                                    running = false
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(label, fontSize = 11.sp) }
                }
                if (running) LinearProgressIndicator(Modifier.fillMaxWidth())
                Text("OUTPUT", color = Cyan, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                Text(shellOutput, color = Color.White, fontSize = 10.sp, lineHeight = 14.sp)
                Text("Terminal ini belum menerima perintah bebas. Daftar dibatasi ke diagnostik baca-saja agar tidak menjalankan perintah yang mengubah sistem tanpa kontrol.", color = Muted, fontSize = 9.sp)
            }
        }
    }
}

@Composable
private fun PermissionRow(title: String, subtitle: String, granted: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text(subtitle, color = Muted, fontSize = 9.sp)
        }
        Text(if (granted) "AKTIF" else "ATUR", color = if (granted) Cyan else Color(0xFFFFC46B), fontSize = 9.sp, fontWeight = FontWeight.Black)
    }
    Divider(color = Color(0xFF263A51))
}

private suspend fun runShizukuDiagnostic(command: String): String {
    return try {
        if (!Shizuku.pingBinder() || Shizuku.checkSelfPermission() != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            return "Shizuku tidak aktif atau izin belum diberikan."
        }
        val method = Shizuku::class.java.getDeclaredMethod(
            "newProcess", Array<String>::class.java, Array<String>::class.java, String::class.java
        ).apply { isAccessible = true }
        val process = method.invoke(null, arrayOf("sh", "-c", command + " 2>&1"), null, null) as Process
        val output = process.inputStream.bufferedReader().use { it.readText() }
        val code = process.waitFor()
        process.destroy()
        if (output.isBlank()) "Selesai (exit $code), tidak ada output." else output.take(6000)
    } catch (e: Exception) {
        "Gagal: ${e.javaClass.simpleName}: ${e.message ?: "tidak diketahui"}"
    }
}

@Composable
private fun GameControlPage() {
    var selectedGame by remember { mutableStateOf("Mobile Legends") }
    var mode by remember { mutableStateOf("BALANCED") }
    var graphics by remember { mutableStateOf("Smooth") }
    var frame by remember { mutableStateOf("High") }
    val games = listOf("Mobile Legends", "Free Fire", "PUBG Mobile", "Genshin Impact")
    PageTitle("X GAME CONTROL", "Gaming profile & control center")
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF102C55)),
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.background(Brush.linearGradient(listOf(Color(0xFF0757A8), Color(0xFF101D39), Panel))).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("PERFORMA MAKSIMAL", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Black)
                Surface(color = Color(0xFF123D62), shape = RoundedCornerShape(30.dp)) {
                    Text("XNE • FREE", color = Color.White, fontSize = 9.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp))
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                StatusPill("MODE", mode)
                StatusPill("PROFILE", "CUSTOM")
                StatusPill("ROOT", "NOT REQUIRED")
            }
            Text(selectedGame, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Black)
            Text("Pilih profil game dan sesuaikan preferensi bermain.", color = Color(0xFFB7C9E0), fontSize = 11.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                listOf("PERFORMANCE", "BALANCED", "BATTERY").forEach { item ->
                    FilterChip(selected = mode == item, onClick = { mode = item }, label = { Text(item, fontSize = 8.sp) })
                }
            }
        }
    }
    Spacer(Modifier.height(13.dp))
    Text("GAME PROFILE", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Black)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(vertical = 7.dp)) {
        items(games) { game ->
            Card(
                colors = CardDefaults.cardColors(containerColor = if (selectedGame == game) Color(0xFF123B62) else Panel),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.width(145.dp).clickable { selectedGame = game }
            ) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text(if (game == "Mobile Legends") "MLBB" else if (game == "Free Fire") "FF" else if (game == "PUBG Mobile") "PUBG" else "GI", color = Cyan, fontWeight = FontWeight.Black, fontSize = 18.sp)
                    Text(game, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    Text(if (selectedGame == game) "SELECTED" else "PILIH PROFIL", color = Muted, fontSize = 8.sp)
                }
            }
        }
    }
    Text("CONTROL PANEL", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Black)
    CardBlock {
        Text("Render Quality", color = Color.White, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("Smooth", "Balanced", "HD").forEach { value ->
                FilterChip(selected = graphics == value, onClick = { graphics = value }, label = { Text(value, fontSize = 10.sp) })
            }
        }
        Divider(color = Color(0xFF263A51))
        Text("Frame Preference", color = Color.White, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("Normal", "High", "Ultra").forEach { value ->
                FilterChip(selected = frame == value, onClick = { frame = value }, label = { Text(value, fontSize = 10.sp) })
            }
        }
        Surface(color = Color(0xFF102B40), shape = RoundedCornerShape(12.dp)) {
            Text("Preset tersimpan di halaman ini saja. Pengaturan ini belum mengubah grafis game atau performa sistem Android.", color = Color(0xFF9CCBDD), fontSize = 10.sp, modifier = Modifier.padding(11.dp))
        }
    }
}
@Composable
private fun StatusPill(label: String, value: String) {
    Surface(color = Color(0x5522A9E8), shape = RoundedCornerShape(30.dp)) {
        Column(Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
            Text(label, color = Muted, fontSize = 7.sp, fontWeight = FontWeight.Bold)
            Text(value, color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun MusicPage() {
    val context = LocalContext.current
    var uri by remember { mutableStateOf<Uri?>(null) }
    var title by remember { mutableStateOf("Belum ada audio dipilih") }
    var status by remember { mutableStateOf("Pilih file audio dari perangkat.") }
    var player by remember { mutableStateOf<MediaPlayer?>(null) }
    var playing by remember { mutableStateOf(false) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { selected ->
        if (selected != null) {
            uri = selected
            title = queryDisplayName(context, selected)
            player?.release()
            player = MediaPlayer().apply {
                setOnPreparedListener { it.start(); playing = true; status = "Memutar audio" }
                setOnCompletionListener { playing = false; status = "Selesai" }
                setOnErrorListener { _, _, _ -> playing = false; status = "Format audio tidak dapat diputar"; true }
                try { setDataSource(context, selected); prepareAsync(); status = "Memuat audio..." }
                catch (e: Exception) { status = "Gagal membuka audio: " + (e.message ?: "error") }
            }
        }
    }
    DisposableEffect(Unit) { onDispose { player?.release(); player = null } }
    PageTitle("X MUSIC PLAYER", "Pemutar audio lokal")
    CardBlock {
        Text(title, color = Color.White, fontWeight = FontWeight.Bold)
        Text(status, color = Muted, fontSize = 11.sp)
        Button(onClick = { picker.launch(arrayOf("audio/*")) }, modifier = Modifier.fillMaxWidth()) { Text("PILIH AUDIO") }
        OutlinedButton(onClick = {
            val p = player
            if (p != null) {
                if (p.isPlaying) { p.pause(); playing = false; status = "Dijeda" }
                else { p.start(); playing = true; status = "Memutar audio" }
            }
        }, enabled = player != null, modifier = Modifier.fillMaxWidth()) { Text(if (playing) "PAUSE" else "PLAY") }
        OutlinedButton(onClick = { player?.seekTo(0); player?.start(); playing = player != null }, enabled = player != null, modifier = Modifier.fillMaxWidth()) { Text("PUTAR ULANG") }
    }
    Text("Catatan: pemutar ini berjalan saat halaman aplikasi aktif; kontrol notifikasi/background service belum ditambahkan.", color = Muted, fontSize = 10.sp)
}

@Composable
private fun PingPage() {
    val scope = rememberCoroutineScope()
    var result by remember { mutableStateOf("Belum dites") }
    var busy by remember { mutableStateOf(false) }
    PageTitle("PING MONITOR", "Uji koneksi TCP ke Cloudflare (1.1.1.1:443)")
    CardBlock {
        Text(result, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Button(enabled = !busy, onClick = {
            busy = true
            result = "Menguji koneksi..."
            scope.launch {
                val measurement = withContext(Dispatchers.IO) {
                    try {
                        val start = System.nanoTime()
                        Socket().use { it.connect(InetSocketAddress("1.1.1.1", 443), 3000) }
                        ((System.nanoTime() - start) / 1_000_000.0).let { String.format(Locale.US, "%.0f ms", it) }
                    } catch (_: Exception) { "Koneksi gagal / timeout" }
                }
                result = measurement
                busy = false
            }
        }, modifier = Modifier.fillMaxWidth()) { Text(if (busy) "TESTING..." else "MULAI TES") }
    }
    Text("Ini waktu koneksi TCP, bukan ping ICMP game. Hasil dapat berbeda dari ping Mobile Legends.", color = Muted, fontSize = 10.sp)
}

@Composable
private fun TouchTestPage() {
    var taps by remember { mutableIntStateOf(0) }
    PageTitle("TOUCH TEST", "Area uji sentuhan dasar")
    CardBlock {
        Text("Jumlah ketukan: $taps", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Box(Modifier.fillMaxWidth().height(260.dp).background(Panel2, RoundedCornerShape(16.dp)).pointerInput(Unit) { detectTapGestures { taps++ } }, contentAlignment = Alignment.Center) {
            Text("SENTUH AREA INI", color = Cyan, fontWeight = FontWeight.Bold)
        }
        OutlinedButton(onClick = { taps = 0 }, modifier = Modifier.fillMaxWidth()) { Text("RESET") }
    }
    Text("Tes dasar satu area. Ini bukan pengukuran multi-touch simultan.", color = Muted, fontSize = 10.sp)
}

@Composable
private fun GyroscopePage() {
    val context = LocalContext.current
    var values by remember { mutableStateOf("Mencari sensor...") }
    var available by remember { mutableStateOf(false) }
    DisposableEffect(context) {
        val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val sensor = manager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        available = sensor != null
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                values = String.format(Locale.US, "X %.3f\nY %.3f\nZ %.3f rad/s", event.values[0], event.values[1], event.values[2])
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
        if (sensor != null) manager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_UI)
        else values = "Sensor giroskop tidak tersedia"
        onDispose { manager.unregisterListener(listener) }
    }
    PageTitle("GYROSCOPE", "Pembacaan sensor langsung")
    CardBlock {
        Text(if (available) "SENSOR TERDETEKSI" else "SENSOR TIDAK TERSEDIA", color = Cyan, fontWeight = FontWeight.Bold)
        Text(values, color = Color.White, fontSize = 18.sp)
    }
}

@Composable
private fun OverlayPage() {
    val context = LocalContext.current
    var active by remember { mutableStateOf(false) }
    var mode by remember { mutableStateOf("island") }
    PageTitle("X OVERLAY", "Dynamic Island dan panel mengambang")
    CardBlock {
        Text("Pilih tampilan overlay", color = Color.White, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = mode == "island", onClick = { mode = "island" }, label = { Text("Dynamic Island") })
            FilterChip(selected = mode == "panel", onClick = { mode = "panel" }, label = { Text("Floating Panel") })
        }
        Text(if (active) "Overlay dimulai. Jika belum terlihat, periksa izin tampil di atas aplikasi." else "Overlay belum berjalan.", color = Muted, fontSize = 11.sp)
        Button(onClick = {
            if (!Settings.canDrawOverlays(context)) {
                context.startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:${context.packageName}")))
            } else {
                val intent = Intent(context, XOverlayService::class.java).apply {
                    action = XOverlayService.ACTION_START
                    putExtra(XOverlayService.EXTRA_MODE, mode)
                }
                if (Build.VERSION.SDK_INT >= 26) context.startForegroundService(intent) else context.startService(intent)
                active = true
            }
        }, modifier = Modifier.fillMaxWidth()) { Text("AKTIFKAN OVERLAY") }
        OutlinedButton(onClick = {
            context.startService(Intent(context, XOverlayService::class.java).apply { action = XOverlayService.ACTION_STOP })
            active = false
        }, modifier = Modifier.fillMaxWidth()) { Text("MATIKAN OVERLAY") }
    }
    Text("Overlay membutuhkan izin tampil di atas aplikasi. Layanan memakai notifikasi permanen selama aktif.", color = Muted, fontSize = 10.sp)
}

@Composable
private fun ModulePage() {
    XModuleManagerPage()
}

@Composable
private fun DeviceSummary(context: Context) {
    val battery = remember { context.registerReceiver(null, android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED)) }
    val level = battery?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
    val scale = battery?.getIntExtra(BatteryManager.EXTRA_SCALE, 100) ?: 100
    val percent = if (level >= 0 && scale > 0) "$" + (level * 100 / scale) + "%" else "Tidak tersedia"
    val manager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
    val memory = ActivityManager.MemoryInfo()
    manager.getMemoryInfo(memory)
    val stat = StatFs(Environment.getDataDirectory().path)
    val total = stat.totalBytes / 1073741824.0
    val free = stat.availableBytes / 1073741824.0
    LazyColumn(verticalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.fillMaxWidth().heightIn(max = 560.dp)) {
        item { PageTitle("DEVICE STATUS", "Informasi yang disediakan Android") }
        item { InfoCard("DEVICE", Build.MANUFACTURER + " " + Build.MODEL) }
        item { InfoCard("ANDROID", "Android " + Build.VERSION.RELEASE + " · SDK " + Build.VERSION.SDK_INT) }
        item { InfoCard("BATTERY", percent) }
        item { InfoCard("TOTAL RAM", String.format(Locale.US, "%.1f GB", memory.totalMem / 1073741824.0)) }
        item { InfoCard("RAM AVAILABLE", String.format(Locale.US, "%.1f GB", memory.availMem / 1073741824.0)) }
        item { InfoCard("INTERNAL STORAGE", String.format(Locale.US, "%.1f GB total · %.1f GB tersedia", total, free)) }
        item { InfoCard("BUILD", Build.DISPLAY) }
    }
}

@Composable
private fun ResellerPage(context: Context) {
    val link = "https://github.com/zyvexzen1/XNewEra/actions"
    PageTitle("RESELLER APK", "Distribusi tautan resmi X New Era")
    CardBlock {
        Text("X NEW ERA — ZYVEX", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text("Bagikan halaman build resmi. Pastikan hanya membagikan rilis yang sudah diuji.", color = Muted, fontSize = 11.sp)
        Button(onClick = {
            val send = Intent(Intent.ACTION_SEND).apply { type = "text/plain"; putExtra(Intent.EXTRA_TEXT, "Download X New Era: $link") }
            context.startActivity(Intent.createChooser(send, "Bagikan APK"))
        }, modifier = Modifier.fillMaxWidth()) { Text("BAGIKAN LINK APK") }
        OutlinedButton(onClick = {
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("X New Era", link))
        }, modifier = Modifier.fillMaxWidth()) { Text("SALIN LINK") }
    }
    Text("Akun reseller, referral, komisi, dan pembayaran belum tersedia; perlu backend.", color = Muted, fontSize = 10.sp)
}

@Composable
internal fun PageTitle(title: String, subtitle: String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(title, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Black)
        Text(subtitle, color = Muted, fontSize = 11.sp)
    }
}

@Composable
internal fun CardBlock(content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp), content = content)
    }
}

@Composable
private fun InfoCard(label: String, value: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(13.dp)) {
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

private fun queryDisplayName(context: Context, uri: Uri): String {
    var name = uri.lastPathSegment ?: "Selected file"
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) name = cursor.getString(0) ?: name
    }
    return name
}
