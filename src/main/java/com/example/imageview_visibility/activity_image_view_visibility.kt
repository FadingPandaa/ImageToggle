package com.example.imageview_visibility

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ImageViewVisibilityActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var toggleButton: Button
    private var isImageVisible = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image_view_visibility)

        imageView = findViewById(R.id.imageView)
        toggleButton = findViewById(R.id.toggleButton)

        toggleButton.setOnClickListener {
            if (isImageVisible) {
                // Hide the image
                imageView.visibility = View.GONE
                toggleButton.text = "Show Pic"
                isImageVisible = false
            } else {
                // Show the image
                imageView.visibility = View.VISIBLE
                toggleButton.text = "Hide Pic"
                isImageVisible = true
            }
        }
    }
}