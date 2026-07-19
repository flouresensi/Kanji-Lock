package com.agus.kanjilock

import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class KanjiOverlayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Supaya muncul DI ATAS lock screen, tanpa membuka kuncinya
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
            )
        }

        setContentView(R.layout.activity_kanji_overlay)

        val kanji = KanjiData.acak()
        findViewById<TextView>(R.id.tvKanji).text = kanji.karakter
        findViewById<TextView>(R.id.tvBaca).text = kanji.baca
        findViewById<TextView>(R.id.tvArti).text = kanji.arti

        // Tap di mana saja untuk lanjut ke lock screen asli
        findViewById<android.widget.LinearLayout>(R.id.root)
            .setOnClickListener { finish() }
    }
}
