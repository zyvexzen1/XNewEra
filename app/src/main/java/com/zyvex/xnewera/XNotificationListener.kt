package com.zyvex.xnewera

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class XNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        super.onNotificationPosted(sbn)
        val notification = sbn?.notification ?: return
        val extras = notification.extras
        val title = extras.getCharSequence("android.title")?.toString().orEmpty()
        val text = extras.getCharSequence("android.text")?.toString().orEmpty()
        XOverlayService.notificationCount = activeNotifications?.size ?: 0
        XOverlayService.latestNotification = listOf(title, text).filter { it.isNotBlank() }.joinToString(": ").take(80)
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        super.onNotificationRemoved(sbn)
        XOverlayService.notificationCount = activeNotifications?.size ?: 0
    }

    override fun onListenerConnected() {
        super.onListenerConnected()
        XOverlayService.notificationCount = activeNotifications?.size ?: 0
    }
}
