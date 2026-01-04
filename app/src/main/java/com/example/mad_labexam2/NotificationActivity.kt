package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.NotificationAdapter
import com.example.mad_labexam2.model.Notification

class NotificationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)

        // Sample Notifications
        val notificationList = listOf(
            Notification("Booking Discount", "You can have 50% discount today. Book now!", "10:50 AM", R.drawable.discount),
            Notification("New Location Added", "We've added a new location: Sigiriya Rock!", "09:30 AM", R.drawable.pindurangala),
            Notification("Ride Reminder", "Your taxi will arrive in 10 minutes.", "08:00 AM", R.drawable.prius),
            Notification("Exclusive Offer", "Get a free upgrade to premium rooms!", "Yesterday", R.drawable.queenshotel),
            Notification("Feedback Request", "Tell us about your experience with PearlTrails.", "2 days ago", R.drawable.logo)
        )

        // Setup RecyclerView
        val recyclerViewNotifications: RecyclerView = findViewById(R.id.recyclerViewNotifications)
        recyclerViewNotifications.layoutManager = LinearLayoutManager(this)
        recyclerViewNotifications.adapter = NotificationAdapter(notificationList)

        // Back Button Click Listener
        findViewById<ImageView>(R.id.backArrowNotifications).setOnClickListener {
            finish() // Navigate back
        }

        findViewById<ImageView>(R.id.iconSearch).setOnClickListener {
            startActivity(Intent(this, SearchIconActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconBell).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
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

        findViewById<ImageView>(R.id.userIcon).setOnClickListener {
            startActivity(Intent(this, UserProfileActivity::class.java))
        }
    }
}
