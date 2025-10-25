package com.example.YoungAdultsDiseases

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.myapplication.YoungAdultsDiseaseDiagnosis.YoungAdultsDisease2DiagnosisActivity

class YoungAdultsDisease2Activity : AppCompatActivity() {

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
        setContentView(R.layout.activity_young_adults_disease2)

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
        val bottomNav: BottomNavigationView = findViewById(R.id.bottomNavigation)
        bottomNav.setOnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.profile -> {
                    Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.setting -> {
                    Toast.makeText(this, "Settings Clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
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
        val intent = Intent(this, YoungAdultsDisease2DiagnosisActivity::class.java).apply {
            // Put the score as an extra in the Intent
            putExtra("TOTAL_SCORE", totalScore)
        }
        startActivity(intent)
    }
}