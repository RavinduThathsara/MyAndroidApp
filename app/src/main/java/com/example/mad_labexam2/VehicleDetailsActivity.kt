package com.example.mad_labexam2

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class VehicleDetailsActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicle_details)

        // ✅ Set Edge-to-Edge Padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ✅ Get Data from Intent
        val name = intent.getStringExtra("VEHICLE_NAME") ?: "Unknown Vehicle"
        val type = intent.getStringExtra("VEHICLE_TYPE") ?: "N/A"
        val price = intent.getStringExtra("VEHICLE_PRICE") ?: "N/A"
        val capacity = intent.getIntExtra("VEHICLE_CAPACITY", 0)
        val driverOption = intent.getStringExtra("VEHICLE_DRIVER_OPTION") ?: "N/A"
        val rating = intent.getIntExtra("VEHICLE_RATING", 0)
        val imageResId = intent.getIntExtra("VEHICLE_IMAGE", 0)

        // ✅ Bind Data to Views
        findViewById<TextView>(R.id.vehicleNameDetail).text = name
        findViewById<TextView>(R.id.vehicleType).text = "Type: $type"
        findViewById<TextView>(R.id.vehiclePrice).text = price
        findViewById<TextView>(R.id.vehicleCapacity).text = "Capacity: $capacity People"
        findViewById<TextView>(R.id.vehicleDriverDetail).text = "Driver Option: $driverOption"
        findViewById<TextView>(R.id.vehicleRating).text = "Rating: ${"⭐".repeat(rating)}"
        findViewById<ImageView>(R.id.vehicleImage).setImageResource(imageResId)

        // ✅ Navigation Buttons (To be implemented later)
//        findViewById<Button>(R.id.btnBookNow).setOnClickListener {
//            // TODO: Add booking functionality
//        }
//
//        findViewById<Button>(R.id.btnViewMore).setOnClickListener {
//            // TODO: Add view more functionality
//        }

        // ✅ Back Button
        findViewById<ImageView>(R.id.backArrowDetail).setOnClickListener {
            finish()
        }


        findViewById<ImageView>(R.id.iconSearch).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconBell).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<Button>(R.id.btnBookNow)?.setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }

        findViewById<Button>(R.id.btnViewMore)?.setOnClickListener {
            startActivity(Intent(this, PaymentActivity::class.java))
        }

        // ✅ Bottom Navigation Click Listeners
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
