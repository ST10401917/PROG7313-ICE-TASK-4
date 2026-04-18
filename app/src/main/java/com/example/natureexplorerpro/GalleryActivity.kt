package com.example.natureexplorerpro

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val data = listOf(
            NatureItem("Forest", "Green forest", R.drawable.nature),
            NatureItem("Mountain", "High mountain", R.drawable.nature)
        )

        val adapter = NatureAdapter(data) { item ->
            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra("title", item.title)
            intent.putExtra("description", item.description)
            intent.putExtra("image", item.image)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}