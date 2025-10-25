package com.example.myapplication.DiseasesSelection

import com.google.firebase.firestore.FirebaseFirestore
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.TeenageDiseases.TeenageDisease1Activity
import com.example.TeenageDiseases.TeenageDisease2Activity
import com.example.TeenageDiseases.TeenageDisease3Activity
import com.example.TeenageDiseases.TeenageDisease4Activity
import com.example.myapplication.BottomNavigationBar.HomeActivity
import com.example.myapplication.BottomNavigationBar.ProfileActivity
import com.example.myapplication.BottomNavigationBar.SettingActivity
import com.example.myapplication.R
import com.example.myapplication.ToolbarHelper
import com.google.android.material.bottomnavigation.BottomNavigationView

class TeenageDiseasesSelectionActivity : AppCompatActivity() {

    private lateinit var firstTeenageDisease: LinearLayout
    private lateinit var secondTeenageDisease: LinearLayout
    private lateinit var thirdTeenageDisease: LinearLayout
    private lateinit var fourthTeenageDisease: LinearLayout

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teenage_diseases_selection)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        ToolbarHelper().setupToolbar(this, toolbar)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                R.id.setting -> {
                    startActivity(Intent(this, SettingActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // Init views
        firstTeenageDisease = findViewById(R.id.firstteenagedisease)
        secondTeenageDisease = findViewById(R.id.secondteenagedisease)
        thirdTeenageDisease = findViewById(R.id.thirdteenagedisease)
        fourthTeenageDisease = findViewById(R.id.fourthteenagedisease)

        // OnClicks
        firstTeenageDisease.setOnClickListener {
            saveSelectionToFirestore("Major Depressive Disorder")
            openQuestionnaire(TeenageDisease1Activity::class.java)
        }

        secondTeenageDisease.setOnClickListener {
            saveSelectionToFirestore("Generalized Anxiety Disorder")
            openQuestionnaire(TeenageDisease2Activity::class.java)
        }

        thirdTeenageDisease.setOnClickListener {
            saveSelectionToFirestore("Social Anxiety Disorder")
            openQuestionnaire(TeenageDisease3Activity::class.java)
        }

        fourthTeenageDisease.setOnClickListener {
            saveSelectionToFirestore("Post-Traumatic Stress Disorder")
            openQuestionnaire(TeenageDisease4Activity::class.java)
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
