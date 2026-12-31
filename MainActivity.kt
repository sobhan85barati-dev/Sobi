package com.lexigate.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var stats: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        stats = TextView(this).apply {
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 48)
        }
        val quiz = Button(this).apply {
            setText(R.string.start_quiz)
            setOnClickListener { startActivity(Intent(context, QuizOverlayActivity::class.java)) }
        }
        val settings = Button(this).apply {
            setText(R.string.open_accessibility)
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
            addView(stats)
            addView(quiz)
            addView(settings)
        })
    }

    override fun onResume() {
        super.onResume()
        val p = getSharedPreferences("stats", MODE_PRIVATE)
        val total = p.getInt("total", 0)
        val correct = p.getInt("correct", 0)
        val learned = p.getStringSet("learned", emptySet())!!.size
        val accuracy = if (total == 0) 0 else correct * 100 / total
        stats.text = getString(R.string.stats, learned, WordRepository.words.size, total, correct, accuracy)
    }
}
