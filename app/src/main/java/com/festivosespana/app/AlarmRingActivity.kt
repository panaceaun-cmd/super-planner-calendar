package com.festivosespana.app

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** Full-screen window when an alarm, a timer or a reminder rings (also over the lock screen): switch off or snooze 5 / 10 / 15 / 30 minutes; a reminder can also be opened in the app. A timer has the word "Timer" at the top. The whole text is shown. */
class AlarmRingActivity : Activity() {
    companion object {
        /** The word "Timer" in the language of the phone (the same words as in the page, table clk_timer); shown at the top of the pop-up of a timer. */
        fun timerLabel(): String = when (NotifActionReceiver.phoneLang()) {
            "ar" -> "المؤقّت"
            "az" -> "Taymer"
            "bg" -> "Таймер"
            "bn" -> "টাইমার"
            "ca" -> "Temporitzador"
            "cs" -> "Časovač"
            "da" -> "Timer"
            "de" -> "Timer"
            "el" -> "Χρονομετρητής"
            "es" -> "Temporizador"
            "et" -> "Taimer"
            "eu" -> "Tenporizadorea"
            "fa" -> "تایمر"
            "fi" -> "Ajastin"
            "fr" -> "Minuteur"
            "gl" -> "Temporizador"
            "he" -> "טיימר"
            "hi" -> "टाइमर"
            "hr" -> "Mjerač vremena"
            "hu" -> "Időzítő"
            "hy" -> "Ժմչփ"
            "id" -> "Timer"
            "it" -> "Timer"
            "ja" -> "タイマー"
            "ka" -> "ტაიმერი"
            "ko" -> "타이머"
            "lt" -> "Laikmatis"
            "lv" -> "Taimeris"
            "ms" -> "Pemasa"
            "nb" -> "Timer"
            "nl" -> "Timer"
            "pa" -> "ਟਾਈਮਰ"
            "pl" -> "Minutnik"
            "pt" -> "Temporizador"
            "ro" -> "Temporizator"
            "ru" -> "Таймер"
            "sk" -> "Časovač"
            "sl" -> "Časovnik"
            "sq" -> "Kohëmatësi"
            "sr" -> "Тајмер"
            "sv" -> "Timer"
            "sw" -> "Kipima muda"
            "th" -> "ตัวจับเวลาถอยหลัง"
            "tl" -> "Timer"
            "tr" -> "Zamanlayıcı"
            "uk" -> "Таймер"
            "ur" -> "ٹائمر"
            "vi" -> "Hẹn giờ"
            "zh" -> "计时器"
            else -> "Timer"
        }

        /** The word "Open" in the language of the phone: the button of a reminder pop-up that opens the reminder in the app. */
        fun openLabel(): String = when (NotifActionReceiver.phoneLang()) {
            "ar" -> "فتح"
            "az" -> "Aç"
            "bg" -> "Отвори"
            "bn" -> "খুলুন"
            "ca" -> "Obre"
            "cs" -> "Otevřít"
            "da" -> "Åbn"
            "de" -> "Öffnen"
            "el" -> "Άνοιγμα"
            "es" -> "Abrir"
            "et" -> "Ava"
            "eu" -> "Ireki"
            "fa" -> "باز کردن"
            "fi" -> "Avaa"
            "fr" -> "Ouvrir"
            "gl" -> "Abrir"
            "he" -> "פתח"
            "hi" -> "खोलें"
            "hr" -> "Otvori"
            "hu" -> "Megnyitás"
            "hy" -> "Բացել"
            "id" -> "Buka"
            "it" -> "Apri"
            "ja" -> "開く"
            "ka" -> "გახსნა"
            "ko" -> "열기"
            "lt" -> "Atidaryti"
            "lv" -> "Atvērt"
            "ms" -> "Buka"
            "nb" -> "Åpne"
            "nl" -> "Openen"
            "pa" -> "ਖੋਲ੍ਹੋ"
            "pl" -> "Otwórz"
            "pt" -> "Abrir"
            "ro" -> "Deschide"
            "ru" -> "Открыть"
            "sk" -> "Otvoriť"
            "sl" -> "Odpri"
            "sq" -> "Hap"
            "sr" -> "Отвори"
            "sv" -> "Öppna"
            "sw" -> "Fungua"
            "th" -> "เปิด"
            "tl" -> "Buksan"
            "tr" -> "Aç"
            "uk" -> "Відкрити"
            "ur" -> "کھولیں"
            "vi" -> "Mở"
            "zh" -> "打开"
            else -> "Open"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 27) { setShowWhenLocked(true); setTurnScreenOn(true) }
        else @Suppress("DEPRECATION") window.addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        build()
    }

    /** The window is a single instance: a second reminder that rings while it is open replaces the text (the first one stays in the notification shade). */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        build()
    }

    private fun build() {
        val nid = intent.getIntExtra("nid", 0)
        val id = intent.getStringExtra("customId") ?: ""
        val title = intent.getStringExtra("title") ?: ""
        val note = intent.getStringExtra("note") ?: ""
        val body = intent.getStringExtra("body") ?: ""
        val isTimer = id.startsWith("tmr_")
        val isAlarm = id.startsWith("alm_")
        val isReminder = !isTimer && !isAlarm
        val d = resources.displayMetrics.density
        fun dp(v: Int) = (v * d).toInt()
        fun finishWith(snooze: Boolean, mins: Int) { NotifActionReceiver.handle(this, snooze, nid, id, title, note, mins); finish() }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL
            setBackgroundColor(Color.parseColor("#1b1b24")); setPadding(dp(24), dp(48), dp(24), dp(24))
        }
        if (isTimer) root.addView(TextView(this).apply { text = timerLabel(); textSize = 22f; setTextColor(Color.parseColor("#ffb74d")); typeface = Typeface.DEFAULT_BOLD; gravity = Gravity.CENTER; setPadding(0, 0, 0, dp(8)) })
        root.addView(TextView(this).apply { text = if (isTimer) "⏲" else if (isAlarm) "⏰" else "🔔"; textSize = 56f; gravity = Gravity.CENTER })
        // the whole text of the reminder (title and note) scrolls when it does not fit; nothing is cut off
        val texts = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL }
        texts.addView(TextView(this).apply { text = title; textSize = 28f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD; gravity = Gravity.CENTER; setPadding(0, dp(12), 0, dp(4)); setTextIsSelectable(false) })
        val sub = if (note.isNotBlank()) note else if (isReminder) body else ""
        if (sub.isNotBlank()) texts.addView(TextView(this).apply { text = sub; textSize = 20f; setTextColor(Color.parseColor("#cfcfd8")); gravity = Gravity.CENTER; setPadding(0, dp(4), 0, dp(4)) })
        root.addView(ScrollView(this).apply { addView(texts, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)) }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        fun btn(text: String, bg: String, fg: Int, size: Float, h: Int, onClick: () -> Unit) = Button(this).apply {
            this.text = text; textSize = size; isAllCaps = false; setTextColor(fg)
            background = GradientDrawable().apply { setColor(Color.parseColor(bg)); cornerRadius = dp(14).toFloat() }
            setOnClickListener { onClick() }
        }.also { root.addView(it, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(h)).apply { topMargin = dp(10) }) }
        for (n in intArrayOf(5, 10, 15, 30)) btn(NotifActionReceiver.snoozeLabel(n), "#34344a", Color.WHITE, 18f, 56) { finishWith(true, n) }
        // a reminder can be opened in the app (the same as a tap on its notification)
        if (isReminder) btn(openLabel(), "#1e88e5", Color.WHITE, 20f, 64) {
            NotifActionReceiver.handle(this, false, nid, id, title, note, 0)
            try {
                startActivity(Intent(this, MainActivity::class.java).apply {
                    action = MainActivity.ACTION_OPEN_REMINDER
                    putExtra("openId", intent.getStringExtra("openId") ?: "")
                    putExtra("openDate", intent.getStringExtra("openDate") ?: "")
                    putExtra("openTitle", title)
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                })
            } catch (e: Exception) { /* the notification still opens it */ }
            finish()
        }
        btn(NotifActionReceiver.offLabel(), "#e53935", Color.WHITE, 22f, 72) { finishWith(false, 0) }
        // draw above the system bars (the buttons must not hide under the navigation bar)
        root.setOnApplyWindowInsetsListener { v, ins ->
            @Suppress("DEPRECATION")
            v.setPadding(dp(24) + ins.systemWindowInsetLeft, dp(48) + ins.systemWindowInsetTop, dp(24) + ins.systemWindowInsetRight, dp(24) + ins.systemWindowInsetBottom)
            ins
        }
        setContentView(root)
    }
}
