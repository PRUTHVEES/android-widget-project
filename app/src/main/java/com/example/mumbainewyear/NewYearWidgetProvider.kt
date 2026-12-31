package com.example.mumbainewyear

import android.app.AlarmManager
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.SystemClock
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class NewYearWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { updateOne(context, manager, it) }
        scheduleRefresh(context)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_REFRESH) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, NewYearWidgetProvider::class.java))
            ids.forEach { updateOne(context, manager, it) }
            scheduleRefresh(context)
        }
    }

    override fun onEnabled(context: Context) { scheduleRefresh(context) }
    override fun onDisabled(context: Context) {
        val alarm = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarm.cancel(refreshPendingIntent(context))
    }

    private fun updateOne(context: Context, manager: AppWidgetManager, id: Int) {
        val views = RemoteViews(context.packageName, R.layout.widget_new_year)
        val tz = TimeZone.getTimeZone("Asia/Kolkata")
        val now = System.currentTimeMillis()
        val target = newYearMillis()
        val remaining = (target - now).coerceAtLeast(0L)
        val days = remaining / DAY_MS
        val remainder = remaining % DAY_MS

        val dateFormat = SimpleDateFormat("EEEE · dd MMMM yyyy", Locale.ENGLISH).apply { timeZone = tz }
        views.setTextViewText(R.id.live_date, dateFormat.format(Date(now)).uppercase(Locale.ENGLISH))
        views.setTextViewText(R.id.days_value, String.format(Locale.ENGLISH, "%02d DAYS", days))

        // The Android Chronometer runs locally between refreshes, so seconds tick smoothly.
        val chrono = SystemClock.elapsedRealtime() + remainder
        views.setChronometer(R.id.countdown_chrono, chrono, "%s", true)
        views.setChronometerCountDown(R.id.countdown_chrono, true)
        views.setViewVisibility(R.id.countdown_chrono, android.view.View.VISIBLE)
        if (remaining == 0L) {
            views.setTextViewText(R.id.days_value, "2027")
            views.setTextViewText(R.id.countdown_chrono, "00:00:00")
        }
        manager.updateAppWidget(id, views)
    }

    private fun scheduleRefresh(context: Context) {
        val alarm = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pi = refreshPendingIntent(context)
        // Inexact repeating alarm is battery-friendly; the on-widget Chronometer handles seconds.
        alarm.setInexactRepeating(AlarmManager.ELAPSED_REALTIME, SystemClock.elapsedRealtime() + 60_000L, 60_000L, pi)
    }

    private fun refreshPendingIntent(context: Context): PendingIntent {
        val intent = Intent(context, NewYearWidgetProvider::class.java).setAction(ACTION_REFRESH)
        return PendingIntent.getBroadcast(context, 2027, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }

    private fun newYearMillis(): Long {
        val format = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).apply { timeZone = TimeZone.getTimeZone("Asia/Kolkata") }
        return format.parse("2027-01-01 00:00:00")!!.time
    }

    companion object {
        private const val ACTION_REFRESH = "com.example.mumbainewyear.ACTION_REFRESH"
        private const val DAY_MS = 86_400_000L
    }
}
