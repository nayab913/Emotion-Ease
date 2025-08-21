<<<<<<<< HEAD:app/src/main/java/com/example/myapplication/ChildPreScreening/PreScreeeningChildMCQ1.kt
package com.example.myapplication.ChildPreScreening
========
package com.example.myapplication.ChlidPreScreening
>>>>>>>> 8d80fe3045207a69f7287152db898f0ce0d9e56d:app/src/main/java/com/example/myapplication/ChlidPreScreening/PreScreeeningChildMCQ1.kt

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
<<<<<<<< HEAD:app/src/main/java/com/example/myapplication/ChildPreScreening/PreScreeeningChildMCQ1.kt
import androidx.appcompat.widget.Toolbar
import com.example.myapplication.BottomNavigationBar.HomeActivity
import com.example.myapplication.BottomNavigationBar.ProfileActivity
========
>>>>>>>> 8d80fe3045207a69f7287152db898f0ce0d9e56d:app/src/main/java/com/example/myapplication/ChlidPreScreening/PreScreeeningChildMCQ1.kt
import com.example.myapplication.R
import com.example.myapplication.ScreeningData
import com.example.myapplication.ToolbarHelper
import com.google.android.material.bottomnavigation.BottomNavigationView

class PreScreeeningChildMCQ1Activity : AppCompatActivity() {

    private var selectedScore: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pre_screeening_child_mcq1)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        ToolbarHelper().setupToolbar(this, toolbar)

        val btnNever = findViewById<Button>(R.id.option1)
        val btnSometimes = findViewById<Button>(R.id.option2)
        val btnOften = findViewById<Button>(R.id.option3)
        val btnAlways = findViewById<Button>(R.id.option4)
        val nextButton = findViewById<Button>(R.id.nextButton)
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


        nextButton.setOnClickListener {
            if (selectedScore == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
            } else {
                ScreeningData.answers.add(selectedScore)
                val intent = Intent(this, PreScreeningChildMCQ2Activity::class.java)
                startActivity(intent)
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
                    startActivity(Intent(this, SettingsActivity::class.java))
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
