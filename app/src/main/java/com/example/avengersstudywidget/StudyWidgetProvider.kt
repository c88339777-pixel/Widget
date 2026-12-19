package com.example.avengersstudywidget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class StudyWidgetProvider : AppWidgetProvider() {
    companion object {
        private const val ACTION_TOGGLE = "com.example.avengersstudywidget.TOGGLE"
        private const val ACTION_NEXT = "com.example.avengersstudywidget.NEXT"
        private const val ACTION_PREV = "com.example.avengersstudywidget.PREV"

        private val days = listOf(
            arrayOf("یکشنبه ۲۹ آذر", "ریاضی — نیمه اول فصل", "فارسی — درس ۱", "دینی — درس ۱"),
            arrayOf("دوشنبه ۳۰ آذر", "زیست — فصل ۳", "جغرافیا — درس ۱", "زبان — بخش اول"),
            arrayOf("سه‌شنبه ۱ دی", "فیزیک — نیمه اول فصل", "فارسی — درس ۲ و ۳", "عربی — درس ۴"),
            arrayOf("چهارشنبه ۲ دی", "زیست — ادامه فصل ۳ و گفتار", "دینی — درس ۲ و ۳", "زبان — بخش دوم"),
            arrayOf("پنجشنبه ۳ دی", "ریاضی — نیمه دوم فصل و تمرین", "جغرافیا — درس ۲", "فارسی — درس ۴"),
            arrayOf("جمعه ۴ دی", "زیست — فصل ۴", "شیمی — مرور فصل اول", "دینی — درس ۴"),
            arrayOf("شنبه ۵ دی", "فیزیک — نیمه دوم فصل و تمرین", "فارسی — درس ۵", "زبان — بخش سوم"),
            arrayOf("یکشنبه ۶ دی", "زیست — مرور فصل‌های خوانده‌شده", "دینی — درس ۵ و ۶", "زبان — تکمیل"),
            arrayOf("دوشنبه ۷ دی", "مرور ریاضی و فیزیک", "مرور فارسی و عربی", "مرور نقاط ضعف")
        )

        private fun updateOne(context: Context, manager: AppWidgetManager, id: Int) {
            val prefs = context.getSharedPreferences("study", Context.MODE_PRIVATE)
            val day = prefs.getInt("day_$id", 0).coerceIn(0, 8)
            val views = RemoteViews(context.packageName, R.layout.widget_study)
            val data = days[day]
            views.setTextViewText(R.id.day, "روز ${day + 1} • ${data[0]}")
            val completed = (0..2).count { prefs.getBoolean("done_${day}_$it", false) }
            val total = (0..8).sumOf { d -> (0..2).count { i -> prefs.getBoolean("done_${d}_$i", false) } }
            views.setTextViewText(R.id.progress, "$total/27")
            views.setProgressBar(R.id.progress_bar, 27, total, false)
            val ids = intArrayOf(R.id.task1, R.id.task2, R.id.task3)
            for (i in 0..2) {
                val mark = if (prefs.getBoolean("done_${day}_$i", false)) "☑ " else "□ "
                views.setTextViewText(ids[i], mark + data[i + 1])
                val intent = Intent(context, StudyWidgetProvider::class.java).apply {
                    action = ACTION_TOGGLE
                    putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id)
                    putExtra("task", i)
                    putExtra("day", day)
                }
                views.setOnClickPendingIntent(ids[i], PendingIntent.getBroadcast(
                    context, id * 100 + day * 3 + i, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE))
            }
            setNav(context, views, id, ACTION_PREV, R.id.previous)
            setNav(context, views, id, ACTION_NEXT, R.id.next)
            manager.updateAppWidget(id, views)
        }

        private fun setNav(context: Context, views: RemoteViews, id: Int, action: String, viewId: Int) {
            val intent = Intent(context, StudyWidgetProvider::class.java).apply {
                this.action = action
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id)
            }
            views.setOnClickPendingIntent(viewId, PendingIntent.getBroadcast(
                context, id * 1000 + if (action == ACTION_NEXT) 1 else 2, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE))
        }
    }

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { updateOne(context, manager, it) }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        val manager = AppWidgetManager.getInstance(context)
        val id = intent.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, -1)
        if (id == -1) return
        val prefs = context.getSharedPreferences("study", Context.MODE_PRIVATE)
        when (intent.action) {
            ACTION_TOGGLE -> {
                val d = intent.getIntExtra("day", 0)
                val t = intent.getIntExtra("task", 0)
                val key = "done_${d}_$t"
                prefs.edit().putBoolean(key, !prefs.getBoolean(key, false)).apply()
            }
            ACTION_NEXT -> prefs.edit().putInt("day_$id", (prefs.getInt("day_$id", 0) + 1).coerceAtMost(8)).apply()
            ACTION_PREV -> prefs.edit().putInt("day_$id", (prefs.getInt("day_$id", 0) - 1).coerceAtLeast(0)).apply()
        }
        updateOne(context, manager, id)
    }
}
