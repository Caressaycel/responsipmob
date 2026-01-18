package com.caress.triptravelapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.caress.triptravelapp.data.Comment
import com.caress.triptravelapp.databinding.ItemCommentBinding

class CommentAdapter(
    private val list: MutableList<Comment>
) : RecyclerView.Adapter<CommentAdapter.VH>() {

    inner class VH(val b: ItemCommentBinding) :
        RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemCommentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val comment = list[position]
        holder.b.tvUsername.text = comment.username
        holder.b.tvComment.text = comment.message
    }

    override fun getItemCount(): Int = list.size
}
