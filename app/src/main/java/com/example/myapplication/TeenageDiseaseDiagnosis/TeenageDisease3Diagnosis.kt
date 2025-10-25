package com.example.myapplication.TeenageDiseaseDiagnosis

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import android.widget.Toast
import com.example.myapplication.R
import com.example.myapplication.BottomNavHelper
import com.google.android.material.bottomnavigation.BottomNavigationView

class TeenageDisease3DiagnosisActivity : AppCompatActivity() {

    private lateinit var severityMeter: ProgressBar
    private lateinit var tvCurrentSeverity: TextView
    private lateinit var tvRecommendationsDisplay: TextView
    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teenage_disease3_diagnosis)

        initViews()
        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            finish() // back press
        }

        // Bottom Navigation
        BottomNavHelper.setupNavigationListener(this)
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
            "disease" to "Social Anxiety Disorder",
            "severityLevel" to level.name,
            "recommendations" to recommendations,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("teenage_diagnosis")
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
                Low Severity SAD Recommendations:

             🧘 Relaxation Skills → Breathing, meditation, and grounding before social situations.
             🎭 Gradual Exposure → Start with small safe groups, then build up to larger settings.
             🏫 School Awareness → Teachers provide encouragement and reduce public speaking pressure.
             👨‍👩‍👧 Parental Support → Family encourages small successes and avoids criticism.
                """.trimIndent()
            }
            SeverityLevel.MODERATE -> {
                """
                Moderate Severity SAD Recommendations:

             🧠 CBT Therapy → Structured sessions for confidence building and reducing avoidance.
             👥 Social Skills Training → Practice role-playing, eye contact, and conversation skills.
             💊 Medication Trial → Psychiatric consultation if symptoms cause strong school or social impairment.
             🏫 School Plan → Support from counselors, test accommodations, and buddy systems.
                """.trimIndent()
            }
            SeverityLevel.HIGH -> {
                """
                High Severity SAD Recommendations:

                👥 Treatment Team → Psychiatrist, therapist, and school psychologist provide integrated care.
                🏥 Intensive Program → Group therapy, daily exposure therapy, and crisis intervention.
                💊 Medication Support → SSRIs or other prescribed medications monitored by psychiatrist.
                📞 Crisis/Safety Plan → Hotline and immediate access to support in extreme cases.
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