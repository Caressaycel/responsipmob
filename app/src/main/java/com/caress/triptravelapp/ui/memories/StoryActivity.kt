package com.caress.triptravelapp.ui.memories

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.caress.triptravelapp.databinding.ActivityStoryBinding

class StoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val img = intent.getIntExtra("story_image", 0)
        val user = intent.getStringExtra("username")

        binding.tvUsername.text = user
        Glide.with(this).load(img).into(binding.imgStory)

        binding.btnClose.setOnClickListener { finish() }
    }
}
