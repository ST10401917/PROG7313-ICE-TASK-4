package com.example.natureexplorerpro

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val image = findViewById<ImageView>(R.id.detailsImage)
        val title = findViewById<TextView>(R.id.detailsTitle)
        val desc = findViewById<TextView>(R.id.detailsDescription)

        title.text = intent.getStringExtra("title")
        desc.text = intent.getStringExtra("description")
        image.setImageResource(intent.getIntExtra("image", 0))
    }
}