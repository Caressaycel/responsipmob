package com.caress.triptravelapp.data

data class TripItem(
    var id: String? = null,
    var title: String = "",
    var location: String = "",
    var time: String = "",
    var note: String = "",
    var day: Int = 1,
    var isDone: Boolean = false
)

