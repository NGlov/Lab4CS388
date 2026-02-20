package com.example.lab4

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val campground = intent.getSerializableExtra("CAMPGROUND_EXTRA") as? Campground

        val imageView: ImageView = findViewById(R.id.detail_image)
        val nameView: TextView = findViewById(R.id.detail_name)
        val descriptionView: TextView = findViewById(R.id.detail_description)
        val locationView: TextView = findViewById(R.id.detail_location)

        if (campground != null) {
            nameView.text = campground.name
            descriptionView.text = campground.description
            locationView.text = "Lat: ${campground.latitude}, Long: ${campground.longitude}"

            val imageUrl = campground.images?.firstOrNull()?.url
            Glide.with(this)
                .load(imageUrl)
                .centerCrop()
                .into(imageView)
        }
    }
}