package com.example.myapplication.AgedPreScreening

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.YoungAdultsDiseases.YoungAdultsDisease1Activity
import com.example.YoungAdultsDiseases.YoungAdultsDisease2Activity
import com.example.YoungAdultsDiseases.YoungAdultsDisease3Activity
import com.example.YoungAdultsDiseases.YoungAdultsDisease4Activity
import com.example.myapplication.DiseasesSelection.YoungAdultsDiseasesSelectionActivity
import com.example.myapplication.R
import com.example.myapplication.ScreeningData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AgedPreScreeningMcq10Activity : AppCompatActivity() {

    private var selectedScore: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aged_pre_screening_mcq10)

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
                

                Toast.makeText(this, "Answers count: ${answers.size}", Toast.LENGTH_SHORT).show()

                if (answers.size == 10) {
                    val diseaseScores = mutableMapOf<String, Int>()

                    // Panic Disorder (Q1–Q2)
                    val panicScore = answers.subList(0, 2).sum()
                    diseaseScores["Panic Disorder"] = panicScore

                    // Obsessive Compulsive Disorder (OCD) (Q3–Q5)
                    val ocdScore = answers.subList(2, 5).sum()
                    diseaseScores["Obsessive Compulsive Disorder (OCD)"] = ocdScore

                    // Substance Use Disorder (SUD) (Q6–Q8)
                    val sudScore = answers.subList(5, 8).sum()
                    diseaseScores["Substance Use Disorder (SUD)"] = sudScore

                    // Schizophrenia (Q9–Q10)
                    val schizoScore = answers.subList(8, 10).sum()
                    diseaseScores["Schizophrenia"] = schizoScore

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
                    "ageGroup" to "Aged",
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
                        "Panic Disorder" -> Intent(this, YoungAdultsDisease1Activity::class.java)
                        "Obsessive Compulsive Disorder (OCD)" -> Intent(this, YoungAdultsDisease2Activity::class.java)
                        "Substance Use Disorder (SUD)" -> Intent(this, YoungAdultsDisease3Activity::class.java)
                        "Schizophrenia" -> Intent(this, YoungAdultsDisease4Activity::class.java)
                        else -> null
                    }
                    targetActivity?.let { startActivity(it) }
                }

                builder.setNegativeButton("Select Manually") { _, _ ->
                    val intent = Intent(this, YoungAdultsDiseasesSelectionActivity::class.java)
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