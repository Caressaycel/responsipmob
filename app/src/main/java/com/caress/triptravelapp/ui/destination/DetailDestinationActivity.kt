package com.caress.triptravelapp.ui.destination

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.databinding.ActivityDetailDestinationBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class DetailDestinationActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityDetailDestinationBinding
    private lateinit var googleMap: GoogleMap
    private lateinit var destinationName: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailDestinationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        destinationName = intent.getStringExtra("name") ?: ""
        val desc = intent.getStringExtra("desc") ?: ""
        val image = intent.getIntExtra("image", 0)

        binding.tvTitle.text = destinationName
        binding.tvDescription.text = desc
        binding.imgHeader.setImageResource(image)

        binding.btnBack.setOnClickListener {
            finish()
        }

        //
        val mapFragment = supportFragmentManager
            .findFragmentById(com.caress.triptravelapp.R.id.mapFragment) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        val location = when (destinationName) {
            "Bali" -> LatLng(-8.409518, 115.188919)
            "Japan" -> LatLng(35.6762, 139.6503)
            "Korea" -> LatLng(37.5665, 126.9780)
            "Bangkok" -> LatLng(13.7563, 100.5018)
            "China" -> LatLng(39.9042, 116.4074)
            else -> LatLng(0.0, 0.0)
        }

        googleMap.addMarker(
            MarkerOptions()
                .position(location)
                .title(destinationName)
        )

        googleMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(location, 10f)
        )
    }
}
