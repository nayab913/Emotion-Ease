package com.example.myapplication.AdultsDiseaseDiagnosis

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

class AdultsDisease1DiagnosisActivity : AppCompatActivity() {

    private lateinit var severityMeter: ProgressBar
    private lateinit var tvCurrentSeverity: TextView
    private lateinit var tvRecommendationsDisplay: TextView
    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adults_disease1_diagnosis)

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
            "disease" to "Generalized Anxiety Disorder",
            "severityLevel" to level.name,
            "recommendations" to recommendations,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("adults_diagnosis")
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
                Low Severity GAD Recommendations:

            🧘 Relaxation Practices → Daily meditation, breathing, or yoga to reduce constant worry.
            📖 Thought Journaling → Write worries and replace with realistic thoughts.
            🏃 Healthy Lifestyle → Regular exercise, balanced diet, and consistent sleep schedule.
            👨‍👩‍👧 Family Understanding → Encourage open conversations without judgment.
                """.trimIndent()
            }
            SeverityLevel.MODERATE -> {
                """
                Moderate Severity GAD Recommendations:

               🧠 CBT Therapy → Identify and challenge chronic negative thoughts.
               💊 Medication Support → SSRIs/SNRIs if anxiety significantly affects functioning.
               🏢 Workplace Support → Stress management workshops, flexible deadlines.
               🤝 Support Groups → Meet others experiencing similar long-term worry.
                """.trimIndent()
            }
            SeverityLevel.HIGH -> {
                """
                High Severity GAD Recommendations:

              👥 Multidisciplinary Team → Psychiatrist + therapist for integrated treatment.
              🏥 Intensive Outpatient Program (IOP) → Structured therapy several times a week.
              💊 Medication Monitoring → Regular follow-up for effectiveness and side effects.
              📞 Crisis Safety Plan → Emergency contacts and coping strategies for severe anxiety attacks.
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