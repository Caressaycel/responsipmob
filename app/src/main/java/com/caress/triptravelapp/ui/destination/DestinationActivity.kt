package com.caress.triptravelapp.ui.destination

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.caress.triptravelapp.R
import com.caress.triptravelapp.data.Destination
import com.caress.triptravelapp.databinding.ActivityDestinationBinding

class DestinationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDestinationBinding
    private lateinit var destinationAdapter: DestinationAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDestinationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ===============================
        // DATA DESTINATION
        // ===============================
        val destinationList = listOf(
            Destination(
                name = "Bali",
                description = "Bali adalah pulau wisata terkenal di Indonesia yang menawarkan keindahan pantai, budaya tradisional yang kuat, serta suasana tropis yang menenangkan.",
                imageRes = R.drawable.bali,
                lat = -8.409518,
                lng = 115.188919
            ),
            Destination(
                name = "Japan",
                description = "Jepang memadukan tradisi dan teknologi modern dalam satu negara. Dikenal dengan bunga sakura, budaya disiplin, kuliner khas, serta kota-kota futuristik seperti Tokyo.",
                imageRes = R.drawable.japan,
                lat = 35.6762,
                lng = 139.6503
            ),
            Destination(
                name = "Korea",
                description = "Korea Selatan terkenal dengan K-Pop, drama Korea, teknologi maju, dan kuliner khas seperti kimchi.",
                imageRes = R.drawable.korea,
                lat = 37.5665,
                lng = 126.9780
            ),
            Destination(
                name = "Bangkok",
                description = "Bangkok adalah ibu kota Thailand yang ramai dan penuh warna. Dikenal dengan kuil megah, pasar malam, street food lezat, serta kehidupan kota yang dinamis.",
                imageRes = R.drawable.bangkok,
                lat = 13.7563,
                lng = 100.5018
            ),
            Destination(
                name = "China",
                description = "China merupakan negara dengan sejarah panjang dan budaya yang kaya. Daya tariknya meliputi Tembok Besar, kota modern seperti Shanghai, serta warisan tradisional yang kuat.",
                imageRes = R.drawable.china,
                lat = 39.9042,
                lng = 116.4074
            )
        )

        // ===============================
        // SETUP ADAPTER
        // ===============================
        destinationAdapter = DestinationAdapter(
            originalList = destinationList
        ) { selectedDestination ->

            val intent = Intent(
                this@DestinationActivity,
                DetailDestinationActivity::class.java
            )

            intent.putExtra("name", selectedDestination.name)
            intent.putExtra("desc", selectedDestination.description)
            intent.putExtra("image", selectedDestination.imageRes)
            intent.putExtra("lat", selectedDestination.lat)
            intent.putExtra("lng", selectedDestination.lng)

            startActivity(intent)
        }

        // ===============================
        // SETUP RECYCLER VIEW
        // ===============================
        binding.rvDestination.layoutManager =
            GridLayoutManager(this, 2)

        binding.rvDestination.adapter = destinationAdapter

        // ===============================
        // SEARCH REAL-TIME
        // ===============================
        binding.etSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                destinationAdapter.filter(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }
}
