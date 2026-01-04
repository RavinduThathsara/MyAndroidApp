package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.LocationAdapter
import com.example.mad_labexam2.model.Location

class LocationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        // ✅ Sample Data for Locations
        val locationList = listOf(
            Location("Rawana Waterfalls", "Ella, Badulla", "Adventure", R.drawable.rawana, "Open 24*7"),
            Location("Galle Face Beach", "Colombo", "Adventure", R.drawable.galleface, "Open 24*7"),
            Location("Hanthana Mountain", "Peradeniya, Kandy", "Adventure", R.drawable.hanthana, "Open 8.00am - 5.00pm"),
            Location("Pidurangala Rock", "Sigiriya", "Hiking", R.drawable.pindurangala, "Open 6.00am - 6.00pm"),
            Location("Nine Arches Bridge", "Ella", "Sightseeing", R.drawable.ninearch, "Open 24*7")
        )

        // 🔹 Initialize RecyclerView for Locations
        val recyclerViewLocations: RecyclerView = findViewById(R.id.recyclerViewLocations)
        recyclerViewLocations.layoutManager = LinearLayoutManager(this)
        recyclerViewLocations.adapter = LocationAdapter(locationList) { location ->
            openLocationDetail(location)
        }

        // 🔙 Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowPlaces).setOnClickListener {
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

        findViewById<ImageView>(R.id.hotelIcon).setOnClickListener {
            startActivity(Intent(this, HotelActivity::class.java))
        }

        findViewById<ImageView>(R.id.carIcon).setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }

        findViewById<ImageView>(R.id.userIcon).setOnClickListener {
            startActivity(Intent(this, UserProfileActivity::class.java))
        }
    }

    // ✅ Function to open Location detail page
    private fun openLocationDetail(location: Location) {
        val intent = Intent(this, LocationDetailsActivity::class.java).apply {
            putExtra("LOCATION_NAME", location.name)
            putExtra("LOCATION_CITY", location.city)
            putExtra("LOCATION_CATEGORY", location.category)
            putExtra("LOCATION_IMAGE", location.imageResId)
            putExtra("LOCATION_OPEN_TIME", location.openTime)
        }
        startActivity(intent)
    }
}
