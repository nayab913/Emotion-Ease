package com.example.myapplication.BottomNavigationBar
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import com.example.myapplication.LoginActivity
import com.example.myapplication.R
import com.example.myapplication.ToolbarHelper
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import de.hdodenhof.circleimageview.CircleImageView

class ProfileActivity : AppCompatActivity() {


    private lateinit var Nickname: TextView
    private lateinit var last_active: TextView
    private lateinit var total_sessions: TextView
    private lateinit var tvprogress: TextView
    private lateinit var imgAvatar: CircleImageView
    private lateinit var btnEditNickname: Button

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        ToolbarHelper().setupToolbar(this, toolbar)


        Nickname = findViewById(R.id.Nickname)
        last_active = findViewById(R.id.last_active)
        total_sessions = findViewById(R.id.total_sessions)
        tvprogress = findViewById(R.id.tvprogress)
        imgAvatar = findViewById(R.id.imgAvatar)
        btnEditNickname = findViewById(R.id.btnEditNickname)

        btnEditNickname.setOnClickListener {
            val editText = android.widget.EditText(this)
            editText.hint = "Enter new nickname"

            val builder = AlertDialog.Builder(this)
            builder.setTitle("Edit Nickname")
            builder.setView(editText) // 👈 this adds the input box
            builder.setPositiveButton("Save") { _, _ ->
                val newName = editText.text.toString().trim()
                if (newName.isNotEmpty()) {
                    Nickname.text = "Nickname: $newName"

                    val userId = auth.currentUser?.uid
                    if (userId != null) {
                        db.collection("users").document(userId)
                            .update("nickname", newName)
                            .addOnSuccessListener {
                                Toast.makeText(this, "Nickname updated!", Toast.LENGTH_SHORT).show()
                            }
                            .addOnFailureListener {
                                Toast.makeText(this, "Failed to update nickname", Toast.LENGTH_SHORT).show()
                            }
                    }
                } else {
                    Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show()
                }
            }
            builder.setNegativeButton("Cancel", null)
            builder.show()
        }
        loadUserProfile()
    }

    private fun loadUserProfile() {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show()
            return
        }

        db.collection("users").document(userId)
            .get()
            .addOnSuccessListener { document ->
                if (document != null && document.exists()) {
                    val nickname = document.getString("nickname") ?: "Unknown"
                    val lastActive = document.getString("lastActive") ?: "N/A"
                    val totalSessions = document.getLong("totalSessions") ?: 0
                    val completedLessons = document.getLong("completedLessons") ?: 0
                    val totalLessons = document.getLong("totalLessons") ?: 1
                    val avatar = document.getString("avatar") ?: "male"

                    val progress = (completedLessons * 100 / totalLessons).toInt()

                    // Set values in UI
                    Nickname.text = "Nickname: $nickname"
                    last_active.text = "Last Active: $lastActive"
                    total_sessions.text = "Total Sessions: $totalSessions"
                    tvprogress.text = "Progress: $progress%"

                    // Avatar set (male/female)
                    if (avatar == "male") {
                        imgAvatar.setImageResource(R.drawable.male_avatar)
                    } else {
                        imgAvatar.setImageResource(R.drawable.female_avatar)
                    }
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load profile", Toast.LENGTH_SHORT).show()
            }
    }
}
