package com.caress.triptravelapp.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.R
import com.caress.triptravelapp.databinding.ActivityHomeBinding
import com.caress.triptravelapp.ui.destination.DestinationActivity
import com.caress.triptravelapp.ui.trip.MyTripActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Start Journey
        binding.btnStartJourney.setOnClickListener {
            startActivity(Intent(this, DestinationActivity::class.java))
        }

        // Bottom Navigation
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true

                R.id.nav_explore -> {
                    startActivity(Intent(this, DestinationActivity::class.java))
                    true
                }

                R.id.nav_trip -> {
                    startActivity(Intent(this, MyTripActivity::class.java))
                    true
                }

                else -> false
            }
        }

        // Default active = Home
        binding.bottomNav.selectedItemId = R.id.nav_home
    }
}
