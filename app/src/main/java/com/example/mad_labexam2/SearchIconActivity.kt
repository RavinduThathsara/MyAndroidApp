package com.example.mad_labexam2

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.adapter.SearchAdapter
import com.example.mad_labexam2.model.SearchItem

class SearchIconActivity : AppCompatActivity() {

    private lateinit var searchAdapter: SearchAdapter
    private lateinit var searchInput: EditText
    private lateinit var recyclerViewSearchResults: RecyclerView
    private lateinit var noResultsText: TextView

    // Sample Data (Hotels, Vehicles, Places)
    private val searchItems = listOf(
        SearchItem("Shangri-La", "Luxury Hotel", "Colombo", R.drawable.shangrila),
        SearchItem("Queens Hotel", "Luxury Hotel", "Kandy", R.drawable.queenshotel),
        SearchItem("Jet Wings", "Guest House", "Ella", R.drawable.jetwings),
        SearchItem("Rawana Waterfalls", "Nature Spot", "Ella", R.drawable.rawana),
        SearchItem("Galle Face Beach", "Beach", "Colombo", R.drawable.galleface),
        SearchItem("Toyota Prius", "Vehicle Rental", "Colombo", R.drawable.car),
        SearchItem("Honda DIO", "Vehicle Rental", "Ella", R.drawable.dio)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_icon)

        searchInput = findViewById(R.id.searchInput)
        recyclerViewSearchResults = findViewById(R.id.recyclerViewSearchResults)
        noResultsText = findViewById(R.id.noResultsText)

        recyclerViewSearchResults.layoutManager = LinearLayoutManager(this)
        searchAdapter = SearchAdapter(searchItems)
        recyclerViewSearchResults.adapter = searchAdapter

        // 🔎 Handle Search Input
        searchInput.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterResults(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // ⬅️ Back Button Click Listener
        findViewById<ImageView>(R.id.backArrow).setOnClickListener {
            finish()
        }

        findViewById<ImageView>(R.id.iconBell).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<ImageView>(R.id.iconSettings).setOnClickListener {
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
    }

    private fun filterResults(query: String) {
        val filteredList = searchItems.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.category.contains(query, ignoreCase = true) ||
                    it.location.contains(query, ignoreCase = true)
        }

        if (filteredList.isEmpty()) {
            noResultsText.visibility = TextView.VISIBLE
            recyclerViewSearchResults.visibility = RecyclerView.GONE
        } else {
            noResultsText.visibility = TextView.GONE
            recyclerViewSearchResults.visibility = RecyclerView.VISIBLE
            searchAdapter.updateSearchList(filteredList)
        }
    }
}
