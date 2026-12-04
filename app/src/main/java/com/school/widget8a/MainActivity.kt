package com.school.widget8a

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("subs", Context.MODE_PRIVATE)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#141518"))
            setPadding(48, 64, 48, 48)
        }

        val title = TextView(this).apply {
            text = "Замены 8А (на 18 часов)"
            textSize = 20f
            setTextColor(Color.parseColor("#FF5500"))
        }

        val hint = TextView(this).apply {
            text = "Формат (каждый с новой строки):\n0: Физика (316)\n6: Отмена"
            textSize = 13f
            setTextColor(Color.parseColor("#AAAAAA"))
            setPadding(0, 16, 0, 24)
        }

        val input = EditText(this).apply {
            setText(prefs.getString("raw_text", ""))
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#1F2126"))
            setPadding(32, 32, 32, 32)
            minLines = 5
        }

        val btnSave = Button(this).apply {
            text = "СОХРАНИТЬ И ОБНОВИТЬ ВИДЖЕТ"
            setBackgroundColor(Color.parseColor("#FF5500"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                val txt = input.text.toString().trim()
                val exp = System.currentTimeMillis() + 18 * 3600 * 1000L
                prefs.edit().putString("raw_text", txt).putLong("exp", exp).apply()
                refreshWidget()
                finish()
            }
        }

        val btnClear = Button(this).apply {
            text = "СБРОСИТЬ ЗАМЕНЫ"
            setBackgroundColor(Color.parseColor("#333333"))
            setTextColor(Color.LTGRAY)
            setOnClickListener {
                prefs.edit().clear().apply()
                input.setText("")
                refreshWidget()
                finish()
            }
        }

        root.addView(title)
        root.addView(hint)
        root.addView(input)
        root.addView(btnSave)
        root.addView(btnClear)
        setContentView(root)
    }

    private fun refreshWidget() {
        val intent = Intent(this, ScheduleWidget::class.java).apply {
            action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
        }
        val ids = AppWidgetManager.getInstance(this)
            .getAppWidgetIds(ComponentName(this, ScheduleWidget::class.java))
        intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids)
        sendBroadcast(intent)
    }
}
