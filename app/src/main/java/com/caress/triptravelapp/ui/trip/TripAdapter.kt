package com.caress.triptravelapp.ui.trip

import android.app.AlertDialog
import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.data.TripItem
import com.caress.triptravelapp.databinding.DialogAddTripBinding
import com.caress.triptravelapp.databinding.ItemTripBinding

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

            // ===== CHECKBOX (AMAN DARI RECYCLE BUG) =====
            cbDone.setOnCheckedChangeListener(null)
            cbDone.isChecked = item.isDone
            setStrike(tvTitle, item.isDone)

            cbDone.setOnCheckedChangeListener { _, checked ->
                item.isDone = checked
                setStrike(tvTitle, checked)
            }

            // ===== TAP ITEM → EDIT =====
            root.setOnClickListener {
                showEditDialog(holder, item)
            }
        }

        // ===== KLIK LOKASI → GOOGLE MAPS =====
        holder.binding.tvLocation.setOnClickListener {
            openMaps(holder, item.location)
        }
    }

    override fun getItemCount(): Int = filteredTrips.size

    private fun setStrike(tv: TextView, done: Boolean) {
        if (done) {
            tv.paintFlags = tv.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            tv.alpha = 0.5f
        } else {
            tv.paintFlags = tv.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            tv.alpha = 1f
        }
    }

    // =========================
    // OPEN GOOGLE MAPS (SAFE)
    // =========================
    private fun openMaps(holder: ViewHolder, location: String) {
        val context = holder.itemView.context
        val uri = Uri.parse("geo:0,0?q=$location")
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage("com.google.android.apps.maps")
        }

        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        } else {
            // fallback ke browser
            context.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/maps/search/?api=1&query=$location")
                )
            )
        }
    }

    // =========================
    // EDIT PLAN DIALOG (FINAL)
    // =========================
    private fun showEditDialog(holder: ViewHolder, item: TripItem) {
        val context = holder.itemView.context
        val dialogBinding = DialogAddTripBinding.inflate(LayoutInflater.from(context))

        // MODE EDIT
        dialogBinding.tvTitle.text = "Edit Plan"
        dialogBinding.btnAdd.text = "Save"

        // PREFILL
        dialogBinding.etTitle.setText(item.title)
        dialogBinding.etLocation.setText(item.location)
        dialogBinding.etTime.setText(item.time)
        dialogBinding.etNote.setText(item.note)

        val dialog = AlertDialog.Builder(context)
            .setView(dialogBinding.root)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        dialogBinding.btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        dialogBinding.btnAdd.setOnClickListener {
            item.title = dialogBinding.etTitle.text.toString()
            item.location = dialogBinding.etLocation.text.toString()
            item.time = dialogBinding.etTime.text.toString()
            item.note = dialogBinding.etNote.text.toString()

            notifyItemChanged(holder.adapterPosition)
            dialog.dismiss()
        }

        dialog.show()
    }
}
