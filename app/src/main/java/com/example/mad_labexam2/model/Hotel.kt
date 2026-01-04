package com.example.mad_labexam2.model

data class Hotel(
    val name: String,
    val location: String,
    val category: String,
    val imageResId: Int,  // Image Resource ID
    val price: Double,    // Price should be a Double
    val rating: Int       // Rating should be an Integer (1 to 5)
)

