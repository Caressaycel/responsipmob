package com.caress.triptravelapp.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.caress.triptravelapp.data.Story
import com.caress.triptravelapp.databinding.ItemStoryBinding
import com.caress.triptravelapp.ui.memories.StoryActivity

class StoryAdapter(private val list: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.VH>() {

    inner class VH(val b: ItemStoryBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH =
        VH(ItemStoryBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, i: Int) {
        val s = list[i]
        h.b.tvUsername.text = s.username
        Glide.with(h.itemView.context).load(s.avatar).circleCrop().into(h.b.imgAvatar)

        h.itemView.setOnClickListener {
            val c = h.itemView.context
            c.startActivity(
                Intent(c, StoryActivity::class.java)
                    .putExtra("story_image", s.avatar)
                    .putExtra("username", s.username)
            )
        }
    }

    override fun getItemCount() = list.size
}
