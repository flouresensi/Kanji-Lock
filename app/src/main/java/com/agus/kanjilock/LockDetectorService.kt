package com.agus.kanjilock

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

class LockDetectorService : Service() {

    private lateinit var screenReceiver: BroadcastReceiver

    companion object {
        private const val CHANNEL_ID = "kanji_lock_channel"
        private const val NOTIF_ID = 1

        fun mulai(context: Context) {
            val intent = Intent(context, LockDetectorService::class.java)
            context.startForegroundService(intent)
        }

        fun berhenti(context: Context) {
            context.stopService(Intent(context, LockDetectorService::class.java))
        }
    }

    override fun onCreate() {
        super.onCreate()
        buatNotifChannel()
        startForeground(NOTIF_ID, buatNotifikasi())

        screenReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                if (intent.action == Intent.ACTION_SCREEN_ON) {
                    // Layar baru nyala (mau buka lock screen) -> tampilkan kanji acak
                    val overlayIntent = Intent(context, KanjiOverlayActivity::class.java)
                    overlayIntent.addFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_SINGLE_TOP or
                        Intent.FLAG_ACTIVITY_NO_USER_ACTION
                    )
                    context.startActivity(overlayIntent)
                }
            }
        }
        registerReceiver(screenReceiver, IntentFilter(Intent.ACTION_SCREEN_ON))
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            unregisterReceiver(screenReceiver)
        } catch (e: Exception) {
            // receiver mungkin sudah tidak terdaftar, aman diabaikan
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun buatNotifChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID, "Kanji Lock", NotificationManager.IMPORTANCE_MIN
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    private fun buatNotifikasi(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Kanji Lock aktif")
            .setContentText("Kanji akan muncul tiap layar dinyalakan")
            .setSmallIcon(android.R.drawable.ic_menu_view)
            .setOngoing(true)
            .build()
    }
}
