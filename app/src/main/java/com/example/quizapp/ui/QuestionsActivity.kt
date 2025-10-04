package com.example.quizapp.ui

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.Constants
import com.example.quizapp.R
import com.example.quizapp.model.Question


class QuestionsActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var progressbar: ProgressBar
    private lateinit var textProgress: TextView
    private lateinit var textQuestion: TextView
    private lateinit var pokemonimage: ImageView
    private lateinit var textOptionOne: TextView
    private lateinit var textOptionTwo: TextView
    private lateinit var textOptionThree: TextView
    private lateinit var textOptionFour: TextView
    private lateinit var buttonCheck: Button

    private var currentPosition = 1
    private lateinit var questionsList: MutableList<Question>
    private var selectedAnswer = 0
    private lateinit var currentQuestion: Question
    private var answered = false
    private var score = 0
    private lateinit var name: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_questions)

        // Load questions
        questionsList = Constants.getQuestions()

        // Initialize views
        progressbar = findViewById(R.id.progressBar)
        textProgress = findViewById(R.id.text_view_progress)
        textQuestion = findViewById(R.id.question_text_view)
        pokemonimage = findViewById(R.id.pokemon)
        textOptionOne = findViewById(R.id.text_view_option_one)
        textOptionTwo = findViewById(R.id.text_view_option_two)
        textOptionThree = findViewById(R.id.text_view_option_three)
        textOptionFour = findViewById(R.id.text_view_option_four)
        buttonCheck = findViewById(R.id.button_check)

        // Set progress bar max to number of questions
        progressbar.max = questionsList.size

        // Load first question
        setQuestions()

        // Set click listeners
        textOptionOne.setOnClickListener(this)
        textOptionTwo.setOnClickListener(this)
        textOptionThree.setOnClickListener(this)
        textOptionFour.setOnClickListener(this)
        buttonCheck.setOnClickListener(this)

        // Get username from intent
        if (intent.hasExtra(Constants.USER_NAME)) {
            name = intent.getStringExtra(Constants.USER_NAME)?:"Player"
        } else {
            name = "Player"
        }
    }

    private fun setQuestions() {
        if (currentPosition < questionsList.size) {
            buttonCheck.text = "CHECK"
            resetOptions()
            currentQuestion = questionsList[currentPosition - 1]

            // Set question data
            pokemonimage.setImageResource(currentQuestion.image)
            progressbar.progress = currentPosition
            textProgress.text = "$currentPosition/${progressbar.max}"
            textQuestion.text = currentQuestion.question
            textOptionOne.text = currentQuestion.optionOne
            textOptionTwo.text = currentQuestion.optionTwo
            textOptionThree.text = currentQuestion.optionThree
            textOptionFour.text = currentQuestion.optionFour

            // Reset states
            answered = false
            selectedAnswer = 0

        } else {
            buttonCheck.text = "FINISH"

            // Move to result screen
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra(Constants.USER_NAME, name)
            intent.putExtra(Constants.CORRECT_ANSWERS, score)
            intent.putExtra(Constants.TOTAL_QUESTIONS, questionsList.size)
            startActivity(intent)
            finish()
        }
    }

    private fun resetOptions() {
        val options = arrayListOf(textOptionOne, textOptionTwo, textOptionThree, textOptionFour)
        for (option in options) {
            option.setTextColor(Color.parseColor("#7A8889"))
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(this, R.drawable.option_bg)
        }
    }

    private fun selectedOption(textview: TextView, selectedOptionNum: Int) {
        resetOptions()
        selectedAnswer = selectedOptionNum
        textview.setTextColor(Color.parseColor("#363A43"))
        textview.setTypeface(textview.typeface, Typeface.BOLD)
        textview.background = ContextCompat.getDrawable(this, R.drawable.selected_option)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.text_view_option_one -> selectedOption(textOptionOne, 1)
            R.id.text_view_option_two -> selectedOption(textOptionTwo, 2)
            R.id.text_view_option_three -> selectedOption(textOptionThree, 3)
            R.id.text_view_option_four -> selectedOption(textOptionFour, 4)

            R.id.button_check -> {
                if (!answered) {
                    checkAnswer()
                } else {
                    currentPosition++
                    setQuestions()
                }
            }
        }
    }

    private fun checkAnswer() {
        answered = true

        if (selectedAnswer == currentQuestion.correctAnswer) {
            score++
            // Highlight correct answer
            when (selectedAnswer) {
                1 -> textOptionOne.background =
                    ContextCompat.getDrawable(this, R.drawable.correct_option)
                2 -> textOptionTwo.background =
                    ContextCompat.getDrawable(this, R.drawable.correct_option)
                3 -> textOptionThree.background =
                    ContextCompat.getDrawable(this, R.drawable.correct_option)
                4 -> textOptionFour.background =
                    ContextCompat.getDrawable(this, R.drawable.correct_option)
            }
        } else {
            // Highlight wrong selected answer
            when (selectedAnswer) {
                1 -> textOptionOne.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option)
                2 -> textOptionTwo.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option)
                3 -> textOptionThree.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option)
                4 -> textOptionFour.background =
                    ContextCompat.getDrawable(this, R.drawable.wrong_option)
            }
            // Show correct answer
            showSolution()
        }
        buttonCheck.text = "NEXT"
    }

    private fun showSolution() {
        when (currentQuestion.correctAnswer) {
            1 -> textOptionOne.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option)
            2 -> textOptionTwo.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option)
            3 -> textOptionThree.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option)
            4 -> textOptionFour.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option)
        }
    }
}



