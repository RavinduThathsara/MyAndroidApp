package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.PlaceAdapter
import com.example.mad_labexam2.model.Place

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Back Button Navigation
        findViewById<ImageView>(R.id.backArrowMainPage).setOnClickListener {
            finish() // Navigates to the previous page
        }

        // 🔔 Navigate to Notifications
        findViewById<ImageView>(R.id.iconBell).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSearch).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        // ⚙️ Navigate to Settings
        findViewById<ImageView>(R.id.iconSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // 📌 Bottom Navigation Setup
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

        findViewById<Button>(R.id.btnPlanTrip).setOnClickListener {
            startActivity(Intent(this, LocationActivity::class.java))
        }

        // Sample Data for Places
        val placesList = listOf(
            Place("Rawana Waterfall", R.drawable.rawana),
            Place("Galle Face Beach", R.drawable.galleface),
        )

        // Sample Data for Hotels
        val hotelsList = listOf(
            Place("Shangri-La Colombo", R.drawable.shangrila),
            Place("Queens Hotel Kandy", R.drawable.queenshotel),
        )

        // Initialize RecyclerView for Places
        val recyclerViewPlaces: RecyclerView = findViewById(R.id.recyclerViewPlaces)
        recyclerViewPlaces.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerViewPlaces.adapter = PlaceAdapter(placesList) { place ->
            openDetailPage(place)
        }

        // Initialize RecyclerView for Hotels
        val recyclerViewHotels: RecyclerView = findViewById(R.id.recyclerViewHotels)
        recyclerViewHotels.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerViewHotels.adapter = PlaceAdapter(hotelsList) { place ->
            openDetailPage(place)
        }
    }

    // Function to open DetailActivity when an item is clicked
    private fun openDetailPage(place: Place) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("PLACE_NAME", place.name)
            putExtra("PLACE_IMAGE", place.imageResId)
        }
        startActivity(intent)
    }
}
