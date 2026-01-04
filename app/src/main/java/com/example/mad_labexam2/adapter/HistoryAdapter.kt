package com.example.mad_labexam2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.R
import com.example.mad_labexam2.model.History

class HistoryAdapter(private val historyList: List<History>) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val vehicleImage: ImageView = itemView.findViewById(R.id.vehicleImage)
        val vehicleName: TextView = itemView.findViewById(R.id.vehicleNameDetail)
        val travelDate: TextView = itemView.findViewById(R.id.travelDate)
        val travelTime: TextView = itemView.findViewById(R.id.travelTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val history = historyList[position]

        holder.vehicleImage.setImageResource(history.vehicleImage)
        holder.vehicleName.text = history.vehicleName
        holder.travelDate.text = history.travelDate
        holder.travelTime.text = history.travelTime
    }

    override fun getItemCount(): Int {
        return historyList.size
    }
}
