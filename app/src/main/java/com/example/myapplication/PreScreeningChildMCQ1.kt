package com.example.myapplication

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class PreScreeningActivity : AppCompatActivity() {

    private lateinit var questionText: TextView
    private lateinit var progressLabel: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var nextButton: Button
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var options: List<Button>

    private val questions = listOf(
        "Do you often feel anxious or worried without a clear reason?",
        "Do you have trouble sleeping even when you're tired?",
        "Do you lose interest in activities you used to enjoy?",
        "Do you get easily irritated or angry?",
        "Do you often feel very sad or hopeless?"
    )

    private var currentQuestionIndex = 0
    private val totalQuestions = questions.size

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pre_screening_child_mcq1)

        // Views
        questionText = findViewById(R.id.questionText)
        progressLabel = findViewById(R.id.progressLabel)
        progressBar = findViewById(R.id.progressBar)
        nextButton = findViewById(R.id.nextButton)
        bottomNav = findViewById(R.id.bottomNavigation)

        options = listOf(
            findViewById(R.id.option1),
            findViewById(R.id.option2),
            findViewById(R.id.option3),
            findViewById(R.id.option4)
        )

        setQuestion()

        // Option click handling
        options.forEach { button ->
            button.setOnClickListener {
                Toast.makeText(this, "You selected: ${button.text}", Toast.LENGTH_SHORT).show()
            }
        }

        // Next button
        nextButton.setOnClickListener {
            if (currentQuestionIndex < totalQuestions - 1) {
                currentQuestionIndex++
                setQuestion()
            } else {
                Toast.makeText(this, "Test completed!", Toast.LENGTH_SHORT).show()
                // You can navigate to recommendation screen here
            }
        }

        // Bottom navigation
        bottomNav.setOnNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.home -> {
                    Toast.makeText(this, "Home clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.profile -> {
                    Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }

        // Back arrow
        val backArrow: ImageView = findViewById(R.id.backArrow)
        backArrow.setOnClickListener {
            finish()
        }
    }

    private fun setQuestion() {
        questionText.text = questions[currentQuestionIndex]
        progressLabel.text = "${currentQuestionIndex + 1}/$totalQuestions"
        progressBar.progress = ((currentQuestionIndex + 1).toFloat() / totalQuestions * 100).toInt()
    }
}
