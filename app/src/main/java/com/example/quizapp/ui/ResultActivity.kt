package com.example.quizapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.Constants
import com.example.quizapp.MainActivity
import com.example.quizapp.R

class ResultActivity : AppCompatActivity() {
    private lateinit var finishButton: Button
    private lateinit var username: TextView
    private lateinit var score: TextView
    private lateinit var name:String
    private var correctAnswers:Int=0
    private var totalQuestions:Int=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultactivity)
        finishButton=findViewById(R.id.button_finish)
        username=findViewById(R.id.username)
        score=findViewById(R.id.score)

        name=intent.getStringExtra(Constants.USER_NAME)?:"Player"

        correctAnswers=intent.getIntExtra(Constants.CORRECT_ANSWERS,0)

        totalQuestions=intent.getIntExtra(Constants.TOTAL_QUESTIONS,0)
        username.text="Hey! $name"
        score.text="$correctAnswers/$totalQuestions"

        finishButton.setOnClickListener {
            Intent(this, MainActivity::class.java).also {
                startActivity(it)
                finish()
            }
        }

    }
}