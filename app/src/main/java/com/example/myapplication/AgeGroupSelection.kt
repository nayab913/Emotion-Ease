package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.TeenagePreScreening.TeenagePreScreeningMcq1Activity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.widget.Toolbar
import com.example.myapplication.AdultPreScreening.AdultPreScreeningMcq1Activity
import com.example.myapplication.AgedPreScreening.AgedPreScreeningMcq1Activity
import com.example.myapplication.BottomNavigationBar.HomeActivity
import com.example.myapplication.BottomNavigationBar.ProfileActivity
import com.example.myapplication.BottomNavigationBar.SettingActivity
import com.example.myapplication.ChildPreScreening.PreScreeeningChildMCQ1Activity

class AgeGroupSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_age_group_selection)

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

        // Age Group Clicks
        val kidsGroup = findViewById<LinearLayout>(R.id.firstagegroup) // 2–12
        val teenGroup = findViewById<LinearLayout>(R.id.secondagegroup) // 13–19
        val adultGroup = findViewById<LinearLayout>(R.id.thirdagegroup) // 20–40
        val agedGroup = findViewById<LinearLayout>(R.id.fourthagegroup) // 41–50

        kidsGroup.setOnClickListener {
            val intent = Intent(this, PreScreeeningChildMCQ1Activity::class.java)
            startActivity(intent)
        }

        teenGroup.setOnClickListener {
            val intent = Intent(this, TeenagePreScreeningMcq1Activity::class.java)
            startActivity(intent)
        }

        adultGroup.setOnClickListener {
            val intent = Intent(this, AdultPreScreeningMcq1Activity::class.java)
            startActivity(intent)
        }

        agedGroup.setOnClickListener {
            val intent = Intent(this, AgedPreScreeningMcq1Activity::class.java)
            startActivity(intent)
        }
    }
}
