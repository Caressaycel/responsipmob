package com.caress.triptravelapp.utils

import com.caress.triptravelapp.data.TripItem
import com.google.firebase.database.*

object FirebaseTripManager {

    private val database =
        FirebaseDatabase.getInstance().getReference("trips")
    private val deviceId = android.os.Build.ID

    fun getTripRef(): DatabaseReference {
        return database.child(deviceId)
    }

    fun addTrip(trip: TripItem) {
        val key = getTripRef().push().key ?: return
        trip.id = key
        getTripRef().child(key).setValue(trip)
    }

    fun updateTrip(trip: TripItem) {
        trip.id?.let {
            getTripRef().child(it).setValue(trip)
        }
    }

    fun deleteTrip(trip: TripItem) {
        trip.id?.let {
            getTripRef().child(it).removeValue()
        }
    }

    fun loadTrips(onResult: (List<TripItem>) -> Unit) {
        getTripRef().addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<TripItem>()
                for (child in snapshot.children) {
                    val trip = child.getValue(TripItem::class.java)
                    trip?.let { list.add(it) }
                }
                onResult(list)
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }
}
