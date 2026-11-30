package com.example.pes2020prototype

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 18, 29)
    private val accent = Color.rgb(0, 166, 214)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showSplash()
    }

    private fun baseLayout(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
        setPadding(28, 20, 28, 20)
        setBackgroundColor(bg)
    }

    private fun title(text: String, size: Float): TextView = TextView(this).apply {
        this.text = text
        textSize = size
        setTextColor(Color.WHITE)
        typeface = Typeface.create("sans-serif", Typeface.BOLD)
        gravity = Gravity.CENTER
    }

    private fun showSplash() {
        val root = baseLayout()
        root.addView(title("PES 2020", 42f))
        root.addView(title("RECOMPILED • ANDROID PROTOTYPE 0.0.1", 13f))
        val enter = Button(this).apply {
            text = "TOQUE PARA ENTRAR"
            setOnClickListener { showMenu() }
        }
        val params = LinearLayout.LayoutParams(-2, -2)
        params.topMargin = 36
        root.addView(enter, params)
        setContentView(root)
    }

    private fun showMenu() {
        val root = baseLayout()
        root.gravity = Gravity.CENTER
        root.addView(title("PES 2020", 34f))
        root.addView(title("ANDROID NATIVE • PROTÓTIPO 0.0.1", 12f))
        val menu = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(0, 22, 0, 0)
        }
        val options = listOf("KICK OFF", "PATCHES", "SETTINGS", "GRAPHICS DRIVER", "LOG", "CHECK FOR UPDATES", "QUIT")
        options.forEach { label ->
            val b = Button(this).apply {
                text = label
                isAllCaps = false
                setTextColor(Color.WHITE)
                setBackgroundColor(accent)
                setOnClickListener {
                    if (label == "QUIT") finish()
                    else Toast.makeText(this@MainActivity,
                        "$label — demonstração visual; ainda sem função de jogo.",
                        Toast.LENGTH_SHORT).show()
                }
            }
            val p = LinearLayout.LayoutParams(300, 48)
            p.topMargin = 5
            menu.addView(b, p)
        }
        root.addView(menu)
        setContentView(root)
    }
}
