import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import de.hdodenhof.circleimageview.CircleImageView

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvNickname: TextView
    private lateinit var tvLastActive: TextView
    private lateinit var tvSessions: TextView
    private lateinit var tvProgress: TextView
    private lateinit var imgAvatar: CircleImageView
    private lateinit var btnEditNickname: Button

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvNickname = findViewById(R.id.tvNickname)
        tvLastActive = findViewById(R.id.tvAnonymous)  // ya jo id tumne "Last Active" k liye rakhi hai
        tvSessions = findViewById(R.id.tvSessions)
        tvProgress = findViewById(R.id.tvProgress)
        imgAvatar = findViewById(R.id.imgAvatar)
        btnEditNickname = findViewById(R.id.btnEditNickname)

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
                    tvNickname.text = "Nickname: $nickname"
                    tvLastActive.text = "Last Active: $lastActive"
                    tvSessions.text = "Total Sessions: $totalSessions"
                    tvProgress.text = "Progress: $progress%"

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
