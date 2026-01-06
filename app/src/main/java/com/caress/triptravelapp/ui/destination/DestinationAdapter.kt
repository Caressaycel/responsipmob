package com.caress.triptravelapp.ui.destination

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.data.Destination
import com.caress.triptravelapp.databinding.ItemDestinationGridBinding
import java.util.Locale

class DestinationAdapter(
    private val originalList: List<Destination>,
    private val onClick: (Destination) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.ViewHolder>() {

    private val filteredList = originalList.toMutableList()

    inner class ViewHolder(
        val binding: ItemDestinationGridBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemDestinationGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val data = filteredList[position]

        holder.binding.apply {
            imgDestination.setImageResource(data.imageRes)
            tvName.text = data.name
            tvDesc.text = data.description

            root.setOnClickListener {
                onClick(data)
            }
        }
    }

    override fun getItemCount(): Int = filteredList.size

    // ===============================
    // FILTER SEARCH
    // ===============================
    fun filter(query: String) {
        filteredList.clear()

        if (query.isEmpty()) {
            filteredList.addAll(originalList)
        } else {
            val search = query.lowercase(Locale.getDefault())
            filteredList.addAll(
                originalList.filter {
                    it.name.lowercase(Locale.getDefault()).contains(search)
                }
            )
        }

        notifyDataSetChanged()
    }
}
