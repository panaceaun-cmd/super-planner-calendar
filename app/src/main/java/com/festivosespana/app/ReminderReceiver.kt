package com.festivosespana.app

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val mode = intent.getStringExtra("mode") ?: "holiday"
        val name = intent.getStringExtra("holidayName") ?: "Recordatorio"
        val daysBefore = intent.getIntExtra("daysBefore", 0)
        val note = intent.getStringExtra("note") ?: ""
        // "Silent mode": the page marks the alarm id with "~q" -> pop-up only, no sound.
        // Vibration is a separate switch: "~nv" = no vibration; a silent reminder vibrates only with "~v" (a silent one saved before the switch did not vibrate)
        val alarmId = intent.getStringExtra("customId") ?: ""
        val silent = alarmId.endsWith("~q")
        val vibrate = if (silent) alarmId.contains("~v") else !alarmId.contains("~nv")
        // own melody of this reminder / plan / section (volume, seconds, repeats), or the one from the settings
        val cfg = ReminderSound.cfgFor(context, alarmId)
        val attempt = intent.getIntExtra("attempt", 0)

        val body = when {
            mode == "custom" && note.isNotBlank() -> note
            daysBefore == 0 -> "¡Es hoy!"
            daysBefore == 1 -> "Mañana"
            else -> "En $daysBefore días"
        }

        // The channel itself is silent: the app plays the sound chosen in its settings (ReminderSound),
        // so the volume slider and the chosen melody apply. A channel's sound cannot be changed after
        // creation, hence a new channel id; the old one is removed.
        val channelId = if (vibrate) "festivos_reminders_v2" else "festivos_reminders_silent"   // the channel decides the vibration; the sound is played by the app
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            nm.deleteNotificationChannel("festivos_reminders")
            val channel = NotificationChannel(
                channelId, if (vibrate) "Recordatorios" else "Recordatorios sin vibración", NotificationManager.IMPORTANCE_HIGH
            ).apply {
                setSound(null, null)
                enableVibration(vibrate)
            }
            nm.createNotificationChannel(channel)
        }

        // Tap on the notification opens the app on this reminder (own reminder: edit form; holiday: that day's sheet)
        val notifId = (mode + name + daysBefore).hashCode()
        val open = Intent(context, MainActivity::class.java).apply {
            action = MainActivity.ACTION_OPEN_REMINDER
            putExtra("openId", intent.getStringExtra("customId") ?: "")
            putExtra("openDate", intent.getStringExtra("anchorDateISO") ?: "")
            putExtra("openTitle", name)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val contentPi = PendingIntent.getActivity(
            context, notifId, open, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // action buttons: snooze 10 minutes / done
        val (snoozeText, doneText) = NotifActionReceiver.labels()
        fun actionPi(act: String, code: Int): PendingIntent = PendingIntent.getBroadcast(
            context, notifId xor code, Intent(context, NotifActionReceiver::class.java).setAction(act)
                .putExtra("nid", notifId).putExtra("customId", alarmId).putExtra("title", name).putExtra("note", note),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // alarm clock / timer: a full pop-up (switch off / snooze 5, 10, 15, 30 min), also over the lock screen; a tap on the notification opens it too
        // a timer of the clock panel ("tmr_") gets the same pop-up as an alarm clock, with the word "Timer" at the top
        val isAlarm = alarmId.startsWith("alm_") || alarmId.startsWith("tmr_")
        // every reminder (not only an alarm or a timer) gets the full-screen window: snooze / switch off / open the reminder
        val ringIntent: Intent? =
            Intent(context, AlarmRingActivity::class.java).putExtra("nid", notifId).putExtra("customId", alarmId).putExtra("title", name).putExtra("note", note)
                .putExtra("body", body).putExtra("openId", alarmId).putExtra("openDate", intent.getStringExtra("anchorDateISO") ?: "")
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val ringPi = ringIntent?.let {
            PendingIntent.getActivity(context, notifId xor 0x53, it, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(name)
            .setContentText(body)
            // expanded notification shows the whole text instead of one cut line
            .setStyle(NotificationCompat.BigTextStyle().setBigContentTitle(name).bigText(body))
            .setContentIntent(if (isAlarm) (ringPi ?: contentPi) else contentPi)   // a tap on a reminder opens it in the app; an alarm / timer opens its window
            .apply { if (ringPi != null) setFullScreenIntent(ringPi, true) }   // over the lock screen
            .addAction(0, snoozeText, actionPi(NotifActionReceiver.ACTION_SNOOZE, 0x51))
            .addAction(0, if (isAlarm) NotifActionReceiver.offLabel() else doneText, actionPi(NotifActionReceiver.ACTION_DONE, 0x52))
            .setAutoCancel(true)
            .setOnlyAlertOnce(true)      // the sound service re-posts this very notification; that must not pop up again
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            // an alarm clock is an "alarm" for Android: that is what lets its full-screen menu open over the lock screen
            .setCategory(if (isAlarm) NotificationCompat.CATEGORY_ALARM else NotificationCompat.CATEGORY_REMINDER)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            // no setSilent(): it would also stop the pop-up; the silent channel already has no sound and no vibration
            .build()

        // wake the screen up (for 60 seconds) so the full-screen window appears over the lock screen
        run {
            try {
                val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
                @Suppress("DEPRECATION")
                pm.newWakeLock(PowerManager.FULL_WAKE_LOCK or PowerManager.ACQUIRE_CAUSES_WAKEUP or PowerManager.ON_AFTER_RELEASE, "festivos:alarm")
                    .acquire(60_000L)
            } catch (e: Exception) { /* no wake lock: the notification still wakes the screen */ }
        }

        // a repeat is a fresh pop-up, not an update of the one that is still in the shade
        if (attempt > 0) NotificationManagerCompat.from(context).cancel(notifId)
        NotificationManagerCompat.from(context).notify(notifId, notification)

        // Alarm clock: open the full-screen menu (switch off / snooze) at once. Before Android 10 an app may start it from here;
        // from Android 10 only with the "display over other apps" permission - without it the full-screen notification above is
        // shown over the lock screen, and a tap on the notification opens the menu while the phone is in use.
        if (ringIntent != null && (Build.VERSION.SDK_INT < 29 || Settings.canDrawOverlays(context))) {
            try { context.startActivity(ringIntent) } catch (e: Exception) { /* the notification still shows it */ }
        }

        // Play the reminder sound. Up to 8 s: goAsync keeps the receiver alive until playback ends.
        // Longer melodies (up to 300 s) are played by a foreground service; if the system refuses to start it, the first 8 s play here.
        if (!silent) {
            var inService = false
            if (cfg.durSec > 8 && cfg.vol > 0) {
                inService = try { SoundService.start(context.applicationContext, cfg, name, notifId, notification); true } catch (e: Exception) { false }
            }
            if (!inService) {
                val pending = goAsync()
                ReminderSound.play(context.applicationContext, cfg.copy(durSec = minOf(cfg.durSec, 8))) { pending.finish() }
            }
        }

        // "Remind again": the next repeat, until the user opens the app (see MainActivity.onResume)
        if (cfg.rep > 1 && attempt + 1 < cfg.rep) {
            ReminderRepeat.schedule(context.applicationContext, intent, "$alarmId|$name|$daysBefore", attempt + 1, cfg.gapMin)
        }

        // a repeat only repeats; the next regular occurrence of a recurring reminder is armed by the first firing
        if (mode == "custom" && attempt == 0) {
            val customId = intent.getStringExtra("customId") ?: return
            val anchorDateISO = intent.getStringExtra("anchorDateISO") ?: return
            val time = intent.getStringExtra("time") ?: "09:00"
            val recurrence = intent.getStringExtra("recurrence") ?: "none"
            NotificationScheduler.advanceCustomAfterFiring(
                context, customId, name, note, anchorDateISO, time, recurrence, daysBefore
            )
        }
    }
}
