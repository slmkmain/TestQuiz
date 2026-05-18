package com.example.testquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class Question4Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qests)

        val question = qestData.qests[3]

        val questionText = findViewById<TextView>(R.id.questionText)

        val button1 = findViewById<Button>(R.id.answerButton1)
        val button2 = findViewById<Button>(R.id.answerButton2)
        val button3 = findViewById<Button>(R.id.answerButton3)
        val button4 = findViewById<Button>(R.id.answerButton4)

        questionText.text = question.qestText

        button1.text = question.answer[0]
        button2.text = question.answer[1]
        button3.text = question.answer[2]
        button4.text = question.answer[3]

        fun checkAnswer(answer: String) {

            if (answer == question.niceAnswer) {
                qestData.niceAnswer++
            }

            startActivity(Intent(this, ResultActivity::class.java))
        }

        button1.setOnClickListener {
            checkAnswer(button1.text.toString())
        }

        button2.setOnClickListener {
            checkAnswer(button2.text.toString())
        }

        button3.setOnClickListener {
            checkAnswer(button3.text.toString())
        }

        button4.setOnClickListener {
            checkAnswer(button4.text.toString())
        }
    }
}