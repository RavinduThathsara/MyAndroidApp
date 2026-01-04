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

class HotelDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hotel_detail)

        // ✅ Retrieve Data from Intent
        val hotelName = intent.getStringExtra("HOTEL_NAME") ?: "Unknown Hotel"
        val hotelLocation = intent.getStringExtra("HOTEL_LOCATION") ?: "Location not available"
        val hotelCategory = intent.getStringExtra("HOTEL_CATEGORY") ?: "Category not found"
        val hotelImage = intent.getIntExtra("HOTEL_IMAGE", 0)
        val hotelPrice = intent.getDoubleExtra("HOTEL_PRICE", 0.0)
        val hotelRating = intent.getIntExtra("HOTEL_RATING", 4) // Default rating: 4

        // ✅ Debugging Logs (Check Intent Data)
        Log.d("HotelDetailActivity", "Received: $hotelName, $hotelLocation, $hotelCategory, $hotelImage, $hotelPrice, $hotelRating")

        // ✅ Set Data to Views (Ensure IDs match XML)
        findViewById<TextView>(R.id.hotelDetailText)?.text = hotelName
        findViewById<TextView>(R.id.hotelLocationText)?.text = "📍 $hotelLocation"
        findViewById<TextView>(R.id.hotelCategoryText)?.text = "🏨 $hotelCategory"
        findViewById<TextView>(R.id.hotelPriceText)?.text = "💰 LKR ${hotelPrice.toInt()} per night"
        findViewById<TextView>(R.id.hotelRatingText)?.text = "⭐ $hotelRating Stars"
        findViewById<TextView>(R.id.hotelDescriptionText)?.text =
            "Discover the finest hospitality at $hotelName. Whether you're seeking comfort, " +
                    "luxury, or adventure, this destination offers an unforgettable experience for all travelers."

        if (hotelImage != 0) {
            findViewById<ImageView>(R.id.hotelDetailImage)?.setImageResource(hotelImage)
        }

        // ✅ Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowDetail)?.setOnClickListener {
            finish()
        }

        // ✅ Navigation Click Listeners
        findViewById<ImageView>(R.id.iconBell)?.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSearch).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSettings)?.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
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

        findViewById<Button>(R.id.btnViewMore)?.setOnClickListener {
            startActivity(Intent(this, PaymentActivity::class.java))
        }

        findViewById<Button>(R.id.btnBookNow)?.setOnClickListener {
            startActivity(Intent(this, HotelActivity::class.java))
        }



        // ✅ Fix Edge-to-Edge Layout Issues
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
