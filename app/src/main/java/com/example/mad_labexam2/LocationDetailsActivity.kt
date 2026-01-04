package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LocationDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location_details)

        // ✅ Get Data from Intent (Ensure Keys Match)
        val locationName = intent.getStringExtra("LOCATION_NAME") ?: "Unknown Location"
        val locationCity = intent.getStringExtra("LOCATION_CITY") ?: "City not available"
        val locationCategory = intent.getStringExtra("LOCATION_CATEGORY") ?: "Category not found"
        val locationImage = intent.getIntExtra("LOCATION_IMAGE", 0)
        val locationOpenTime = intent.getStringExtra("LOCATION_OPEN_TIME") ?: "Opening hours not available"

        // ✅ Debugging Logs (Check if Intent Data is Received)
        Log.d("LocationDetailsActivity", "Received: $locationName, $locationCity, $locationCategory, $locationImage, $locationOpenTime")

        // ✅ Set Data to Views (Ensure IDs match XML)
        findViewById<TextView>(R.id.locationName)?.text = locationName
        findViewById<TextView>(R.id.locationDetails)?.text = """
            🌍 Location: $locationCity
            🏞 Category: $locationCategory
            ⏰ Open Time: $locationOpenTime
        """.trimIndent()

        if (locationImage != 0) {
            findViewById<ImageView>(R.id.locationImage)?.setImageResource(locationImage)
        }

        // ✅ Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowDetail)?.setOnClickListener {
            finish()
        }

        // ✅ Navigation Click Listeners
        findViewById<ImageView>(R.id.iconBell)?.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSettings)?.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSearch).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        findViewById<ImageView>(R.id.homeIcon)?.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        findViewById<ImageView>(R.id.hotelIcon)?.setOnClickListener {
            startActivity(Intent(this, HotelActivity::class.java))
        }

        findViewById<ImageView>(R.id.locationIcon)?.setOnClickListener {
            startActivity(Intent(this, LocationActivity::class.java))
        }

        findViewById<ImageView>(R.id.carIcon)?.setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }

        findViewById<ImageView>(R.id.userIcon)?.setOnClickListener {
            startActivity(Intent(this, UserProfileActivity::class.java))
        }

        findViewById<Button>(R.id.btnBookNow)?.setOnClickListener {
            startActivity(Intent(this, HotelActivity::class.java))
        }

        findViewById<Button>(R.id.btnViewMore)?.setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }

        // ✅ Fix Edge-to-Edge Layout Issues
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
