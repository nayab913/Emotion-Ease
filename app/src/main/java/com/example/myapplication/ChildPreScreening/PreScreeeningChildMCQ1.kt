package com.example.myapplication.ChildPreScreening

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.ChildPreScreening.PreScreeningChildMCQ2Activity
import com.example.myapplication.R
import com.example.myapplication.ScreeningData
import com.google.android.material.bottomnavigation.BottomNavigationView

class PreScreeeningChildMCQ1Activity : AppCompatActivity() {

    private var selectedScore: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pre_screeening_child_mcq1)

        // Start of flow: reset any previous answers
        ScreeningData.answers.clear()

        val btnNever = findViewById<Button>(R.id.option1)
        val btnSometimes = findViewById<Button>(R.id.option2)
        val btnOften = findViewById<Button>(R.id.option3)
        val btnAlways = findViewById<Button>(R.id.option4)
        val nextButton = findViewById<Button>(R.id.nextButton)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Option buttons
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
                ScreeningData.answers.add(selectedScore)  // Save this answer
                val intent = Intent(this, PreScreeningChildMCQ2Activity::class.java)
                startActivity(intent)
            }
        }

    }

    private fun highlightSelected(selected: Button, vararg others: Button) {
        selected.setBackgroundResource(R.drawable.tab_selected)
        others.forEach { it.setBackgroundResource(R.drawable.tab_bg) }
    }
}
