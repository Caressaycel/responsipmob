package com.caress.triptravelapp.data

import android.net.Uri

data class Feed(
    val username: String,
    val avatar: Int,
    val caption: String,
    val imageRes: Int? = null,
    val imageUri: Uri? = null,
    val location: String? = null,

    var isLiked: Boolean = false,

    // 🔥 LIST KOMENTAR DENGAN USER
    val comments: MutableList<Comment> = mutableListOf()
)
