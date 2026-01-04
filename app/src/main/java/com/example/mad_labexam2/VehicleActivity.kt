package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.VehicleAdapter
import com.example.mad_labexam2.model.Vehicle
import android.widget.ImageView

class VehicleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicle)

        // Sample Data for Vehicles
        val vehicleList = listOf(
            Vehicle("Toyota Prius", "Car", R.drawable.priuss, "Rs. 1000 per hour", 4, "With Driver", 5),
            Vehicle("Nissan Caravan", "Van", R.drawable.caravan, "Rs. 2000 per hour", 12, "Without Driver", 4),
            Vehicle("Suzuki Alto", "Car", R.drawable.alto, "Rs. 800 per hour", 4, "With Driver", 5),
            Vehicle("Honda Dio", "Bike", R.drawable.dio, "Rs. 500 per hour", 2, "Without Driver", 4),
            Vehicle("Toyota Coaster", "Bus", R.drawable.coaster, "Rs. 5000 per hour", 30, "With Driver", 5)
        )

        // Initialize RecyclerView for Vehicles
        val recyclerViewVehicles: RecyclerView = findViewById(R.id.recyclerViewVehicles)
        recyclerViewVehicles.layoutManager = LinearLayoutManager(this)
        recyclerViewVehicles.adapter = VehicleAdapter(vehicleList) { vehicle ->
            openVehicleDetail(vehicle)
        }


        // Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowVehiclePage).setOnClickListener {
            finish() // Navigate to the previous page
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

        // Bottom Navigation Click Listeners
        findViewById<ImageView>(R.id.homeIcon).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        findViewById<ImageView>(R.id.hotelIcon).setOnClickListener {
            startActivity(Intent(this, HotelActivity::class.java))
        }

        findViewById<ImageView>(R.id.locationIcon).setOnClickListener {
            startActivity(Intent(this, LocationActivity::class.java))
        }

        findViewById<ImageView>(R.id.userIcon).setOnClickListener {
            startActivity(Intent(this, UserProfileActivity::class.java))
        }

    }

    private fun openVehicleDetail(vehicle: Vehicle) {
        val intent = Intent(this, VehicleDetailsActivity::class.java).apply {
            putExtra("VEHICLE_NAME", vehicle.name)
            putExtra("VEHICLE_TYPE", vehicle.type)
            putExtra("VEHICLE_IMAGE", vehicle.imageResId)
            putExtra("VEHICLE_PRICE", vehicle.price)
            putExtra("VEHICLE_CAPACITY", vehicle.capacity)
            putExtra("VEHICLE_DRIVER_OPTION", vehicle.driverOption)
            putExtra("VEHICLE_RATING", vehicle.rating)
        }
        startActivity(intent)
    }
}
