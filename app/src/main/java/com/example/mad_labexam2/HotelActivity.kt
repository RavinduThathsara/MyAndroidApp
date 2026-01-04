package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.HotelAdapter
import com.example.mad_labexam2.model.Hotel

class HotelActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hotel)

        // ✅ Fixed: Included 'rating' parameter
        val hotelsList = listOf(
            Hotel("Shangri-La", "Colombo", "Luxury Hotel", R.drawable.shangrila, 10000.00, 5),
            Hotel("Queens Hotel", "Kandy", "Luxury Hotel", R.drawable.queenshotel, 10000.00, 5),
            Hotel("Jet Wings", "Ella", "Normal Guest House", R.drawable.jetwings, 1000.00, 4)
        )

        // Initialize RecyclerView for Hotels
        val recyclerViewHotels: RecyclerView = findViewById(R.id.recyclerViewHotels)
        recyclerViewHotels.layoutManager = LinearLayoutManager(this)
        recyclerViewHotels.adapter = HotelAdapter(hotelsList) { hotel ->
            openHotelDetail(hotel)
        }

        // 🔙 Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowHotelPage).setOnClickListener {
            finish() // Navigate to the previous page
        }

        // 🔔 Navigate to NotificationActivity
        findViewById<ImageView>(R.id.iconBell).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSearch).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        // ⚙️ Navigate to SettingsActivity
        findViewById<ImageView>(R.id.iconSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // 📌 Bottom Navigation Click Listeners
        findViewById<ImageView>(R.id.homeIcon).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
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

    // ✅ Fixed: Corrected 'category' and added missing rating
    private fun openHotelDetail(hotel: Hotel) {
        val intent = Intent(this, HotelDetailActivity::class.java).apply {
            putExtra("HOTEL_NAME", hotel.name)
            putExtra("HOTEL_LOCATION", hotel.location)
            putExtra("HOTEL_CATEGORY", hotel.category) // ✅ Fixed: Using 'category' instead of 'type'
            putExtra("HOTEL_IMAGE", hotel.imageResId)
            putExtra("HOTEL_PRICE", hotel.price)
            putExtra("HOTEL_RATING", hotel.rating) // ✅ Included missing rating
        }
        startActivity(intent)
    }
}
