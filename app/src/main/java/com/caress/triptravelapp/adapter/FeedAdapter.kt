package com.caress.triptravelapp.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.caress.triptravelapp.R
import com.caress.triptravelapp.data.Comment
import com.caress.triptravelapp.data.Feed
import com.caress.triptravelapp.databinding.ItemFeedBinding
import com.google.android.material.bottomsheet.BottomSheetDialog

class FeedAdapter(
    private val list: MutableList<Feed>
) : RecyclerView.Adapter<FeedAdapter.VH>() {

    class VH(val b: ItemFeedBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemFeedBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val context = holder.itemView.context
        val pos = holder.bindingAdapterPosition
        if (pos == RecyclerView.NO_POSITION) return

        val feed = list[pos]

        // ================= USER =================
        holder.b.tvUsername.text = feed.username
        holder.b.tvCaption.text = feed.caption

        // ================= LOCATION (FIXED) =================
        if (!feed.location.isNullOrBlank()) {
            holder.b.layoutLocation.visibility = View.VISIBLE
            holder.b.tvLocation.text = feed.location

            holder.b.layoutLocation.setOnClickListener {
                val uri = Uri.parse("geo:0,0?q=${Uri.encode(feed.location)}")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                if (intent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(intent)
                }
            }
        } else {
            holder.b.layoutLocation.visibility = View.GONE
        }

        // ================= AVATAR =================
        Glide.with(context)
            .load(feed.avatar)
            .circleCrop()
            .into(holder.b.imgAvatar)

        // ================= IMAGE =================
        when {
            feed.imageUri != null -> {
                Glide.with(context)
                    .load(feed.imageUri)
                    .into(holder.b.imgFeed)
            }
            feed.imageRes != null -> {
                holder.b.imgFeed.setImageResource(feed.imageRes)
            }
            else -> {
                holder.b.imgFeed.setImageDrawable(null)
            }
        }

        // ================= LIKE =================
        holder.b.btnLikeItem.setImageResource(
            if (feed.isLiked) R.drawable.ic_heart
            else R.drawable.ic_heart_outline
        )

        holder.b.btnLikeItem.setOnClickListener {
            feed.isLiked = !feed.isLiked
            notifyItemChanged(pos)
        }

        // ================= LAST COMMENT =================
        if (feed.comments.isNotEmpty()) {
            val last = feed.comments.last()
            holder.b.tvLastComment.text =
                "${last.username}: ${last.message}"
            holder.b.tvLastComment.visibility = View.VISIBLE
        } else {
            holder.b.tvLastComment.visibility = View.GONE
        }

        // ================= COMMENT BUTTON =================
        holder.b.btnCommentItem.setOnClickListener {
            val dialog = BottomSheetDialog(context)
            val view = LayoutInflater.from(context)
                .inflate(R.layout.bottom_sheet_comment, null)

            val etComment = view.findViewById<EditText>(R.id.etComment)
            val btnSend = view.findViewById<Button>(R.id.btnSendComment)

            btnSend.setOnClickListener {
                val text = etComment.text.toString().trim()
                if (text.isNotEmpty()) {
                    feed.comments.add(
                        Comment(
                            username = "caress",
                            message = text
                        )
                    )
                    notifyItemChanged(pos)
                    dialog.dismiss()
                }
            }

            dialog.setContentView(view)
            dialog.show()
        }

        // ================= DOUBLE TAP LIKE =================
        holder.b.imgFeed.setOnClickListener(object : View.OnClickListener {
            private var lastClickTime = 0L

            override fun onClick(v: View?) {
                val now = System.currentTimeMillis()
                if (now - lastClickTime < 300) {
                    feed.isLiked = true
                    notifyItemChanged(pos)

                    holder.b.imgHeartOverlay.apply {
                        visibility = View.VISIBLE
                        startAnimation(
                            AnimationUtils.loadAnimation(context, R.anim.heart_pop)
                        )
                        postDelayed({ visibility = View.GONE }, 600)
                    }
                }
                lastClickTime = now
            }
        })
    }

    override fun getItemCount(): Int = list.size
}
