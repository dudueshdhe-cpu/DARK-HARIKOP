package com.darkharikop.demo

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {
    private val purple = Color.rgb(174, 90, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(10, 8, 16)
        window.navigationBarColor = Color.BLACK
        showHome()
    }

    private fun base() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER_HORIZONTAL
        setPadding(24, 36, 24, 24)
        setBackgroundColor(Color.rgb(10, 8, 16))
    }

    private fun title(text: String, size: Float) =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(8, 12, 8, 12)
        }

    private fun action(text: String, onClick: () -> Unit) =
        Button(this).apply {
            this.text = text
            setTextColor(Color.WHITE)
            setOnClickListener { onClick() }
        }

    private fun showHome() {
        val root = base()
        root.addView(title("DARK", 38f))
        root.addView(title("HARIKOP", 30f).apply {
            setTextColor(purple)
        })
        root.addView(title("Тренировочная демо-арена", 16f))
        root.addView(action("VISUALS") {
            showPanel("VISUALS", "Подсветка тренировочных целей")
        })
        root.addView(action("AIM") {
            showPanel("AIM", "Демонстрация настройки прицела")
        })
        root.addView(action("MISC") {
            showPanel("MISC", "Настройки тренировочной арены")
        })
        root.addView(title("Самостоятельное демо-приложение", 12f))
        setContentView(root)
    }

    private fun showPanel(name: String, description: String) {
        val root = base()
        root.addView(title(name, 30f).apply {
            setTextColor(purple)
        })
        root.addView(title(description, 17f))
        root.addView(action("Подсветка целей: ВКЛ / ВЫКЛ") {})
        root.addView(action("Круг FOV: ВКЛ / ВЫКЛ") {})
        root.addView(action("Назад") { showHome() })
        setContentView(root)
    }
}
