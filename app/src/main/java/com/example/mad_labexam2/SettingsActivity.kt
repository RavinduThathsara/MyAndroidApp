package com.example.mad_labexam2

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.SettingAdapter
import com.example.mad_labexam2.model.Setting

class SettingsActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Sample Settings Data
        val settingsList = listOf(
            Setting("Dark Mode", R.drawable.darkmode, true),
            Setting("Rate App", R.drawable.star, false),
            Setting("Share App", R.drawable.share, false),
            Setting("Privacy Policy", R.drawable.lock, false),
            Setting("Terms & Condition", R.drawable.file, false),
            Setting("Accept Cookies", R.drawable.cookie, false),
            Setting("Feedback", R.drawable.feedback, false),
            Setting("Logout", R.drawable.logout, false)
        )

        // Initialize RecyclerView for Settings
        val recyclerViewSettings: RecyclerView = findViewById(R.id.recyclerViewSettings)
        recyclerViewSettings.layoutManager = LinearLayoutManager(this)
        recyclerViewSettings.adapter = SettingAdapter(settingsList)

        // Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowSettings).setOnClickListener {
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
    }
}
