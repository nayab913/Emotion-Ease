package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import androidx.appcompat.app.AppCompatActivity

class DisclaimerActivity : AppCompatActivity() {

    private lateinit var cbAgree: CheckBox
    private lateinit var btnContinue: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_disclaimer)

        // Views ko findViewById se initialize karna
        cbAgree = findViewById(R.id.cbAgree)
        btnContinue = findViewById(R.id.btnContinue)

        // Checkbox change listener
        cbAgree.setOnCheckedChangeListener { _, checked ->
            btnContinue.isEnabled = checked
            btnContinue.alpha = if (checked) 1f else 0.5f
        }

        // Initial state set karna
        btnContinue.isEnabled = cbAgree.isChecked
        btnContinue.alpha = if (cbAgree.isChecked) 1f else 0.5f

        // Button click action
        btnContinue.setOnClickListener {
            startActivity(Intent(this, AgeGroupSelectionActivity::class.java))
            finish()
        }
    }
}
