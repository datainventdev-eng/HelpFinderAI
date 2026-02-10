package com.helpfinder.app.domain

data class Helper(
    val id: String,
    val name: String,
    val category: HelpCategory,
    val latitude: Double,
    val longitude: Double,
    val locationName: String,
    val rating: Double,
    val reviewCount: Int,
    val pricePerHour: Int,
    val photoResId: Int,
    val phone: String,
    val description: String,
    val availability: String
)
