package com.example.mad_labexam2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mad_labexam2.R
import com.example.mad_labexam2.model.SearchItem

class SearchAdapter(private var searchList: List<SearchItem>) :
    RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    class SearchViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemImage: ImageView = itemView.findViewById(R.id.itemImage)
        val itemName: TextView = itemView.findViewById(R.id.itemName)
        val itemCategory: TextView = itemView.findViewById(R.id.itemCategory)
        val itemLocation: TextView = itemView.findViewById(R.id.itemLocation)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_search_result, parent, false)
        return SearchViewHolder(view)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        val searchItem = searchList[position]

        holder.itemImage.setImageResource(searchItem.imageResId)
        holder.itemName.text = searchItem.name
        holder.itemCategory.text = "Category: ${searchItem.category}"
        holder.itemLocation.text = "Location: ${searchItem.location}"
    }

    override fun getItemCount(): Int {
        return searchList.size
    }

    fun updateSearchList(newList: List<SearchItem>) {
        searchList = newList
        notifyDataSetChanged()
    }
}
