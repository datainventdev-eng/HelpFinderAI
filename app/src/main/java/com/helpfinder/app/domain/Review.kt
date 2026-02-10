package com.helpfinder.app.domain

data class Review(
    val id: String,
    val helperId: String,
    val name: String,
    val rating: Double,
    val comment: String,
    val date: String
)
