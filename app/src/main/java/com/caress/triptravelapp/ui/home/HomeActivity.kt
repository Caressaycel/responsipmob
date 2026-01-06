package com.caress.triptravelapp.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.databinding.ActivityHomeBinding
import com.caress.triptravelapp.ui.destination.DestinationActivity
import com.caress.triptravelapp.ui.trip.MyTripActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // tombol Start Journey → Destination
        binding.btnStartJourney.setOnClickListener {
            startActivity(
                Intent(this, DestinationActivity::class.java)
            )
        }

        // menu My Trips → Itinerary (To Do List)
        binding.menuMyTrip.setOnClickListener {
            startActivity(
                Intent(this, MyTripActivity::class.java)
            )
        }

        // menu Explore (sementara ke Destination juga)
        binding.menuExplore.setOnClickListener {
            startActivity(
                Intent(this, DestinationActivity::class.java)
            )
        }

        // menu Safety (dummy dulu)
        binding.menuSafety.setOnClickListener {
            // nanti bisa diisi
        }
    }
}
