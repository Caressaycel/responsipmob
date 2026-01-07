package com.caress.triptravelapp.data

data class TripItem(
    var title: String,
    var location: String,
    var time: String,
    var note: String,
    var day: Int,
    var isDone: Boolean = false
)
