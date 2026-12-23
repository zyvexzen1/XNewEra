package com.zyvex.xnewera

import android.content.Context
import android.net.Uri
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import rikka.shizuku.Shizuku
import java.io.File
import java.util.zip.ZipInputStream

private data class XneModule(
    val id: String,
    val name: String,
    val version: String,
    val description: String,
    val actions: List<JSONObject>,
    val enabled: Boolean
)

@Composable
fun XModuleManagerPage() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var modules by remember { mutableStateOf<List<XneModule>>(emptyList()) }
    var message by remember { mutableStateOf("Pilih paket modul XNE (.zip) untuk memasang.") }
    var busy by remember { mutableStateOf(false) }
    var refresh by remember { mutableIntStateOf(0) }

    fun reload() {
        val root = File(context.filesDir, "xne_modules")
        modules = root.listFiles()?.filter { it.isDirectory }?.mapNotNull { dir ->
            runCatching {
                val json = JSONObject(File(dir, "module.json").readText())
                val id = json.getString("id")
                val actionsJson = json.optJSONArray("actions") ?: JSONArray()
                val actions = (0 until actionsJson.length()).map { actionsJson.getJSONObject(it) }
                XneModule(
                    id = id,
                    name = json.getString("name"),
                    version = json.optString("version", "1.0"),
                    description = json.optString("description", "Modul X New Era"),
                    actions = actions,
                    enabled = context.getSharedPreferences("xne_modules", Context.MODE_PRIVATE).getBoolean("enabled_$id", true)
                )
            }.getOrNull()
        } ?: emptyList()
    }

    LaunchedEffect(refresh) { reload() }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) {
            busy = true
            scope.launch {
                val result = withContext(Dispatchers.IO) { installXneModule(context, uri) }
                message = result
                busy = false
                refresh++
            }
        }
    }

    PageTitle("X MODULE MANAGER", "Paket ZIP • penerapan langsung • tanpa reboot")
    CardBlock {
        Text("INSTALL MODULE", color = Color.White, fontWeight = FontWeight.Bold)
        Text("Paket harus berisi module.json. XNE hanya membaca metadata dan tindakan pengaturan yang diizinkan; script shell, APK, dan modifikasi partisi tidak dijalankan.", color = Muted, fontSize = 10.sp)
        Button(
            enabled = !busy,
            onClick = { picker.launch(arrayOf("application/zip", "application/octet-stream", "*/*")) },
            modifier = Modifier.fillMaxWidth()
        ) { Text(if (busy) "MEMPROSES..." else "PILIH & PASANG ZIP") }
        Text(message, color = Color.White, fontSize = 11.sp)
    }

    CardBlock {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("INSTALLED MODULES", color = Color.White, fontWeight = FontWeight.Bold)
            TextButton(onClick = { refresh++ }) { Text("REFRESH", color = Color(0xFF38D9F5)) }
        }
        if (modules.isEmpty()) {
            Text("Belum ada modul terpasang.", color = Muted, fontSize = 11.sp)
        } else {
            modules.forEach { module ->
                Divider(color = Color(0xFF263A51))
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text(module.name, color = Color.White, fontWeight = FontWeight.Bold)
                            Text("v${module.version} • ${module.id}", color = Muted, fontSize = 9.sp)
                        }
                        Text(if (module.enabled) "ENABLED" else "DISABLED", color = if (module.enabled) Color(0xFF38D9F5) else Color(0xFFFFC46B), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(module.description, color = Muted, fontSize = 10.sp)
                    Text("${module.actions.size} tindakan pengaturan yang diizinkan", color = Muted, fontSize = 9.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        OutlinedButton(onClick = {
                            context.getSharedPreferences("xne_modules", Context.MODE_PRIVATE)
                                .edit().putBoolean("enabled_${module.id}", !module.enabled).apply()
                            refresh++
                        }, modifier = Modifier.weight(1f)) {
                            Text(if (module.enabled) "DISABLE" else "ENABLE", fontSize = 10.sp)
                        }
                        Button(
                            enabled = module.enabled && module.actions.isNotEmpty() && !busy,
                            onClick = {
                                busy = true
                                scope.launch {
                                    val result = withContext(Dispatchers.IO) { applyXneModule(module) }
                                    message = result
                                    busy = false
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) { Text("APPLY", fontSize = 10.sp) }
                        OutlinedButton(onClick = {
                            val dir = File(File(context.filesDir, "xne_modules"), module.id)
                            dir.deleteRecursively()
                            context.getSharedPreferences("xne_modules", Context.MODE_PRIVATE)
                                .edit().remove("enabled_${module.id}").apply()
                            message = "Modul ${module.name} dihapus dari penyimpanan aplikasi."
                            refresh++
                        }) { Text("REMOVE", fontSize = 10.sp) }
                    }
                }
            }
        }
    }
    Text("Batasan: modul ini bukan Magisk dan tidak mendapat akses root. Penerapan langsung hanya berlaku untuk pengaturan Android yang didukung dan diizinkan Shizuku. Modul kernel/partisi sistem tetap tidak didukung.", color = Muted, fontSize = 10.sp)
}

private fun installXneModule(context: Context, uri: Uri): String {
    return try {
        val input = context.contentResolver.openInputStream(uri)
            ?: return "Gagal membaca file ZIP."
        var manifest: String? = null
        input.use { stream ->
            ZipInputStream(stream).use { zip ->
                var entry = zip.nextEntry
                while (entry != null) {
                    val name = entry.name
                    if (name.startsWith("/") || name.startsWith("\\") || name.split('/').any { it == ".." }) {
                        return "ZIP ditolak: jalur file tidak valid."
                    }
                    if (!entry.isDirectory && name == "module.json") {
                        val bytes = zip.readBytes()
                        if (bytes.size > 65536) return "module.json terlalu besar (maksimum 64 KB)."
                        manifest = bytes.toString(Charsets.UTF_8)
                    }
                    entry = zip.nextEntry
                }
            }
        }
        val raw = manifest ?: return "ZIP tidak memiliki module.json di folder utama."
        val json = JSONObject(raw)
        val id = json.optString("id")
        val name = json.optString("name")
        if (!id.matches(Regex("[a-zA-Z0-9_.-]{3,48}")) || name.isBlank()) {
            return "Manifest tidak valid: id atau name tidak sesuai."
        }
        val actions = json.optJSONArray("actions") ?: JSONArray()
        if (actions.length() > 20) return "Maksimum 20 tindakan per modul."
        for (i in 0 until actions.length()) {
            val action = actions.getJSONObject(i)
            if (action.optString("type") != "setting" ||
                action.optString("namespace") != "system" ||
                action.optString("key") !in ALLOWED_XNE_SETTINGS ||
                action.optString("value") !in ALLOWED_XNE_VALUES
            ) return "Tindakan modul tidak diizinkan. Hanya pengaturan animasi yang didukung."
        }
        val root = File(context.filesDir, "xne_modules")
        if (!root.exists()) root.mkdirs()
        val dir = File(root, id)
        if (!dir.exists()) dir.mkdirs()
        File(dir, "module.json").writeText(json.toString())
        context.getSharedPreferences("xne_modules", Context.MODE_PRIVATE)
            .edit().putBoolean("enabled_$id", true).apply()
        "Modul $name berhasil dipasang. Tekan APPLY untuk menerapkan pengaturannya."
    } catch (e: Exception) {
        "Instalasi gagal: ${e.message ?: e.javaClass.simpleName}"
    }
}

private val ALLOWED_XNE_SETTINGS = setOf(
    "window_animation_scale",
    "transition_animation_scale",
    "animator_duration_scale"
)
private val ALLOWED_XNE_VALUES = setOf("0", "0.5", "1", "1.0")

private fun applyXneModule(module: XneModule): String {
    return try {
        if (!Shizuku.pingBinder() || Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            return "Shizuku belum aktif atau izin X New Era belum diberikan."
        }
        if (module.actions.isEmpty()) return "Modul tidak memiliki tindakan yang dapat diterapkan."
        val results = mutableListOf<String>()
        for (action in module.actions) {
            val key = action.getString("key")
            val value = action.getString("value")
            if (key !in ALLOWED_XNE_SETTINGS || value !in ALLOWED_XNE_VALUES) {
                return "Tindakan ditolak karena tidak termasuk daftar yang diizinkan."
            }
            val command = "settings put system $key $value"
            val output = runXneShizukuCommand(command)
            if (!output.startsWith("OK")) return "Gagal menerapkan $key: $output"
            results.add("$key=$value")
        }
        "Berhasil diterapkan tanpa reboot: " + results.joinToString(", ")
    } catch (e: Exception) {
        "Penerapan gagal: ${e.message ?: e.javaClass.simpleName}"
    }
}

private fun runXneShizukuCommand(command: String): String {
    return try {
        val method = Shizuku::class.java.getDeclaredMethod(
            "newProcess", Array<String>::class.java, Array<String>::class.java, String::class.java
        ).apply { isAccessible = true }
        val process = method.invoke(null, arrayOf("sh", "-c", command + " 2>&1"), null, null) as Process
        val output = process.inputStream.bufferedReader().use { it.readText() }
        val code = process.waitFor()
        process.destroy()
        if (code == 0) "OK" else output.ifBlank { "exit $code" }.take(500)
    } catch (e: Exception) {
        "Shizuku error: ${e.message ?: e.javaClass.simpleName}"
    }
}
