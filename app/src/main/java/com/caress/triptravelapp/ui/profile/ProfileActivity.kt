package com.caress.triptravelapp.ui.profile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.databinding.ActivityProfileBinding
import com.caress.triptravelapp.ui.onboarding.OnboardingActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ================= BACK BUTTON =================
        binding.btnBack.setOnClickListener {
            // balik ke activity sebelumnya (Home / Destination)
            onBackPressedDispatcher.onBackPressed()
        }

        // ================= EDIT PROFILE =================
        binding.btnEditProfile.setOnClickListener {
            startActivity(
                Intent(this, EditProfileActivity::class.java)
            )
        }

        // ================= LOGOUT (FIX FINAL) =================
        binding.btnLogout.setOnClickListener {

            // 🔥 JIKA PAKAI FIREBASE, AKTIFKAN INI
            // FirebaseAuth.getInstance().signOut()

            // 🔥 HAPUS SESSION (OPSIONAL TAPI DISARANKAN)
            val prefs = getSharedPreferences("USER_PREF", MODE_PRIVATE)
            prefs.edit().clear().apply()

            // 🔥 PINDAH KE ONBOARDING + CLEAR STACK
            val intent = Intent(this, OnboardingActivity::class.java)
            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()

        val prefs = getSharedPreferences("USER_PREF", MODE_PRIVATE)

        binding.tvName.text = prefs.getString("name", "User")
        binding.tvEmail.text = prefs.getString("email", "email@mail.com")
        binding.tvPhone.text = prefs.getString("phone", "-")
    }
}
