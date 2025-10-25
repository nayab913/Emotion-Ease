package com.example.myapplication.ChildPreScreening

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.ChildDiseases.ChildDisease1Activity
import com.example.ChildDiseases.ChildDisease2Activity
import com.example.ChildDiseases.ChildDisease3Activity
import com.example.ChildDiseases.ChildDisease4Activity
import com.example.myapplication.DiseasesSelection.ChildDiseasesSelectionActivity
import com.example.myapplication.R
import com.example.myapplication.ScreeningData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class PreScreeningChildMCQ10Activity : AppCompatActivity() {

    private var selectedScore: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pre_screening_child_mcq10)

        val btnNever = findViewById<Button>(R.id.option1)
        val btnSometimes = findViewById<Button>(R.id.option2)
        val btnOften = findViewById<Button>(R.id.option3)
        val btnAlways = findViewById<Button>(R.id.option4)
        val submitButton = findViewById<Button>(R.id.submitButton)

        // Options selection
        btnNever.setOnClickListener {
            selectedScore = 0
            highlightSelected(btnNever, btnSometimes, btnOften, btnAlways)
        }
        btnSometimes.setOnClickListener {
            selectedScore = 1
            highlightSelected(btnSometimes, btnNever, btnOften, btnAlways)
        }
        btnOften.setOnClickListener {
            selectedScore = 2
            highlightSelected(btnOften, btnNever, btnSometimes, btnAlways)
        }
        btnAlways.setOnClickListener {
            selectedScore = 3
            highlightSelected(btnAlways, btnNever, btnSometimes, btnOften)
        }

        // Submit button
        submitButton.setOnClickListener {
            if (selectedScore == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
            } else {
                // Save the last answer
                ScreeningData.answers.add(selectedScore)

                val answers = ScreeningData.answers
                var suggestion = "None"

                if (answers.size == 10) {
                    val diseaseScores = mutableMapOf<String, Int>()

                    // Autism (Q1-Q3)
                    val autismScore = answers.subList(0, 3).sum()
                    diseaseScores["Autism"] = autismScore

                    // ADHD (Q4-Q6)
                    val adhdScore = answers.subList(3, 6).sum()
                    diseaseScores["ADHD"] = adhdScore

                    // ODD (Q7-Q9)
                    val oddScore = answers.subList(6, 9).sum()
                    diseaseScores["ODD"] = oddScore

                    // Separation Anxiety (Q10)
                    val separationAnxietyScore = answers[9]
                    diseaseScores["Separation Anxiety"] = separationAnxietyScore

                    // Find the disease with the highest score
                    val highestScoringDisease = diseaseScores.maxByOrNull { it.value }
                    if (highestScoringDisease != null) {
                        suggestion = highestScoringDisease.key
                    }
                }


                // Save result to Firestore
                val db = FirebaseFirestore.getInstance()
                val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"

                val result = hashMapOf(
                    "userId" to userId,
                    "ageGroup" to "Child",
                    "answers" to answers,
                    "suggestion" to suggestion,
                    "timestamp" to System.currentTimeMillis()
                )

                db.collection("PreScreeningResults")
                    .add(result)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Result saved successfully!", Toast.LENGTH_SHORT)
                            .show()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "Error saving: ${e.message}", Toast.LENGTH_SHORT)
                            .show()
                    }

                // Show alert dialog
                val builder = AlertDialog.Builder(this)
                builder.setTitle("Suggested Questionnaire")
                builder.setMessage("Based on your answers, we suggest taking the \"$suggestion\" test.\n\nYou can continue or select manually.")

                builder.setPositiveButton("Continue") { _, _ ->
                    val targetActivity = when (suggestion) {
                        "Autism" -> Intent(this, ChildDisease1Activity::class.java)
                        "ADHD" -> Intent(this, ChildDisease2Activity::class.java)
                        "ODD" -> Intent(this, ChildDisease3Activity::class.java)
                        "Separation Anxiety" -> Intent(this, ChildDisease4Activity::class.java)
                        else -> null
                    }
                    targetActivity?.let { startActivity(it) }
                }

                builder.setNegativeButton("Select Manually") { _, _ ->
                    val intent = Intent(this, ChildDiseasesSelectionActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }

                builder.show()
            }
        }
    }

    private fun highlightSelected(selected: Button, vararg others: Button) {
        selected.setBackgroundResource(R.drawable.tab_selected)
        others.forEach { it.setBackgroundResource(R.drawable.tab_bg) }
    }
}