package com.caress.triptravelapp.ui.destination

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.caress.triptravelapp.R
import com.caress.triptravelapp.data.Destination
import com.caress.triptravelapp.databinding.ActivityDestinationBinding
import com.caress.triptravelapp.ui.home.HomeActivity
import java.io.File

class DestinationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDestinationBinding
    private lateinit var adapter: DestinationAdapter

    private val destinationList = mutableListOf<Destination>()

    private var imageUri: Uri? = null
    private var imgPreview: ImageView? = null

    // ================= GALLERY =================
    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                imageUri = it
                imgPreview?.setImageURI(it)
                imgPreview?.visibility = View.VISIBLE
            }
        }

    // ================= CAMERA =================
    private val cameraLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success && imageUri != null) {
                imgPreview?.setImageURI(imageUri)
                imgPreview?.visibility = View.VISIBLE
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDestinationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ================= TOOLBAR =================
        setSupportActionBar(binding.toolbarDestination)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Destinations"

        binding.toolbarDestination.setNavigationOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        // ================= DATA AWAL =================
        destinationList.addAll(
            listOf(
                Destination("Bali", "Pulau wisata", "Bali, Indonesia", imageRes = R.drawable.bali),
                Destination("Japan", "Negeri Sakura", "Tokyo, Japan", imageRes = R.drawable.japan),
                Destination("Korea", "K-Pop & Drama", "Seoul, Korea", imageRes = R.drawable.korea),
                Destination("Bangkok", "Wisata Thailand", "Bangkok", imageRes = R.drawable.bangkok),
                Destination("China", "Negeri Tirai Bambu", "Beijing", imageRes = R.drawable.china)
            )
        )

        // ================= ADAPTER =================
        adapter = DestinationAdapter(destinationList) { item, position ->
            showEditDialog(item, position)
        }

        binding.rvDestination.apply {
            layoutManager = GridLayoutManager(this@DestinationActivity, 2)
            adapter = this@DestinationActivity.adapter
        }

        // ================= SEARCH =================
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // ================= ADD =================
        binding.fabAddDestination.setOnClickListener {
            showAddDialog()
        }
    }

    // ================= ADD DIALOG =================
    private fun showAddDialog() {
        val view = layoutInflater.inflate(R.layout.dialog_add_destination, null)

        val etName = view.findViewById<EditText>(R.id.etName)
        val etDesc = view.findViewById<EditText>(R.id.etDesc)
        val etLocation = view.findViewById<EditText>(R.id.etLocation)
        val btnGallery = view.findViewById<Button>(R.id.btnGallery)
        val btnCamera = view.findViewById<Button>(R.id.btnCamera)

        imgPreview = view.findViewById(R.id.imgPreview)
        imageUri = null
        imgPreview?.visibility = View.GONE

        btnGallery.setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        btnCamera.setOnClickListener {
            imageUri = createImageUri()
            cameraLauncher.launch(imageUri)
        }

        AlertDialog.Builder(this)
            .setTitle("Tambah Destinasi")
            .setView(view)
            .setPositiveButton("Simpan") { _, _ ->
                if (imageUri == null) return@setPositiveButton

                destinationList.add(
                    Destination(
                        name = etName.text.toString(),
                        description = etDesc.text.toString(),
                        location = etLocation.text.toString(),
                        imageUri = imageUri
                    )
                )
                adapter.notifyItemInserted(destinationList.size - 1)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    // ================= EDIT DIALOG =================
    private fun showEditDialog(item: Destination, position: Int) {
        val view = layoutInflater.inflate(R.layout.dialog_add_destination, null)

        val etName = view.findViewById<EditText>(R.id.etName)
        val etDesc = view.findViewById<EditText>(R.id.etDesc)
        val etLocation = view.findViewById<EditText>(R.id.etLocation)
        val btnGallery = view.findViewById<Button>(R.id.btnGallery)
        val btnCamera = view.findViewById<Button>(R.id.btnCamera)

        imgPreview = view.findViewById(R.id.imgPreview)

        etName.setText(item.name)
        etDesc.setText(item.description)
        etLocation.setText(item.location)

        imageUri = item.imageUri
        imageUri?.let {
            imgPreview?.setImageURI(it)
            imgPreview?.visibility = View.VISIBLE
        }

        btnGallery.setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        btnCamera.setOnClickListener {
            imageUri = createImageUri()
            cameraLauncher.launch(imageUri)
        }

        AlertDialog.Builder(this)
            .setTitle("Edit Destinasi")
            .setView(view)
            .setPositiveButton("Update") { _, _ ->
                destinationList[position] = item.copy(
                    name = etName.text.toString(),
                    description = etDesc.text.toString(),
                    location = etLocation.text.toString(),
                    imageUri = imageUri
                )
                adapter.notifyItemChanged(position)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    // ================= HELPER =================
    private fun createImageUri(): Uri {
        val file = File.createTempFile("dest_", ".jpg", cacheDir)
        return FileProvider.getUriForFile(
            this,
            "$packageName.provider",
            file
        )
    }
}
