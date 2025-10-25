package com.example.myapplication.DiseasesSelection

import com.google.firebase.firestore.FirebaseFirestore
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.YoungAdultsDiseases.YoungAdultsDisease1Activity
import com.example.YoungAdultsDiseases.YoungAdultsDisease2Activity
import com.example.YoungAdultsDiseases.YoungAdultsDisease3Activity
import com.example.YoungAdultsDiseases.YoungAdultsDisease4Activity
import com.example.myapplication.BottomNavigationBar.HomeActivity
import com.example.myapplication.BottomNavigationBar.ProfileActivity
import com.example.myapplication.BottomNavigationBar.SettingActivity
import com.example.myapplication.R
import com.example.myapplication.ToolbarHelper
import com.example.myapplication.BottomNavHelper
import com.google.android.material.bottomnavigation.BottomNavigationView

class YoungAdultsDiseasesSelectionActivity : AppCompatActivity() {

    private lateinit var firstYoungAdultsDisease: LinearLayout
    private lateinit var secondYoungAdultsDisease: LinearLayout
    private lateinit var thirdYoungAdultsDisease: LinearLayout
    private lateinit var fourthYoungAdultsDisease: LinearLayout

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_young_adults_diseases_selection)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        ToolbarHelper().setupToolbar(this, toolbar)

        BottomNavHelper.setupIfPresent(this)

        // Init views
        firstYoungAdultsDisease = findViewById(R.id.firstyoungadultsdisease)
        secondYoungAdultsDisease = findViewById(R.id.secondyoungadultsdisease)
        thirdYoungAdultsDisease = findViewById(R.id.thirdyoungadultsdisease)
        fourthYoungAdultsDisease = findViewById(R.id.fourthyoungadultsdisease)

        // OnClicks
        firstYoungAdultsDisease.setOnClickListener {
            saveSelectionToFirestore("Panic Disorder")
            openQuestionnaire(YoungAdultsDisease1Activity::class.java)
        }

        secondYoungAdultsDisease.setOnClickListener {
            saveSelectionToFirestore("Obsessive Compulsive Disorder")
            openQuestionnaire(YoungAdultsDisease2Activity::class.java)
        }

        thirdYoungAdultsDisease.setOnClickListener {
            saveSelectionToFirestore("Substance Use Disorder")
            openQuestionnaire(YoungAdultsDisease3Activity::class.java)
        }

        fourthYoungAdultsDisease.setOnClickListener {
            saveSelectionToFirestore("Schizophrenia")
            openQuestionnaire(YoungAdultsDisease4Activity::class.java)
        }
    }

    private fun openQuestionnaire(activityClass: Class<*>) {
        val intent = Intent(this, activityClass)
        startActivity(intent)
    }

    private fun saveSelectionToFirestore(diseaseName: String) {
        val userId = "user_${System.currentTimeMillis()}"

        val data = hashMapOf(
            "userId" to userId,
            "disease" to diseaseName,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("UserSelections")
            .add(data)
            .addOnSuccessListener {
                Toast.makeText(this, "Saved: $diseaseName", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error saving selection", Toast.LENGTH_SHORT).show()
            }
    }
}
