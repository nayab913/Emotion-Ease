package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class AgeGroupSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_age_group_selection)

        // Bottom Navigation (Optional: your existing code)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    // startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.profile -> {
                    // startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                R.id.settings -> {
                    // startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // Age Group Clicks
        val kidsGroup = findViewById<LinearLayout>(R.id.firstagegroup) // 2–12
        val teenGroup = findViewById<LinearLayout>(R.id.secondagegroup) // 13–19
        val adultGroup = findViewById<LinearLayout>(R.id.thirdagegroup) // 20–40
        val agedGroup = findViewById<LinearLayout>(R.id.fourthagegroup) // 41–50

        kidsGroup.setOnClickListener {
            val intent = Intent(this, PreScreeeningChildMCQ1::class.java)
            startActivity(intent)
        }

        teenGroup.setOnClickListener {
            val intent = Intent(this, TeenMcq1Activity::class.java)
            startActivity(intent)
        }

        adultGroup.setOnClickListener {
            val intent = Intent(this, AdultMcq1Activity::class.java)
            startActivity(intent)
        }

        agedGroup.setOnClickListener {
            val intent = Intent(this, AgedMcq1Activity::class.java)
            startActivity(intent)
        }
    }
}
