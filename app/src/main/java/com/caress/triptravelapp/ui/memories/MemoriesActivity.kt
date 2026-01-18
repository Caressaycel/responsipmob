package com.caress.triptravelapp.ui.memories

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.caress.triptravelapp.R
import com.caress.triptravelapp.adapter.FeedAdapter
import com.caress.triptravelapp.adapter.StoryAdapter
import com.caress.triptravelapp.data.Feed
import com.caress.triptravelapp.data.FeedRepository
import com.caress.triptravelapp.data.Story
import com.caress.triptravelapp.databinding.ActivityMemoriesBinding
import com.caress.triptravelapp.ui.home.HomeActivity
import java.io.File

class MemoriesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMemoriesBinding
    private lateinit var feedAdapter: FeedAdapter

    private var imageUri: Uri? = null
    private var currentPreview: ImageView? = null

    // ================= CAMERA =================
    private val cameraLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success && imageUri != null) {
                currentPreview?.setImageURI(imageUri)
                currentPreview?.visibility = View.VISIBLE
            }
        }

    // ================= GALLERY =================
    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                imageUri = it
                currentPreview?.setImageURI(it)
                currentPreview?.visibility = View.VISIBLE
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMemoriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarMemories)
        supportActionBar?.setDisplayShowTitleEnabled(false)

// ⬅ BACK KE HOME
        binding.btnBack.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
            // balik ke activity sebelumnya (Home)
        }

// ➕ ADD POST
        binding.btnAddPost.setOnClickListener {
            showAddPostDialog()
        }


        // ================= STORY =================
        binding.rvStory.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvStory.adapter = StoryAdapter(getStoryDummy())

        // ================= FEED =================
        if (FeedRepository.feedList.isEmpty()) {
            FeedRepository.feedList.addAll(getFeedDummy())
        }

        feedAdapter = FeedAdapter(FeedRepository.feedList)
        binding.rvFeed.layoutManager = LinearLayoutManager(this)
        binding.rvFeed.adapter = feedAdapter

        // ================= ADD POST =================
        binding.btnAddPost.setOnClickListener {
            showAddPostDialog()
        }
    }

    // ================= ADD POST DIALOG =================
    private fun showAddPostDialog() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_add_post)
        dialog.setCancelable(true)

        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // ✅ FIX ID DI SINI
        val etCaption = dialog.findViewById<EditText>(R.id.etCaption)
        val etLocation = dialog.findViewById<EditText>(R.id.etLocation)
        val btnCamera = dialog.findViewById<Button>(R.id.btnCamera)
        val btnGallery = dialog.findViewById<Button>(R.id.btnGallery)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)
        val btnCancel = dialog.findViewById<Button>(R.id.btnCancel)
        val imgPreview = dialog.findViewById<ImageView>(R.id.imgPreview)

        currentPreview = imgPreview
        imageUri = null
        imgPreview.visibility = View.GONE

        btnCamera.setOnClickListener {
            imageUri = createImageUri()
            cameraLauncher.launch(imageUri)
        }

        btnGallery.setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnSave.setOnClickListener {
            val caption = etCaption.text.toString().trim()
            val location = etLocation.text.toString().trim()

            if (imageUri == null) {
                etCaption.error = "Pilih foto dulu"
                return@setOnClickListener
            }

            val newFeed = Feed(
                username = "caress",
                avatar = R.drawable.avatar1,
                caption = caption,
                imageUri = imageUri,
                location = location.ifEmpty { null }
            )

            FeedRepository.feedList.add(0, newFeed)
            feedAdapter.notifyItemInserted(0)
            binding.rvFeed.scrollToPosition(0)

            hideKeyboard()
            Toast.makeText(this, "Post berhasil ditambahkan", Toast.LENGTH_SHORT).show()

            dialog.dismiss()
        }

        dialog.setOnDismissListener {
            imageUri = null
            currentPreview = null
        }

        dialog.show()
    }

    // ================= HELPER =================
    private fun createImageUri(): Uri {
        val file = File.createTempFile("camera_", ".jpg", cacheDir)
        return FileProvider.getUriForFile(
            this,
            "${packageName}.provider",
            file
        )
    }

    private fun hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.root.windowToken, 0)
    }

    private fun getStoryDummy(): List<Story> =
        listOf(
            Story("caress", R.drawable.avatar1),
            Story("agnes", R.drawable.avatar2),
            Story("alya", R.drawable.avatar3),
            Story("lail", R.drawable.avatar4),
            Story("okta", R.drawable.avatar5),
            Story("andra", R.drawable.avatar6)
        )

    private fun getFeedDummy(): List<Feed> =
        listOf(
            Feed("caress", R.drawable.avatar1, "Liburan ke bukit", R.drawable.feed1, null, "Malang, Indonesia"),
            Feed("agnes", R.drawable.avatar2, "Hari yang menyenangkan", R.drawable.feed2, null, "Bandung"),
            Feed("alya", R.drawable.avatar3, "Belat", R.drawable.feed3, null, "Yogyakarta"),
            Feed("lail", R.drawable.avatar4, "Pegunungan", R.drawable.feed4, null, "Bromo"),
            Feed("okta", R.drawable.avatar5, "Mengsedih", R.drawable.feed5, null, "Bali"),
            Feed("andra", R.drawable.avatar6, "Apaan tuh", R.drawable.feed6, null, null)
        )
}
