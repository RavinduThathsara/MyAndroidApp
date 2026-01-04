package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.HistoryAdapter
import com.example.mad_labexam2.model.History

class UserProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_profile)

        // Sample History Data
        val historyList = listOf(
            History("Honda Dio", R.drawable.dio, "2025.01.02", "10.50 AM"),
            History("Shangri La", R.drawable.shangrila, "2025.01.10", "12.30 PM"),
            History("Jet Wings", R.drawable.jetwings, "2025.01.15", "08.15 AM")
        )

        // Initialize RecyclerView
        val recyclerViewHistory: RecyclerView = findViewById(R.id.recyclerViewHistory)
        recyclerViewHistory.layoutManager = LinearLayoutManager(this)
        recyclerViewHistory.adapter = HistoryAdapter(historyList)

        // Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowProfile).setOnClickListener {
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

        findViewById<ImageView>(R.id.carIcon).setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }
    }
}
