package com.caress.triptravelapp.ui.trip

import android.app.AlertDialog
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.data.TripItem
import com.caress.triptravelapp.databinding.DialogAddTripBinding
import com.caress.triptravelapp.databinding.ItemTripBinding
import android.content.Intent
import android.net.Uri

class TripAdapter(
    private val allTrips: MutableList<TripItem>
) : RecyclerView.Adapter<TripAdapter.ViewHolder>() {

    private var filteredTrips = mutableListOf<TripItem>()
    private var currentDay = 1

    init {
        filterByDay(1)
    }

    fun filterByDay(day: Int) {
        currentDay = day
        filteredTrips = allTrips.filter { it.day == day }.toMutableList()
        notifyDataSetChanged()
    }

    fun removeAt(position: Int) {
        val item = filteredTrips[position]
        allTrips.remove(item)
        filteredTrips.removeAt(position)
        notifyItemRemoved(position)
    }

    inner class ViewHolder(val binding: ItemTripBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTripBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = filteredTrips[position]

        holder.binding.apply {
            tvTitle.text = item.title
            tvLocation.text = item.location
            tvTime.text = item.time
            tvNote.text = item.note

            cbDone.isChecked = item.isDone
            setStrike(tvTitle, item.isDone)

            cbDone.setOnCheckedChangeListener { _, checked ->
                item.isDone = checked
                setStrike(tvTitle, checked)
            }

            // 🔥 TAP ITEM → EDIT
            root.setOnClickListener {
                showEditDialog(holder, item)
            }
        }
        holder.binding.tvLocation.text = item.location

        holder.binding.tvLocation.setOnClickListener {
            val uri = Uri.parse("geo:0,0?q=${item.location}")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            holder.itemView.context.startActivity(intent)
        }

    }

    override fun getItemCount(): Int = filteredTrips.size

    private fun setStrike(tv: android.widget.TextView, done: Boolean) {
        if (done) {
            tv.paintFlags = tv.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            tv.alpha = 0.5f
        } else {
            tv.paintFlags = tv.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            tv.alpha = 1f
        }
    }

    // =========================
    // EDIT DIALOG
    // =========================
    private fun showEditDialog(holder: ViewHolder, item: TripItem) {
        val context = holder.itemView.context
        val dialog = DialogAddTripBinding.inflate(LayoutInflater.from(context))

        // PREFILL DATA
        dialog.etTitle.setText(item.title)
        dialog.etLocation.setText(item.location)
        dialog.etTime.setText(item.time)
        dialog.etNote.setText(item.note)

        AlertDialog.Builder(context)
            .setTitle("Edit Plan")
            .setView(dialog.root)
            .setPositiveButton("Save") { _, _ ->
                item.title = dialog.etTitle.text.toString()
                item.location = dialog.etLocation.text.toString()
                item.time = dialog.etTime.text.toString()
                item.note = dialog.etNote.text.toString()

                notifyItemChanged(holder.adapterPosition)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
