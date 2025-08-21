package com.example.myapplication.BottomNavigationBar

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.AgeGroupSelectionActivity
import com.example.myapplication.R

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