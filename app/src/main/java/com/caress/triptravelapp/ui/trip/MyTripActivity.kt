package com.caress.triptravelapp.ui.trip

import android.app.AlertDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.data.TripItem
import com.caress.triptravelapp.databinding.ActivityMyTripBinding
import com.caress.triptravelapp.databinding.DialogAddTripBinding
import com.caress.triptravelapp.utils.FirebaseTripManager

class MyTripActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyTripBinding
    private val tripList = mutableListOf<TripItem>()
    private lateinit var adapter: TripAdapter
    private var currentDay = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyTripBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TripAdapter(tripList)

        binding.rvTrip.layoutManager = LinearLayoutManager(this)
        binding.rvTrip.adapter = adapter

        setupSwipeToDelete()

        binding.btnDay1.setOnClickListener { switchDay(1) }
        binding.btnDay2.setOnClickListener { switchDay(2) }
        binding.btnDay3.setOnClickListener { switchDay(3) }
        binding.btnDay4.setOnClickListener { switchDay(4) }

        binding.btnAddTrip.setOnClickListener { showAddDialog() }
    }

    private fun switchDay(day: Int) {
        currentDay = day
        adapter.filterByDay(day)
    }

    private fun showAddDialog() {
        val dialog = DialogAddTripBinding.inflate(layoutInflater)

        AlertDialog.Builder(this)
            .setTitle("Add Plan")
            .setView(dialog.root)
            .setPositiveButton("Add") { _, _ ->
                val item = TripItem(
                    title = dialog.etTitle.text.toString(),
                    location = dialog.etLocation.text.toString(),
                    time = dialog.etTime.text.toString(),
                    note = dialog.etNote.text.toString(),
                    day = currentDay
                )
                tripList.add(item)
                adapter.filterByDay(currentDay)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupSwipeToDelete() {
        val swipeHandler = object :
            ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {

            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                adapter.removeAt(viewHolder.adapterPosition)
            }
        }
        ItemTouchHelper(swipeHandler).attachToRecyclerView(binding.rvTrip)
    }
}
