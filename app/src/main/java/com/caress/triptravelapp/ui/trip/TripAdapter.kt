package com.caress.triptravelapp.ui.trip

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.EditText
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.data.TripItem
import com.caress.triptravelapp.databinding.ItemTripBinding

class TripAdapter(
    private val tripList: MutableList<TripItem>
) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    inner class TripViewHolder(val binding: ItemTripBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val binding = ItemTripBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TripViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val item = tripList[position]
        holder.binding.tvTitle.text = item.title

        // EDIT itinerary
        holder.binding.root.setOnClickListener {
            val input = EditText(holder.itemView.context)
            input.setText(item.title)

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Edit Itinerary")
                .setView(input)
                .setPositiveButton("Save") { _, _ ->
                    item.title = input.text.toString()
                    notifyItemChanged(position)
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        // DELETE itinerary
        holder.binding.btnDelete.setOnClickListener {
            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Delete")
                .setMessage("Hapus itinerary ini?")
                .setPositiveButton("Yes") { _, _ ->
                    tripList.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, tripList.size)
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    override fun getItemCount(): Int = tripList.size
}
