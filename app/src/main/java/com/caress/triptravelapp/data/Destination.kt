package com.caress.triptravelapp.data

import android.net.Uri

data class Destination(
    val name: String,
    val description: String,
    val location: String,
    val imageRes: Int? = null,
    val imageUri: Uri? = null
)

