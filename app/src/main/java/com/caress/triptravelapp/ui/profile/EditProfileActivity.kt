package com.caress.triptravelapp.ui.profile

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.databinding.ActivityEditProfileBinding

class EditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 WAJIB
        binding = ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ================= BACK BUTTON =================
        binding.btnBack.setOnClickListener {
            finish()
        }

        // ================= SAVE CHANGES =================
        binding.btnSave.setOnClickListener {

            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()

            // VALIDASI
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                Toast.makeText(
                    this,
                    "Semua field wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // 🔥 SIMPAN (sementara pakai SharedPreferences)
            val prefs = getSharedPreferences("USER_PREF", MODE_PRIVATE)
            prefs.edit()
                .putString("name", name)
                .putString("email", email)
                .putString("phone", phone)
                .apply()

            Toast.makeText(
                this,
                "Profile berhasil diperbarui",
                Toast.LENGTH_SHORT
            ).show()

            // KEMBALI KE PROFILE
            finish()
        }
    }
}
