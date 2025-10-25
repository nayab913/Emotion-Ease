package com.example.AdultsDiseases

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import com.example.myapplication.BottomNavHelper
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.myapplication.AdultsDiseaseDiagnosis.AdultsDisease1DiagnosisActivity

class AdultsDisease1Activity : AppCompatActivity() {

    // List of RadioGroup IDs
    private val questionIds = listOf(
        R.id.q1_options,
        R.id.q2_options,
        R.id.q3_options,
        R.id.q4_options,
        R.id.q5_options,
        R.id.q6_options,
        R.id.q7_options,
        R.id.q8_options,
        R.id.q9_options,
        R.id.q10_options
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adults_disease1)

        // Toolbar back button
        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            finish() // back press
        }

        val scrollView = findViewById<ScrollView>(R.id.scrollView)
        scrollView.isScrollbarFadingEnabled = false
        scrollView.isSmoothScrollingEnabled = true

        // Submit button
        val submitBtn: Button = findViewById(R.id.submitBtn)
        submitBtn.setOnClickListener {
            calculateScoreAndNavigate()
        }

        // Bottom Navigation
        BottomNavHelper.setupNavigationListener(this)
    }

    private fun calculateScoreAndNavigate() {
        var totalScore = 0

        for (id in questionIds) {
            val radioGroup = findViewById<RadioGroup>(id)
            val selectedId = radioGroup.checkedRadioButtonId

            if (selectedId != -1) {
                val selectedRadio = findViewById<RadioButton>(selectedId)
                val answer = selectedRadio.text.toString()

                // Score mapping
                totalScore += when (answer) {
                    "Never" -> 0
                    "Sometimes" -> 1
                    "Often" -> 2
                    "Always" -> 3
                    else -> 0
                }
            } else {
                Toast.makeText(this, "Please answer all questions.", Toast.LENGTH_SHORT).show()
                return // Exit the function if any question is unanswered
            }
        }

        // Create an Intent to start the diagnosis activity
        val intent = Intent(this, AdultsDisease1DiagnosisActivity::class.java).apply {
            // Put the score as an extra in the Intent
            putExtra("TOTAL_SCORE", totalScore)
        }
        startActivity(intent)
    }
}