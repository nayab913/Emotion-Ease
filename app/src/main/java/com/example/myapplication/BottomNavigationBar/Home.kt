package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Sidha AgeGroupSelectionActivity open karo
        val intent = Intent(this, AgeGroupSelectionActivity::class.java)
        startActivity(intent)

        // HomeActivity ko close kar do taake back press se wapas na aaye
        finish()
    }
}