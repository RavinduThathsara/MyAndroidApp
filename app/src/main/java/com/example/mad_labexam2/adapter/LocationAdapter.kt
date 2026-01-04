package com.example.mad_labexam2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.R
import com.example.mad_labexam2.model.Location

class LocationAdapter(private val locationList: List<Location>, private val onItemClick: (Location) -> Unit) :
    RecyclerView.Adapter<LocationAdapter.LocationViewHolder>() {

    class LocationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val locationImage: ImageView = itemView.findViewById(R.id.locationImage)
        val locationName: TextView = itemView.findViewById(R.id.locationName)
        val locationCity: TextView = itemView.findViewById(R.id.locationCity)
        val locationCategory: TextView = itemView.findViewById(R.id.locationType)
        val locationOpenTime: TextView = itemView.findViewById(R.id.locationTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_location, parent, false)
        return LocationViewHolder(view)
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {
        val location = locationList[position]

        holder.locationImage.setImageResource(location.imageResId)
        holder.locationName.text = location.name
        holder.locationCity.text = location.city
        holder.locationCategory.text = location.category
        holder.locationOpenTime.text = location.openTime

        // Handle item click
        holder.itemView.setOnClickListener { onItemClick(location) }
    }

    override fun getItemCount(): Int {
        return locationList.size
    }
}
