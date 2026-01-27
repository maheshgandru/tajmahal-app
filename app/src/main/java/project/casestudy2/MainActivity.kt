package com.project.casestudy2

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Linkify for Wikipedia link
        val wikipediaLink = findViewById<TextView>(R.id.wikipedia_link)
        wikipediaLink.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://en.wikipedia.org/wiki/Taj_Mahal"))
            startActivity(intent)
        }

        // Linkify for Tourism link
        val tourismLink = findViewById<TextView>(R.id.tourism_link)
        tourismLink.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.tajmahal.gov.in"))
            startActivity(intent)
        }

        // Button for location
        val locationButton = findViewById<Button>(R.id.location_button)
        locationButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:27.1751,78.0421"))
            startActivity(intent)
        }
    }
}