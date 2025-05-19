package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuestionThreeActivity : AppCompatActivity() {

    private lateinit var questionText: TextView
    private lateinit var option1: Button
    private lateinit var option2: Button
    private lateinit var option3: Button
    private lateinit var option4: Button
    private lateinit var nextButton: Button

    private var selectedOption: Int = -1  // Use this to track which option user selected

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pre_screeening_child_mcq3)

        questionText = findViewById(R.id.questionText)
        option1 = findViewById(R.id.option1)
        option2 = findViewById(R.id.option2)
        option3 = findViewById(R.id.option3)
        option4 = findViewById(R.id.option4)
        nextButton = findViewById(R.id.nextButton)

        // Option click listeners
        val options = listOf(option1, option2, option3, option4)
        options.forEachIndexed { index, button ->
            button.setOnClickListener {
                selectedOption = index
                highlightSelectedOption(index, options)
            }
        }

        // Next button click
        nextButton.setOnClickListener {
            if (selectedOption != -1) {
                // Save answer logic if needed

                // Move to next question
                val intent = Intent(this, QuestionThreeActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                // Optional: Toast for no selection
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun highlightSelectedOption(selectedIndex: Int, options: List<Button>) {
        for (i in options.indices) {
            if (i == selectedIndex) {
                options[i].setBackgroundResource(R.drawable.rounded_option)
            } else {
                options[i].setBackgroundResource(R.drawable.rounded_option)
            }
        }
    }
}
