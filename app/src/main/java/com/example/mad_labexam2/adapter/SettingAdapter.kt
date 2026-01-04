package com.example.mad_labexam2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Switch
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.R
import com.example.mad_labexam2.model.Setting

class SettingAdapter(private val settingsList: List<Setting>) :
    RecyclerView.Adapter<SettingAdapter.SettingViewHolder>() {

    class SettingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val settingIcon: ImageView = itemView.findViewById(R.id.settingIcon)
        val settingTitle: TextView = itemView.findViewById(R.id.settingTitle)
        val settingSwitch: Switch = itemView.findViewById(R.id.settingSwitch)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SettingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_setting, parent, false)
        return SettingViewHolder(view)
    }

    override fun onBindViewHolder(holder: SettingViewHolder, position: Int) {
        val setting = settingsList[position]

        holder.settingIcon.setImageResource(setting.iconResId)
        holder.settingTitle.text = setting.title

        if (setting.hasSwitch) {
            holder.settingSwitch.visibility = View.VISIBLE
        } else {
            holder.settingSwitch.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int {
        return settingsList.size
    }
}
