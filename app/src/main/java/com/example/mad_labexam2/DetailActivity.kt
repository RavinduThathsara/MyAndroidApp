package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 🔹 Get data from Intent
        val placeName = intent.getStringExtra("PLACE_NAME")
        val placeImage = intent.getIntExtra("PLACE_IMAGE", 0)

        // 🔹 Set data to views
        findViewById<TextView>(R.id.detailText).text = placeName
        findViewById<ImageView>(R.id.detailImage).setImageResource(placeImage)

        // 🔙 Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowDetail).setOnClickListener {
            finish()
        }

        findViewById<ImageView>(R.id.iconSearch).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        // 🔔 Navigate to Notifications
        findViewById<ImageView>(R.id.iconBell).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        // ⚙️ Navigate to Settings
        findViewById<ImageView>(R.id.iconSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // 📌 Bottom Navigation Setup
        findViewById<ImageView>(R.id.homeIcon).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        findViewById<ImageView>(R.id.hotelIcon).setOnClickListener {
            startActivity(Intent(this, HotelActivity::class.java))
        }

        findViewById<ImageView>(R.id.locationIcon).setOnClickListener {
            startActivity(Intent(this, LocationActivity::class.java))
        }

        findViewById<ImageView>(R.id.carIcon).setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }

        findViewById<ImageView>(R.id.userIcon).setOnClickListener {
            startActivity(Intent(this, UserProfileActivity::class.java))
        }
    }
}
