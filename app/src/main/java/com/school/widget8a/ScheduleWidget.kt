package com.school.widget8a

import android.app.*
import android.appwidget.*
import android.content.*
import android.graphics.Color
import android.os.*
import android.view.View
import android.widget.RemoteViews
import java.util.Calendar

class ScheduleWidget : AppWidgetProvider() {

  override fun onUpdate(
    c: Context,
    m: AppWidgetManager,
    ids: IntArray
  ) {
    ids.forEach { updateWidget(c, m, it) }
  }

  override fun onReceive(c: Context, i: Intent) {
    super.onReceive(c, i)
    val m = AppWidgetManager.getInstance(c)
    val cn = ComponentName(c, ScheduleWidget::class.java)
    onUpdate(c, m, m.getAppWidgetIds(cn))
  }

  companion object {
    private val BELLS = mapOf(
      -1 to ("09:40" to "10:20"),
      0 to ("13:15" to "13:55"),
      1 to ("14:00" to "14:40"),
      2 to ("14:50" to "15:30"),
      3 to ("15:40" to "16:20"),
      4 to ("16:25" to "17:05"),
      5 to ("17:10" to "17:50"),
      6 to ("17:55" to "18:35")
    )

    private val BASE = mapOf(
      Calendar.MONDAY to mapOf(
        0 to "Русский язык (211)",
        1 to "Разговор о важном (210)",
        2 to "Английский язык (216)",
        3 to "Геометрия (311)",
        4 to "Геометрия (311)",
        5 to "География (213)",
        6 to "История (206)"
      ),
      Calendar.TUESDAY to mapOf(
        0 to "Русский язык (208)",
        1 to "Английский язык (216)",
        2 to "История (106)",
        3 to "Труд / технология (107)",
        4 to "Алгебра (311)",
        5 to "Биология (215)",
        6 to "Башк. яз (307 / 317)"
      ),
      Calendar.WEDNESDAY to mapOf(
        0 to "Русский язык (216)",
        1 to "Литература (210)",
        2 to "Химия (214)",
        3 to "История (307)",
        4 to "Алгебра (311)",
        5 to "Английский язык (216)",
        6 to "Физика (316)"
      ),
      Calendar.THURSDAY to mapOf(
        -1 to "Россия — мои горизонты",
        0 to "ОБЗР (206)",
        1 to "Литература (210)",
        2 to "Родной язык (210)",
        3 to "Алгебра (311)",
        4 to "Физика (316)",
        5 to "Химия (214)"
      ),
      Calendar.FRIDAY to mapOf(
        0 to "Родная литература",
        1 to "География (213)",
        2 to "Физ-ра (спортзал)",
        3 to "Физ-ра (спортзал)",
        4 to "Статистика (311)",
        5 to "Информ. (109 / 314)",
        6 to "Биология (215)"
      )
    )

    private fun toSec(t: String): Int {
      val p = t.split(":").map { it.toInt() }
      return p[0] * 3600 + p[1] * 60
    }package com.school.widget8a

import android.app.*
import android.appwidget.*
import android.content.*
import android.graphics.Color
import android.os.*
import android.view.View
import android.widget.RemoteViews
import java.util.Calendar

class ScheduleWidget : AppWidgetProvider() {

  override fun onUpdate(
    c: Context,
    m: AppWidgetManager,
    ids: IntArray
  ) {
    ids.forEach { updateWidget(c, m, it) }
  }

  override fun onReceive(c: Context, i: Intent) {
    super.onReceive(c, i)
    val m = AppWidgetManager.getInstance(c)
    val cn = ComponentName(c, ScheduleWidget::class.java)
    onUpdate(c, m, m.getAppWidgetIds(cn))
  }

  companion object {
    private val BELLS = mapOf(
      -1 to ("09:40" to "10:20"),
      0 to ("13:15" to "13:55"),
      1 to ("14:00" to "14:40"),
      2 to ("14:50" to "15:30"),
      3 to ("15:40" to "16:20"),
      4 to ("16:25" to "17:05"),
      5 to ("17:10" to "17:50"),
      6 to ("17:55" to "18:35")
    )

    private val BASE = mapOf(
      Calendar.MONDAY to mapOf(
        0 to "Русский язык (211)",
        1 to "Разговор о важном (210)",
        2 to "Английский язык (216)",
        3 to "Геометрия (311)",
        4 to "Геометрия (311)",
        5 to "География (213)",
        6 to "История (206)"
      ),
      Calendar.TUESDAY to mapOf(
        0 to "Русский язык (208)",
        1 to "Английский язык (216)",
        2 to "История (106)",
        3 to "Труд / технология (107)",
        4 to "Алгебра (311)",
        5 to "Биология (215)",
        6 to "Башк. яз (307 / 317)"
      ),
      Calendar.WEDNESDAY to mapOf(
        0 to "Русский язык (216)",
        1 to "Литература (210)",
        2 to "Химия (214)",
        3 to "История (307)",
        4 to "Алгебра (311)",
        5 to "Английский язык (216)",
        6 to "Физика (316)"
      ),
      Calendar.THURSDAY to mapOf(
        -1 to "Россия — мои горизонты",
        0 to "ОБЗР (206)",
        1 to "Литература (210)",
        2 to "Родной язык (210)",
        3 to "Алгебра (311)",
        4 to "Физика (316)",
        5 to "Химия (214)"
      ),
      Calendar.FRIDAY to mapOf(
        0 to "Родная литература",
        1 to "География (213)",
        2 to "Физ-ра (спортзал)",
        3 to "Физ-ра (спортзал)",
        4 to "Статистика (311)",
        5 to "Информ. (109 / 314)",
        6 to "Биология (215)"
      )
    )

    private fun toSec(t: String): Int {
      val p = t.split(":").map { it.toInt() }
      return p[0] * 3600 + p[1] * 60
    }if (!done) {
          v.setTextViewText(R.id.tv_status, "ГОТОВО")
          v.setTextViewText(R.id.tv_now, "Уроки закончились")
          v.setTextViewText(R.id.tv_timer_prefix, "Можно домой")
          v.setTextColor(R.id.tv_timer_prefix, cyan)
          v.setViewVisibility(R.id.chronometer, View.GONE)
          v.setTextViewText(R.id.tv_next, "На сегодня всё")
        }
      }

      mgr.updateAppWidget(id, v)
      wakeup(c, now, nextWake)
    }

    private fun wakeup(c: Context, now: Int, target: Int?) {
      val am = c.getSystemService(Context.ALARM_SERVICE) as AlarmManager
      val intent = Intent(c, ScheduleWidget::class.java).apply {
        action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
      }
      val pi = PendingIntent.getBroadcast(
        c, 101, intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
      )
      val delay = if (target != null && target > now) {
        (target - now) * 1000L + 500L
      } else 3600 * 1000L

      val at = System.currentTimeMillis() + delay
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
          !am.canScheduleExactAlarms()) {
        am.set(AlarmManager.RTC_WAKEUP, at, pi)
      } else {
        am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi)
      }
    }
  }
}
