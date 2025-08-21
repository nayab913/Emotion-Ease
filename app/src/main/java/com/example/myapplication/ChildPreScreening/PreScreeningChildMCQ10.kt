<<<<<<<< HEAD:app/src/main/java/com/example/myapplication/ChildPreScreening/PreScreeningChildMCQ10.kt
package com.example.myapplication.ChildPreScreening
========
package com.example.myapplication.ChlidPreScreening
>>>>>>>> 8d80fe3045207a69f7287152db898f0ce0d9e56d:app/src/main/java/com/example/myapplication/ChlidPreScreening/PreScreeningChildMCQ10.kt

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
<<<<<<<< HEAD:app/src/main/java/com/example/myapplication/ChildPreScreening/PreScreeningChildMCQ10.kt
import com.example.myapplication.BottomNavigationBar.HomeActivity
import com.example.myapplication.BottomNavigationBar.ProfileActivity
========
>>>>>>>> 8d80fe3045207a69f7287152db898f0ce0d9e56d:app/src/main/java/com/example/myapplication/ChlidPreScreening/PreScreeningChildMCQ10.kt
import com.example.myapplication.R
import com.example.myapplication.ScreeningData
import com.google.android.material.bottomnavigation.BottomNavigationView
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
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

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


        submitButton.setOnClickListener {
            if (selectedScore == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
            } else {
                ScreeningData.answers.add(selectedScore)
                val totalScore = ScreeningData.answers.sum()
                val suggestion = when {
                    totalScore in 0..10 -> "Anxiety"
                    totalScore in 11..20 -> "ADHD"
                    totalScore in 21..25 -> "Autism"
                    totalScore in 26..30 -> "Depression"
                    else -> "None"
                }

                // yha firebase mei result save kr rha hai
                val db = FirebaseFirestore.getInstance()
                val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"

                val result = hashMapOf(
                    "userId" to userId,
                    "ageGroup" to "Child",
                    "totalScore" to totalScore,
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


                val builder = AlertDialog.Builder(this)
                builder.setTitle("Suggested Questionnaire")
                builder.setMessage("Based on your answers, we suggest taking the \"$suggestion\" test.\n\nYou can continue or select manually.")


                builder.setPositiveButton("Continue") { dialog, _ ->
                    val targetActivity = when (suggestion) {
                        "Anxiety" -> Intent(this, AnxietyQuestionnaireActivity::class.java)
                        "ADHD" -> Intent(this, AdhdQuestionnaireActivity::class.java)
                        "Autism" -> Intent(this, AutismQuestionnaireActivity::class.java)
                        "Depression" -> Intent(this, DepressionQuestionnaireActivity::class.java)
                        else -> null
                    }
                    targetActivity?.let { startActivity(it) }
                }

                builder.setNegativeButton("Select Manually") { dialog, _ ->
                    startActivity(
                        Intent(
                            this,
                            SelectQuestionnaireActivity::class.java
                        )
                    ) // Create this screen with 4 manual options
                }

                builder.show()
            }
        }


        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                R.id.settings -> {
                    startActivity(Intent(this, SettingActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun highlightSelected(selected: Button, vararg others: Button) {
        selected.setBackgroundResource(R.drawable.tab_selected)
        others.forEach { it.setBackgroundResource(R.drawable.tab_bg) }
    }
}
