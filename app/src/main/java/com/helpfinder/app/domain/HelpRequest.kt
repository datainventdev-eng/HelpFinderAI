package com.helpfinder.app.domain

data class HelpRequest(
    val id: String,
    val category: HelpCategory,
    val description: String,
    val phone: String?
)
