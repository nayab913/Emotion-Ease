package com.example.myapplication.ChildDiseaseDiagnosis

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import android.widget.Toast
import com.example.myapplication.BottomNavHelper
import com.example.myapplication.R

class ChildDisease1DiagnosisActivity : AppCompatActivity() {

    private lateinit var severityMeter: ProgressBar
    private lateinit var tvCurrentSeverity: TextView
    private lateinit var tvRecommendationsDisplay: TextView
    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child_disease1_diagnosis)

        initViews()
        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            finish() // back press
        }

        BottomNavHelper.setupIfPresent(this)

        // Retrieve the total score from the Intent
        val totalScore = intent.getIntExtra("TOTAL_SCORE", -1)

        if (totalScore != -1) {
            determineAndShowDiagnosis(totalScore)
        } else {
            // Handle case where no score was passed
            Toast.makeText(this, "No diagnosis data received.", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun initViews() {
        severityMeter = findViewById(R.id.severityMeter)
        tvCurrentSeverity = findViewById(R.id.tvCurrentSeverity)
        tvRecommendationsDisplay = findViewById(R.id.tvRecommendationsDisplay)
    }

    private fun determineAndShowDiagnosis(score: Int) {
        val severityLevel = when {
            score <= 10 -> SeverityLevel.LOW
            score in 11..20 -> SeverityLevel.MODERATE
            score > 20 -> SeverityLevel.HIGH
            else -> SeverityLevel.LOW // Default case
        }

        updateSeverityMeter(severityLevel)
        showRecommendations(severityLevel)
    }

    private fun updateSeverityMeter(level: SeverityLevel) {
        when (level) {
            SeverityLevel.LOW -> {
                severityMeter.progress = 33
                tvCurrentSeverity.text = "Current Level: Low"
                tvCurrentSeverity.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
            }
            SeverityLevel.MODERATE -> {
                severityMeter.progress = 66
                tvCurrentSeverity.text = "Current Level: Moderate"
                tvCurrentSeverity.setTextColor(ContextCompat.getColor(this, android.R.color.holo_orange_dark))
            }
            SeverityLevel.HIGH -> {
                severityMeter.progress = 100
                tvCurrentSeverity.text = "Current Level: High"
                tvCurrentSeverity.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
            }
        }
    }

    private fun saveDiagnosisToFirebase(level: SeverityLevel, recommendations: String) {
        val userId = auth.currentUser?.uid ?: "anonymous"

        val data = hashMapOf(
            "userId" to userId,
            "disease" to "Autism Spectrum Disorder",
            "severityLevel" to level.name,
            "recommendations" to recommendations,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("child_diagnosis")
            .add(data)
            .addOnSuccessListener {
                Toast.makeText(this, "Saved ✅", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error saving: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun showRecommendations(level: SeverityLevel) {
        val recommendations = when (level) {
            SeverityLevel.LOW -> {
                """
                Low Severity ASD Recommendations:

               🧩 Routine & Structure → Daily schedule, visual charts, simple rules
               👨‍👩‍👧 Parent Support → Positive reinforcement, play together, clear instructions
               🏫 School Help → Teacher awareness, buddy system, small adjustments
               🎨 Skills & Fun → Social play, drawing, music, sensory play
                """.trimIndent()
            }
            SeverityLevel.MODERATE -> {
                """
                Moderate Severity ASD Recommendations:

                👩‍⚕️ Therapy Sessions → Speech & language therapy, social skills groups
                🧠 Behavioral Therapy → ABA or CBT for behavior shaping
                🏫 School Plan → IEP/504 plan, special seating, learning aids
                👨‍👩‍👧 Family Training → Parent coaching, home practice
                """.trimIndent()
            }
            SeverityLevel.HIGH -> {
                """
                High Severity ASD Recommendations:

                👥 Treatment Team → Child psychologist, speech therapist, occupational therapist
                🏥 Intensive Program → Daily therapy, structured routine, crisis plan
                💊 Medication Check → Psychiatric evaluation if severe behaviors
                👨‍👩‍👧 Strong Family Support → Regular family therapy, system support
                """.trimIndent()
            }
        }

        tvRecommendationsDisplay.text = recommendations
        tvRecommendationsDisplay.setTextColor(ContextCompat.getColor(this, android.R.color.black))

        // Save to Firebase
        saveDiagnosisToFirebase(level, recommendations)
    }

    enum class SeverityLevel {
        LOW, MODERATE, HIGH
    }
}