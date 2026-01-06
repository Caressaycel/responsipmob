package com.caress.triptravelapp.data

import com.google.firebase.database.FirebaseDatabase

object FirebaseHelper {

    // Reference utama ke "destinations"
    private val database =
        FirebaseDatabase.getInstance().getReference("destinations")

    fun getDestinationRef() = database
}
