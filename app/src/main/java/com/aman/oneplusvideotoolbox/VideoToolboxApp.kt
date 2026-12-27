package com.aman.oneplusvideotoolbox

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class VideoToolboxApp : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java) ?: return

            val toolboxChannel = NotificationChannel(
                CHANNEL_TOOLBOX,
                "Video Toolbox Overlay",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Keeps the floating Video Toolbox bubble active"
            }

            val captureChannel = NotificationChannel(
                CHANNEL_CAPTURE,
                "Screen Recording & Capture",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Active during screen recording or screenshot capture"
            }

            manager.createNotificationChannel(toolboxChannel)
            manager.createNotificationChannel(captureChannel)
        }
    }

    companion object {
        const val CHANNEL_TOOLBOX = "video_toolbox_channel"
        const val CHANNEL_CAPTURE = "media_capture_channel"
    }
}
