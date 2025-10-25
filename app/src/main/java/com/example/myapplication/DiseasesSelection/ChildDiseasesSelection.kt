package com.example.myapplication.DiseasesSelection

import com.google.firebase.firestore.FirebaseFirestore
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.ChildDiseases.ChildDisease1Activity
import com.example.ChildDiseases.ChildDisease2Activity
import com.example.ChildDiseases.ChildDisease3Activity
import com.example.ChildDiseases.ChildDisease4Activity
import com.example.myapplication.BottomNavigationBar.HomeActivity
import com.example.myapplication.BottomNavigationBar.ProfileActivity
import com.example.myapplication.BottomNavigationBar.SettingActivity
import com.example.myapplication.R
import com.example.myapplication.ToolbarHelper
import com.google.android.material.bottomnavigation.BottomNavigationView

class ChildDiseasesSelectionActivity : AppCompatActivity() {

    private lateinit var firstChildDisease: LinearLayout
    private lateinit var secondChildDisease: LinearLayout
    private lateinit var thirdChildDisease: LinearLayout
    private lateinit var fourthChildDisease: LinearLayout

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child_diseases_selection)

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
        firstChildDisease = findViewById(R.id.firstchilddisease)
        secondChildDisease = findViewById(R.id.secondchilddisease)
        thirdChildDisease = findViewById(R.id.thirdchilddisease)
        fourthChildDisease = findViewById(R.id.fourthchilddisease)

        // OnClicks
        firstChildDisease.setOnClickListener {
            saveSelectionToFirestore("Autism Spectrum Disorder")
            openQuestionnaire(ChildDisease1Activity::class.java)
        }

        secondChildDisease.setOnClickListener {
            saveSelectionToFirestore("Separation Anxiety Disorder")
            openQuestionnaire(ChildDisease2Activity::class.java)
        }

        thirdChildDisease.setOnClickListener {
            saveSelectionToFirestore("Oppositional Defiant Disorder")
            openQuestionnaire(ChildDisease3Activity::class.java)
        }

        fourthChildDisease.setOnClickListener {
            saveSelectionToFirestore("Attention Deficit Hyperactivity Disorder")
            openQuestionnaire(ChildDisease4Activity::class.java)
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