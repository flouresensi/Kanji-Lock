package com.agus.kanjilock

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // Catatan: user perlu buka app sekali & tekan "Aktifkan" lagi
            // setelah restart HP karena butuh izin overlay yang sudah diberikan.
            LockDetectorService.mulai(context)
        }
    }
}
