package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityPreScreeeningChildMcq3Binding

class PreScreeningQuestionTwoActivity : AppCompatActivity() {

    private lateinit var backArrow: ImageView
    private lateinit var questionText: TextView
    private lateinit var option1: Button
    private lateinit var option2: Button
    private lateinit var option3: Button
    private lateinit var option4: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var progressLabel: TextView
    private lateinit var nextButton: Button

    private var selectedAnswer: String? = null // Store selected answer if needed for scoring

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pre_screening_child_mcq2) // Make sure XML file name matches

        // Initialize Views
        backArrow = findViewById(R.id.backArrow)
        questionText = findViewById(R.id.questionText)
        option1 = findViewById(R.id.option1)
        option2 = findViewById(R.id.option2)
        option3 = findViewById(R.id.option3)
        option4 = findViewById(R.id.option4)
        progressBar = findViewById(R.id.progressBar)
        progressLabel = findViewById(R.id.progressLabel)
        nextButton = findViewById(R.id.nextButton)

        // Set question and options if needed dynamically
        questionText.text = getString(R.string.childpsmcqnotwo)
        option1.text = getString(R.string.optionone)
        option2.text = getString(R.string.optiontwo)
        option3.text = getString(R.string.optionthree)
        option4.text = getString(R.string.optionfour)

        // Set progress
        progressLabel.text = "2/10"
        progressBar.progress = 14

        // Back arrow action
        backArrow.setOnClickListener {
            finish() // Go back to previous question
        }

        // Option click listeners
        val optionButtons = listOf(option1, option2, option3, option4)
        for (button in optionButtons) {
            button.setOnClickListener {
                selectedAnswer = button.text.toString()
                highlightSelectedOption(button, optionButtons)
            }
        }

        // Next button click
        nextButton.setOnClickListener {
            if (selectedAnswer == null) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
            } else {
                // Save answer if needed in a shared ViewModel or global object
                val intent = Intent(this, QuestionThreeActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun highlightSelectedOption(selected: Button, allButtons: List<Button>) {
        for (btn in allButtons) {
            btn.setBackgroundResource(R.drawable.rounded_option) // Reset all
        }
        selected.setBackgroundResource(R.drawable.rounded_option) // Apply selected style
    }
}
