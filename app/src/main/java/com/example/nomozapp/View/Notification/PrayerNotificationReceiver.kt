package com.example.nomozapp.View.Notification


import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Handler
import android.os.Looper
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.composeapp.R


class PrayerAlarmReceiver : BroadcastReceiver() {
    @SuppressLint("MissingPermission")
    override fun onReceive(context: Context, intent: Intent) {
        val prayerName = intent.getStringExtra("PRAYER_NAME") ?: "Namoz"

        // 🔔 Bildirishnoma chiqarish
        val notification = NotificationCompat.Builder(context, "prayer_channel")
            .setSmallIcon(R.drawable.namoz_icon)
            .setContentTitle("Namoz vaqti")
            .setContentText("$prayerName vaqti bo‘ldi")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        val manager = NotificationManagerCompat.from(context)
        manager.notify(prayerName.hashCode(), notification)

        // 🎵 30 sekund audio chalish
        val soundUri = Uri.parse("android.resource://${context.packageName}/${R.raw.azaan_reminder}")
        val mediaPlayer = MediaPlayer.create(context, soundUri)
        mediaPlayer.start()

        // 30 sekunddan keyin to‘xtatamiz
        Handler(Looper.getMainLooper()).postDelayed({
            if (mediaPlayer.isPlaying) {
                mediaPlayer.stop()
            }
            mediaPlayer.release()
        }, 30_000) // 30 sekund
    }
}
