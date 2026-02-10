package com.helpfinder.app.domain

enum class HelpCategory(val label: String) {
    Medical("Medical"),
    CarHelp("Car Help"),
    Electrician("Electrical"),
    Plumber("Plumbing"),
    Delivery("Delivery"),
    Tutoring("Tutoring"),
    Emergency("Emergency"),
    Cleaning("Cleaning"),
    Carpentry("Carpentry"),
    Painting("Painting"),
    Moving("Moving"),
    Gardening("Gardening"),
    TechSupport("Tech Support"),
    General("All");

    companion object {
        fun fromLabel(label: String): HelpCategory {
            return entries.firstOrNull { it.label == label } ?: General
        }
    }
}
