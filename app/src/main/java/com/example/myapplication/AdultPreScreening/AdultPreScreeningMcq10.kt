package com.example.myapplication.AdultPreScreening

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.AdultsDiseases.AdultsDisease1Activity
import com.example.AdultsDiseases.AdultsDisease2Activity
import com.example.AdultsDiseases.AdultsDisease3Activity
import com.example.AdultsDiseases.AdultsDisease4Activity
import com.example.myapplication.DiseasesSelection.AdultsDiseasesSelectionActivity
import com.example.myapplication.R
import com.example.myapplication.ScreeningData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AdultPreScreeningMCQ10Activity : AppCompatActivity() {

    private var selectedScore: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adult_pre_screening_mcq10)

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
                // Save last answer
                ScreeningData.answers.add(selectedScore)

                val answers = ScreeningData.answers
                var suggestion = "None"

                if (answers.size == 10) {
                    val diseaseScores = mutableMapOf<String, Int>()

                    // GAD (Q1–Q4)
                    val gadScore = answers.subList(0, 4).sum()
                    diseaseScores["Generalized Anxiety Disorder (GAD)"] = gadScore

                    // Sleep-Wake Disorder (Q5–Q6)
                    val sleepScore = answers.subList(4, 6).sum()
                    diseaseScores["Sleep-Wake Disorder"] = sleepScore

                    // Illness Anxiety Disorder (Q7–Q8)
                    val illnessScore = answers.subList(6, 8).sum()
                    diseaseScores["Illness Anxiety Disorder"] = illnessScore

                    // PCBD (Q9–Q10)
                    val pcbdScore = answers.subList(8, 10).sum()
                    diseaseScores["Persistent Complex Bereavement Disorder (PCBD)"] = pcbdScore

                    // Find the disease with the highest score
                    val highestScoringDisease = diseaseScores.maxByOrNull { it.value }
                    if (highestScoringDisease != null) {
                        suggestion = highestScoringDisease.key
                    }
                }
                // --- End of Corrected Logic ---

                // Save result to Firestore
                val db = FirebaseFirestore.getInstance()
                val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"

                val result = hashMapOf(
                    "userId" to userId,
                    "ageGroup" to "Adults",
                    "answers" to answers,
                    "suggestion" to suggestion,
                    "timestamp" to System.currentTimeMillis()
                )

                db.collection("PreScreeningResults")
                    .add(result)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Result saved successfully!", Toast.LENGTH_SHORT).show()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "Error saving: ${e.message}", Toast.LENGTH_SHORT).show()
                    }

                // Show alert dialog
                val builder = AlertDialog.Builder(this)
                builder.setTitle("Suggested Questionnaire")
                builder.setMessage("Based on your answers, we suggest taking the \"$suggestion\" test.\n\nYou can continue or select manually.")

                builder.setPositiveButton("Continue") { _, _ ->
                    val targetActivity = when (suggestion) {
                        "Generalized Anxiety Disorder (GAD)" -> Intent(this, AdultsDisease1Activity::class.java)
                        "Sleep-Wake Disorder" -> Intent(this, AdultsDisease2Activity::class.java)
                        "Illness Anxiety Disorder" -> Intent(this, AdultsDisease3Activity::class.java)
                        "Persistent Complex Bereavement Disorder (PCBD)" -> Intent(this, AdultsDisease4Activity::class.java)
                        else -> null
                    }
                    targetActivity?.let { startActivity(it) }
                }

                builder.setNegativeButton("Select Manually") { _, _ ->
                    val intent = Intent(this, AdultsDiseasesSelectionActivity::class.java)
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