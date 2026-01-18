package com.caress.triptravelapp.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.databinding.ActivityHomeBinding
import com.caress.triptravelapp.ui.memories.MemoriesActivity
import com.caress.triptravelapp.ui.profile.ProfileActivity
import com.caress.triptravelapp.ui.trip.MyTripActivity
import com.caress.triptravelapp.R
import com.caress.triptravelapp.ui.destination.DestinationActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ================= PROFILE =================
        binding.imgProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // ================= MY TRIP CARD =================
        binding.cardMyTrip.setOnClickListener {
            startActivity(Intent(this, MyTripActivity::class.java))
        }

        // ================= BOTTOM NAV =================
        binding.bottomNav.selectedItemId = R.id.nav_home

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> true

                R.id.nav_destination -> {
                    startActivity(Intent(this, DestinationActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_mytrip -> {
                    startActivity(Intent(this, MyTripActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_memories -> {
                    startActivity(Intent(this, MemoriesActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }

        // ================= EXPLORE =================
        binding.cardExplore.setOnClickListener {
            startActivity(
                Intent(this, DestinationActivity::class.java)
            )
        }

    }

}
