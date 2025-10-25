package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.BottomNavigationBar.HomeActivity
import com.example.myapplication.BottomNavigationBar.ProfileActivity
import com.example.myapplication.BottomNavigationBar.SettingActivity
import com.example.myapplication.R
import com.google.android.material.bottomnavigation.BottomNavigationView

object BottomNavHelper {
    fun setupIfPresent(activity: AppCompatActivity) {
        val bottomNav: BottomNavigationView? = activity.findViewById(R.id.bottomNavigation)
        bottomNav?.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    activity.startActivity(Intent(activity, HomeActivity::class.java))
                    true
                }
                R.id.profile -> {
                    activity.startActivity(Intent(activity, ProfileActivity::class.java))
                    true
                }
                R.id.setting -> {
                    activity.startActivity(Intent(activity, SettingActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    // Alternative method using setOnNavigationItemSelectedListener for compatibility
    fun setupNavigationListener(activity: AppCompatActivity) {
        val bottomNav: BottomNavigationView? = activity.findViewById(R.id.bottomNavigation)
        bottomNav?.setOnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    activity.startActivity(Intent(activity, HomeActivity::class.java))
                    true
                }
                R.id.profile -> {
                    activity.startActivity(Intent(activity, ProfileActivity::class.java))
                    true
                }
                R.id.setting -> {
                    activity.startActivity(Intent(activity, SettingActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}




