package com.caress.triptravelapp.ui.trip

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.caress.triptravelapp.data.TripItem
import com.caress.triptravelapp.databinding.ActivityMyTripBinding

class MyTripActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyTripBinding
    private lateinit var adapter: TripAdapter
    private val tripList = mutableListOf<TripItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyTripBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TripAdapter(tripList)

        binding.rvTrip.layoutManager = LinearLayoutManager(this)
        binding.rvTrip.adapter = adapter

        // tombol tambah itinerary
        binding.btnAddTrip.setOnClickListener {
            tripList.add(
                TripItem(
                    title = "New Itinerary",
                    isDone = false
                )
            )
            adapter.notifyItemInserted(tripList.size - 1)
        }

        // tombol back
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}
