package com.example.mad_labexam2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.R
import com.example.mad_labexam2.model.Hotel
import java.text.NumberFormat
import java.util.Locale

class HotelAdapter(private val hotelList: List<Hotel>, private val onItemClick: (Hotel) -> Unit) :
    RecyclerView.Adapter<HotelAdapter.HotelViewHolder>() {

    class HotelViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val hotelImage: ImageView = itemView.findViewById(R.id.hotelImage)
        val hotelName: TextView = itemView.findViewById(R.id.hotelName)
        val hotelLocation: TextView = itemView.findViewById(R.id.hotelLocation)
        val hotelCategory: TextView = itemView.findViewById(R.id.hotelCategory)
        val hotelRating: TextView = itemView.findViewById(R.id.hotelRating)
        val hotelPrice: TextView = itemView.findViewById(R.id.hotelPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hotel, parent, false)
        return HotelViewHolder(view)
    }

    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        val hotel = hotelList[position]

        holder.hotelImage.setImageResource(hotel.imageResId)
        holder.hotelName.text = hotel.name
        holder.hotelLocation.text = hotel.location
        holder.hotelCategory.text = hotel.category

        // Ensure rating is between 1-5
        val ratingStars = "⭐".repeat(hotel.rating.coerceIn(1, 5))
        holder.hotelRating.text = ratingStars

        // Format price with currency
        val formattedPrice = NumberFormat.getNumberInstance(Locale("en", "LK")).format(hotel.price)
        holder.hotelPrice.text = "Rs. $formattedPrice"

        // Handle item click
        holder.itemView.setOnClickListener { onItemClick(hotel) }
    }

    override fun getItemCount(): Int {
        return hotelList.size
    }
}
