package com.caress.triptravelapp.ui.destination

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.caress.triptravelapp.databinding.ActivityDetailDestinationBinding
import com.caress.triptravelapp.ui.trip.MyTripActivity
import com.google.android.gms.maps.*
import com.google.android.gms.maps.model.*

class DetailDestinationActivity :
    AppCompatActivity(),
    OnMapReadyCallback {

    private lateinit var binding: ActivityDetailDestinationBinding
    private lateinit var mapView: MapView
    private lateinit var googleMap: GoogleMap

    private var locationName: String = ""
    private lateinit var latLng: LatLng

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailDestinationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ================= TOOLBAR =================
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        // ================= DATA INTENT =================
        val name = intent.getStringExtra("name") ?: ""
        val desc = intent.getStringExtra("description") ?: ""
        locationName = intent.getStringExtra("location") ?: ""
        val imageUri = intent.getStringExtra("imageUri")
        val imageRes = intent.getIntExtra("imageRes", 0)

        binding.tvName.text = name
        binding.tvLocation.text = locationName
        binding.tvDescription.text = desc

        when {
            imageUri != null -> binding.imgDestination.setImageURI(Uri.parse(imageUri))
            imageRes != 0 -> binding.imgDestination.setImageResource(imageRes)
        }

        // ================= BUTTON TAMBAH KE MY TRIP =================
        binding.btnAddTrip.setOnClickListener {
            val intent = Intent(this, MyTripActivity::class.java)
            intent.putExtra("name", name)
            intent.putExtra("location", locationName)
            startActivity(intent)
        }

        // ================= BUTTON NAVIGASI =================
        binding.btnNavigate.setOnClickListener {
            openGoogleMapsDirection()
        }

        // ================= MAP =================
        mapView = binding.mapView
        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        googleMap.mapType = GoogleMap.MAP_TYPE_NORMAL
        googleMap.uiSettings.isZoomControlsEnabled = true
        googleMap.uiSettings.isCompassEnabled = true

        val loc = locationName.lowercase()

        latLng = when {
            loc.contains("bali") -> LatLng(-8.3405, 115.0920)
            loc.contains("tokyo") || loc.contains("japan") -> LatLng(35.6762, 139.6503)
            loc.contains("seoul") || loc.contains("korea") -> LatLng(37.5665, 126.9780)
            loc.contains("bangkok") || loc.contains("thailand") -> LatLng(13.7563, 100.5018)
            loc.contains("beijing") || loc.contains("china") -> LatLng(39.9042, 116.4074)
            else -> LatLng(0.0, 0.0)
        }

        googleMap.clear()

        googleMap.addMarker(
            MarkerOptions()
                .position(latLng)
                .title(locationName)
        )

        googleMap.animateCamera(
            CameraUpdateFactory.newLatLngZoom(latLng, 12f)
        )

        // klik map / marker
        setupMapClick()
    }

    // ================= MAP CLICK =================
    private fun setupMapClick() {

        googleMap.setOnMarkerClickListener {
            openGoogleMaps()
            true
        }

        googleMap.setOnMapClickListener {
            openGoogleMaps()
        }
    }

    // ================= OPEN GOOGLE MAPS (SEARCH) =================
    private fun openGoogleMaps() {
        val uri = Uri.parse(
            "https://www.google.com/maps/search/?api=1&query=${latLng.latitude},${latLng.longitude}"
        )
        openMapIntent(uri)
    }

    // ================= OPEN GOOGLE MAPS (DIRECTION) =================
    private fun openGoogleMapsDirection() {
        val uri = Uri.parse(
            "google.navigation:q=${latLng.latitude},${latLng.longitude}"
        )
        openMapIntent(uri)
    }

    // ================= SAFE INTENT =================
    private fun openMapIntent(uri: Uri) {
        val intent = Intent(Intent.ACTION_VIEW, uri)
        intent.setPackage("com.google.android.apps.maps")

        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "Google Maps tidak ditemukan", Toast.LENGTH_SHORT).show()
        }
    }

    // ================= MAP LIFECYCLE =================
    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }
}
