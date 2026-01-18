package com.caress.triptravelapp.ui.trip

import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.data.TripItem
import com.caress.triptravelapp.databinding.ActivityMyTripBinding
import com.caress.triptravelapp.databinding.DialogAddTripBinding
import com.caress.triptravelapp.ui.destination.DetailDestinationActivity
import com.caress.triptravelapp.ui.home.HomeActivity
import com.caress.triptravelapp.utils.TripManager

class MyTripActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyTripBinding
    private lateinit var adapter: TripAdapter
    private var currentDay = 1

    // 🔥 ASAL HALAMAN
    private var fromPage: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyTripBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ================= TERIMA ASAL =================
        fromPage = intent.getStringExtra("from")

        // ================= BACK (FINAL & AMAN) =================
        binding.btnBack.setOnClickListener {
            when (fromPage) {

                // 🔙 DARI DETAIL DESTINASI
                "detail" -> {
                    finish() // balik ke DetailDestinationActivity
                }

                // 🔙 DARI HOME / DEFAULT
                else -> {
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.flags =
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    startActivity(intent)
                    finish()
                }
            }
        }

        // ================= ADAPTER =================
        adapter = TripAdapter(TripManager.tripList)

        binding.rvTrip.layoutManager = LinearLayoutManager(this)
        binding.rvTrip.adapter = adapter

        setupSwipeToDelete()

        // ================= DAY BUTTON =================
        binding.btnDay1.setOnClickListener { switchDay(1) }
        binding.btnDay2.setOnClickListener { switchDay(2) }
        binding.btnDay3.setOnClickListener { switchDay(3) }
        binding.btnDay4.setOnClickListener { switchDay(4) }

        // ================= ADD =================
        binding.btnAddTrip.setOnClickListener {
            showAddDialog()
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.filterByDay(currentDay)
    }

    private fun switchDay(day: Int) {
        currentDay = day
        adapter.filterByDay(day)
    }

    // ================= ADD DIALOG =================
    private fun showAddDialog() {
        val dialogBinding = DialogAddTripBinding.inflate(layoutInflater)

        val dialog = AlertDialog.Builder(this)
            .setView(dialogBinding.root)
            .create()

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        dialogBinding.btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        dialogBinding.btnAdd.setOnClickListener {
            val item = TripItem(
                title = dialogBinding.etTitle.text.toString(),
                location = dialogBinding.etLocation.text.toString(),
                time = dialogBinding.etTime.text.toString(),
                note = dialogBinding.etNote.text.toString(),
                day = currentDay
            )

            TripManager.tripList.add(item)
            adapter.filterByDay(currentDay)
            dialog.dismiss()
        }

        dialog.show()
    }

    // ================= SWIPE DELETE =================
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
