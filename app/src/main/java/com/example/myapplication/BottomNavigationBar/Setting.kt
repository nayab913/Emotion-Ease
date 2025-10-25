package com.example.myapplication.BottomNavigationBar

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.Toolbar
import com.example.myapplication.R

class SettingActivity : AppCompatActivity() {

    private lateinit var toolbar: Toolbar
    private lateinit var switchTheme: Switch
    private lateinit var tvCurrentTheme: TextView
    private lateinit var layoutTheme: LinearLayout
    private lateinit var layoutLogout: LinearLayout
    private lateinit var layoutDeleteAccount: LinearLayout
    private lateinit var layoutAbout: LinearLayout
    private lateinit var layoutHelpSupport: LinearLayout

    private lateinit var sharedPreferences: SharedPreferences
    private val PREFS_NAME = "app_preferences"
    private val THEME_KEY = "theme_mode"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setting)

        initViews()
        setupSharedPreferences()
        setupTheme()
        setupClickListeners()
    }

    private fun setupToolbar() {
        toolbar.apply {
            setTitleTextColor(resources.getColor(android.R.color.white))
            elevation = 8f
            setNavigationOnClickListener {
                finish() // back button close activity
            }
        }
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun initViews() {
        toolbar = findViewById(R.id.toolbar)
        switchTheme = findViewById(R.id.switchTheme)
        tvCurrentTheme = findViewById(R.id.tvCurrentTheme)
        layoutTheme = findViewById(R.id.layoutTheme)
        layoutLogout = findViewById(R.id.layoutLogout)
        layoutDeleteAccount = findViewById(R.id.layoutDeleteAccount)
        layoutAbout = findViewById(R.id.layoutAbout)
        layoutHelpSupport = findViewById(R.id.layoutHelpSupport)

        setupToolbar()
    }

    private fun setupSharedPreferences() {
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    private fun setupTheme() {
        val currentNightMode = AppCompatDelegate.getDefaultNightMode()
        val isDarkMode = currentNightMode == AppCompatDelegate.MODE_NIGHT_YES

        switchTheme.isChecked = isDarkMode
        updateThemeText(isDarkMode)
    }

    private fun updateThemeText(isDarkMode: Boolean) {
        tvCurrentTheme.text = if (isDarkMode) "Dark" else "Light"
    }

    private fun setupClickListeners() {
        switchTheme.setOnCheckedChangeListener { _, isChecked ->
            val nightMode = if (isChecked) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            sharedPreferences.edit().putInt(THEME_KEY, nightMode).apply()
            AppCompatDelegate.setDefaultNightMode(nightMode)
            updateThemeText(isChecked)
        }

        layoutTheme.setOnClickListener {
            switchTheme.isChecked = !switchTheme.isChecked
        }

        layoutLogout.setOnClickListener { showLogoutDialog() }
        layoutDeleteAccount.setOnClickListener { showDeleteAccountDialog() }
        layoutAbout.setOnClickListener { showAboutDialog() }
        layoutHelpSupport.setOnClickListener { showHelpSupportDialog() }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Yes") { _, _ -> performLogout() }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteAccountDialog() {
        AlertDialog.Builder(this)
            .setTitle("Delete Account")
            .setMessage("Are you sure you want to delete your account?")
            .setPositiveButton("Delete") { _, _ -> performDeleteAccount() }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showAboutDialog() {
        val aboutMessage = """
            App Name: Emotion Ease
            Version: 1.0.0

            Welcome to Emotion Ease! 
            We’re here to listen, support, and guide you whenever you need help using the app or have questions about your emotional well-being journey.
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("About")
            .setMessage(aboutMessage)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun showHelpSupportDialog() {
        val helpMessage = """
            Need help? Contact us:
            
            📞 Phone: +92-310-3076764
            📧 Email: emotion.ease.care@gmail.com
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Help & Support")
            .setMessage(helpMessage)
            .setPositiveButton("Call") { _, _ -> makePhoneCall("+923103076764") }
            .setNegativeButton("Email") { _, _ -> sendEmail("emotion.ease.care@gmail.com") }
            .setNeutralButton("Close", null)
            .show()
    }

    private fun performLogout() {
        sharedPreferences.edit().clear().apply()
        AlertDialog.Builder(this)
            .setTitle("Logged Out")
            .setMessage("You have been successfully logged out.")
            .setPositiveButton("OK", null)
            .show()
    }

    private fun performDeleteAccount() {
        AlertDialog.Builder(this)
            .setTitle("Account Deleted")
            .setMessage("Your account has been successfully deleted.")
            .setPositiveButton("OK", null)
            .show()
    }

    private fun makePhoneCall(phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
        startActivity(intent)
    }

    private fun sendEmail(emailAddress: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$emailAddress")
        }
        startActivity(intent)
    }
}
