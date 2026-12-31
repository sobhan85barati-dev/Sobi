package com.lexigate.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class QuizOverlayActivity : Activity() {
    private var last: Word? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showQuestion()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        showQuestion()
    }

    private fun label(value: String, size: Float) = TextView(this).apply {
        text = value
        textSize = size
        gravity = Gravity.CENTER
        setPadding(0, 16, 0, 16)
    }

    private fun showQuestion() {
        val word = WordRepository.words.filter { it != last }.random()
        last = word
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }
        box.addView(label(getString(R.string.question), 16f))
        box.addView(label(word.english, 34f))
        box.addView(label(word.example, 16f))

        val feedback = label("", 18f)
        val next = Button(this).apply {
            setText(R.string.next)
            isEnabled = false
            setOnClickListener { showQuestion() }
        }
        val buttons = mutableListOf<Button>()
        word.options.forEachIndexed { i, option ->
            val button = Button(this).apply {
                text = option
                setOnClickListener {
                    buttons.forEach { it.isEnabled = false }
                    val ok = i == word.correctIndex
                    record(word, ok)
                    feedback.text = if (ok) getString(R.string.correct)
                        else getString(R.string.wrong, word.persian)
                    next.isEnabled = true
                }
            }
            buttons.add(button)
            box.addView(button)
        }
        box.addView(feedback)
        box.addView(next)
        box.addView(Button(this).apply {
            setText(R.string.close)
            setOnClickListener { finish() }
        })
        setContentView(ScrollView(this).apply {
            isFillViewport = true
            addView(box)
        })
    }

    private fun record(word: Word, ok: Boolean) {
        val p = getSharedPreferences("stats", MODE_PRIVATE)
        val learned = p.getStringSet("learned", emptySet())!!.toMutableSet()
        if (ok) learned.add(word.english)
        p.edit()
            .putInt("total", p.getInt("total", 0) + 1)
            .putInt("correct", p.getInt("correct", 0) + if (ok) 1 else 0)
            .putStringSet("learned", learned)
            .apply()
    }
}
