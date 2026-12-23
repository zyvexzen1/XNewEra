package com.zyvex.xnewera

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Color as AndroidColor
import android.graphics.PixelFormat
import android.os.BatteryManager
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import java.util.Locale
import kotlin.math.max

class XOverlayService : Service() {
    companion object {
        const val ACTION_START = "com.zyvex.xnewera.overlay.START"
        const val ACTION_STOP = "com.zyvex.xnewera.overlay.STOP"
        const val EXTRA_MODE = "mode"
        @Volatile var latestNotification: String = "Menunggu notifikasi"
        @Volatile var notificationCount: Int = 0
    }

    private lateinit var windowManager: WindowManager
    private var overlayView: TextView? = null
    private var mode: String = "island"
    private val handler = Handler(Looper.getMainLooper())
    private val refresh = object : Runnable {
        override fun run() {
            updateText()
            handler.postDelayed(this, 1800)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP -> {
                stopOverlay()
                stopSelf()
                return START_NOT_STICKY
            }
            ACTION_START -> {
                mode = intent.getStringExtra(EXTRA_MODE) ?: "island"
                startForeground(8201, buildNotification())
                showOverlay()
            }
        }
        return START_STICKY
    }

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        createChannel()
    }

    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(
                NotificationChannel("xne_overlay", "X New Era Overlay", NotificationManager.IMPORTANCE_LOW)
            )
        }
    }

    private fun buildNotification(): Notification {
        val builder = if (Build.VERSION.SDK_INT >= 26) Notification.Builder(this, "xne_overlay")
            else @Suppress("DEPRECATION") Notification.Builder(this)
        return builder
            .setSmallIcon(android.R.drawable.ic_menu_view)
            .setContentTitle("X New Era aktif")
            .setContentText("Overlay berjalan. Ketuk Stop dari aplikasi untuk menutup.")
            .setOngoing(true)
            .build()
    }

    private fun showOverlay() {
        if (!android.provider.Settings.canDrawOverlays(this)) {
            stopSelf()
            return
        }
        stopOverlay()
        val view = TextView(this).apply {
            setTextColor(AndroidColor.WHITE)
            textSize = if (mode == "island") 11f else 12f
            setPadding(22, 13, 22, 13)
            setBackgroundColor(AndroidColor.rgb(10, 22, 38))
            elevation = 14f
            setOnTouchListener(DragTouchListener())
        }
        val type = if (Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else WindowManager.LayoutParams.TYPE_PHONE
        val width = if (mode == "island") WindowManager.LayoutParams.WRAP_CONTENT else dp(255)
        val params = WindowManager.LayoutParams(
            width,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = if (mode == "island") Gravity.TOP or Gravity.CENTER_HORIZONTAL else Gravity.TOP or Gravity.END
            x = if (mode == "island") 0 else dp(12)
            y = dp(34)
        }
        overlayView = view
        runCatching { windowManager.addView(view, params) }.onFailure { stopSelf() }
        updateText()
        handler.removeCallbacks(refresh)
        handler.post(refresh)
    }

    private fun updateText() {
        val view = overlayView ?: return
        val battery = registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = battery?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val temp = battery?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
        val charging = battery?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) == BatteryManager.BATTERY_STATUS_CHARGING
        val tempText = if (temp >= 0) String.format(Locale.US, "%.1f°C", temp / 10f) else "--°C"
        val batteryText = if (level >= 0) "$level%" else "--%"
        val last = latestNotification.take(48)
        view.text = if (mode == "island") {
            "● XNE   $batteryText  $tempText  ${if (charging) "⚡" else ""}  • $notificationCount"
        } else {
            "X NEW ERA  •  FLOATING PANEL\nBattery  $batteryText   $tempText\n${if (charging) "Charging" else "Battery"}  •  Notifications: $notificationCount\n$last"
        }
    }

    private fun stopOverlay() {
        handler.removeCallbacks(refresh)
        overlayView?.let { view -> runCatching { windowManager.removeView(view) } }
        overlayView = null
    }

    override fun onDestroy() {
        stopOverlay()
        super.onDestroy()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private inner class DragTouchListener : View.OnTouchListener {
        private var startX = 0
        private var startY = 0
        private var touchX = 0f
        private var touchY = 0f
        override fun onTouch(v: View, event: MotionEvent): Boolean {
            val params = v.layoutParams as? WindowManager.LayoutParams ?: return false
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = params.x
                    startY = params.y
                    touchX = event.rawX
                    touchY = event.rawY
                    return true
                }
                MotionEvent.ACTION_MOVE -> {
                    params.x = startX + (event.rawX - touchX).toInt()
                    params.y = max(0, startY + (event.rawY - touchY).toInt())
                    runCatching { windowManager.updateViewLayout(v, params) }
                    return true
                }
            }
            return true
        }
    }
}
