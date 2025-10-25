package com.example.myapplication.TeenagePreScreening

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.TeenageDiseases.TeenageDisease1Activity
import com.example.TeenageDiseases.TeenageDisease2Activity
import com.example.TeenageDiseases.TeenageDisease3Activity
import com.example.TeenageDiseases.TeenageDisease4Activity
import com.example.myapplication.DiseasesSelection.TeenageDiseasesSelectionActivity
import com.example.myapplication.R
import com.example.myapplication.ScreeningData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class TeenagePreScreeningMcq10Activity : AppCompatActivity() {

    private var selectedScore: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teenage_pre_screening_mcq10)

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

                    // Major Depressive Disorder (MDD): Q1-Q3
                    val mddScore = answers.subList(0, 3).sum()
                    diseaseScores["Major Depressive Disorder (MDD)"] = mddScore

                    // Generalized Anxiety Disorder (GAD): Q4-Q6
                    val gadScore = answers.subList(3, 6).sum()
                    diseaseScores["Generalized Anxiety Disorder (GAD)"] = gadScore

                    // Social Anxiety Disorder (SAD): Q7-Q8
                    val sadScore = answers.subList(6, 8).sum()
                    diseaseScores["Social Anxiety Disorder (SAD)"] = sadScore

                    // Post-Traumatic Stress Disorder (PTSD): Q9-Q10
                    val ptsdScore = answers.subList(8, 10).sum()
                    diseaseScores["Post-Traumatic Stress Disorder (PTSD)"] = ptsdScore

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
                    "ageGroup" to "Teenage",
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
                        "Major Depressive Disorder (MDD)" -> Intent(this, TeenageDisease1Activity::class.java)
                        "Generalized Anxiety Disorder (GAD)" -> Intent(this, TeenageDisease2Activity::class.java)
                        "Social Anxiety Disorder (SAD)" -> Intent(this, TeenageDisease3Activity::class.java)
                        "Post-Traumatic Stress Disorder (PTSD)" -> Intent(this, TeenageDisease4Activity::class.java)
                        else -> null
                    }
                    targetActivity?.let { startActivity(it) }
                }

                builder.setNegativeButton("Select Manually") { _, _ ->
                    val intent = Intent(this, TeenageDiseasesSelectionActivity::class.java)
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