package com.example.mad_labexam2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.R
import com.example.mad_labexam2.model.Vehicle

class VehicleAdapter(
    private val vehicleList: List<Vehicle>,
    private val onItemClick: (Vehicle) -> Unit
) : RecyclerView.Adapter<VehicleAdapter.VehicleViewHolder>() {

    class VehicleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val vehicleImage: ImageView = itemView.findViewById(R.id.vehicleImage)
        val vehicleName: TextView = itemView.findViewById(R.id.vehicleNameDetail)
        val vehicleType: TextView = itemView.findViewById(R.id.vehicleType)
        val vehiclePrice: TextView = itemView.findViewById(R.id.vehiclePrice)
        val vehicleCapacity: TextView = itemView.findViewById(R.id.vehicleCapacity)
        val vehicleDriver: TextView = itemView.findViewById(R.id.vehicleDriverDetail)
        val vehicleRating: TextView = itemView.findViewById(R.id.vehicleRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VehicleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vehicle, parent, false)
        return VehicleViewHolder(view)
    }

    override fun onBindViewHolder(holder: VehicleViewHolder, position: Int) {
        val vehicle = vehicleList[position]

        holder.vehicleImage.setImageResource(vehicle.imageResId)
        holder.vehicleName.text = vehicle.name
        holder.vehicleType.text = vehicle.type
        holder.vehiclePrice.text = vehicle.price
        holder.vehicleCapacity.text = "Capacity: ${vehicle.capacity} People"
        holder.vehicleDriver.text = vehicle.driverOption
        holder.vehicleRating.text = "⭐".repeat(vehicle.rating)

        // ✅ Set item click listener
        holder.itemView.setOnClickListener {
            onItemClick(vehicle)
        }
    }

    override fun getItemCount(): Int = vehicleList.size
}
