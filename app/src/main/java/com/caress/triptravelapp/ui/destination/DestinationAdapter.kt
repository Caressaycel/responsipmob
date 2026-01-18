package com.caress.triptravelapp.ui.destination

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.R
import com.caress.triptravelapp.data.Destination
import com.caress.triptravelapp.databinding.ItemDestinationGridBinding

class DestinationAdapter(
    private val list: MutableList<Destination>,
    private val onEdit: (Destination, Int) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.ViewHolder>() {

    // ================= DATA ASLI (UNTUK SEARCH) =================
    private val fullList: MutableList<Destination> = ArrayList(list)

    inner class ViewHolder(
        val binding: ItemDestinationGridBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDestinationGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        val context = holder.itemView.context

        // ================= TEXT =================
        holder.binding.tvName.text = item.name
        holder.binding.tvLocation.text = item.location

        // ================= IMAGE (FIXED) =================
        when {
            item.imageUri != null -> {
                // ✅ LANGSUNG PAKE URI
                holder.binding.imgDestination.setImageURI(item.imageUri)
            }
            item.imageRes != null -> {
                holder.binding.imgDestination.setImageResource(item.imageRes)
            }
            else -> {
                holder.binding.imgDestination.setImageResource(
                    R.drawable.ic_image_placeholder
                )
            }
        }

        // =================================================
        // 📍 KLIK LOKASI → GOOGLE MAPS (AMAN + FALLBACK)
        // =================================================
        holder.binding.tvLocation.setOnClickListener {
            val geoUri =
                Uri.parse("geo:0,0?q=${Uri.encode(item.location)}")

            val mapIntent = Intent(Intent.ACTION_VIEW, geoUri).apply {
                setPackage("com.google.android.apps.maps")
            }

            if (mapIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(mapIntent)
            } else {
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(
                            "https://www.google.com/maps/search/?api=1&query=${
                                Uri.encode(item.location)
                            }"
                        )
                    )
                )
            }
        }

        // ================= KLIK ITEM → DETAIL DESTINASI =================
        holder.binding.root.setOnClickListener {
            val intent = Intent(context, DetailDestinationActivity::class.java).apply {
                putExtra("name", item.name)
                putExtra("description", item.description)
                putExtra("location", item.location)
                putExtra("imageRes", item.imageRes ?: 0)
                putExtra("imageUri", item.imageUri) // ✅ KIRIM URI
            }
            context.startActivity(intent)
        }

        // ================= TITIK 3 (EDIT & DELETE) =================
        holder.binding.btnMore.setOnClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.menu_destination_item, popup.menu)

            popup.setOnMenuItemClickListener { menu ->
                when (menu.itemId) {

                    R.id.action_edit -> {
                        val pos = holder.bindingAdapterPosition
                        if (pos != RecyclerView.NO_POSITION) {
                            onEdit(item, pos)
                        }
                        true
                    }

                    R.id.action_delete -> {
                        val pos = holder.bindingAdapterPosition
                        if (pos != RecyclerView.NO_POSITION) {
                            val removed = list[pos]
                            list.removeAt(pos)
                            fullList.remove(removed)
                            notifyItemRemoved(pos)
                        }
                        true
                    }

                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int = list.size

    // ================= SEARCH FILTER =================
    fun filter(query: String) {
        list.clear()

        if (query.isBlank()) {
            list.addAll(fullList)
        } else {
            list.addAll(
                fullList.filter {
                    it.name.contains(query, ignoreCase = true) ||
                            it.location.contains(query, ignoreCase = true)
                }
            )
        }
        notifyDataSetChanged()
    }
}
