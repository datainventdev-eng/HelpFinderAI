package com.helpfinder.app.data

import com.helpfinder.app.domain.HelpCategory
import com.helpfinder.app.domain.Helper
import com.helpfinder.app.domain.Review

class FakeRepository {
    fun getHelpers(): List<Helper> {
        return listOf(
            Helper(
                id = "1",
                name = "CityCare Clinic",
                category = HelpCategory.Medical,
                latitude = 40.7128,
                longitude = -74.0060,
                locationName = "Manhattan, NY",
                rating = 4.7,
                reviewCount = 156,
                pricePerHour = 45,
                photoResId = com.helpfinder.app.R.drawable.avatar_male_1,
                phone = "+1-212-555-0101",
                description = "Walk-in clinic for urgent medical needs.",
                availability = "Open 24/7"
            ),
            Helper(
                id = "2",
                name = "Rapid Tow & Fix",
                category = HelpCategory.CarHelp,
                latitude = 40.7306,
                longitude = -73.9352,
                locationName = "Queens, NY",
                rating = 4.5,
                reviewCount = 98,
                pricePerHour = 40,
                photoResId = com.helpfinder.app.R.drawable.avatar_male_2,
                phone = "+1-212-555-0102",
                description = "Roadside assistance and quick repairs.",
                availability = "Daily 6am - 11pm"
            ),
            Helper(
                id = "3",
                name = "Bright Spark Electric",
                category = HelpCategory.Electrician,
                latitude = 40.7060,
                longitude = -74.0086,
                locationName = "Brooklyn, NY",
                rating = 4.8,
                reviewCount = 203,
                pricePerHour = 55,
                photoResId = com.helpfinder.app.R.drawable.avatar_female_1,
                phone = "+1-212-555-0103",
                description = "Licensed electricians for home and office.",
                availability = "Mon-Sat 8am - 8pm"
            ),
            Helper(
                id = "4",
                name = "PipeRight Plumbing",
                category = HelpCategory.Plumber,
                latitude = 40.7411,
                longitude = -73.9897,
                locationName = "Manhattan, NY",
                rating = 4.6,
                reviewCount = 122,
                pricePerHour = 50,
                photoResId = com.helpfinder.app.R.drawable.avatar_male_3,
                phone = "+1-212-555-0104",
                description = "Emergency plumbing and leak repairs.",
                availability = "24/7 emergency service"
            ),
            Helper(
                id = "5",
                name = "QuickDrop Delivery",
                category = HelpCategory.Delivery,
                latitude = 40.7527,
                longitude = -73.9772,
                locationName = "Midtown, NY",
                rating = 4.4,
                reviewCount = 89,
                pricePerHour = 30,
                photoResId = com.helpfinder.app.R.drawable.avatar_female_2,
                phone = "+1-212-555-0105",
                description = "Same-day local deliveries.",
                availability = "Daily 9am - 9pm"
            ),
            Helper(
                id = "6",
                name = "TutorHive",
                category = HelpCategory.Tutoring,
                latitude = 40.7282,
                longitude = -73.7949,
                locationName = "Queens, NY",
                rating = 4.9,
                reviewCount = 211,
                pricePerHour = 60,
                photoResId = com.helpfinder.app.R.drawable.avatar_female_3,
                phone = "+1-212-555-0106",
                description = "Math, science, and language tutors.",
                availability = "By appointment"
            ),
            Helper(
                id = "7",
                name = "SafeRoute Emergency",
                category = HelpCategory.Emergency,
                latitude = 40.7580,
                longitude = -73.9855,
                locationName = "Manhattan, NY",
                rating = 4.3,
                reviewCount = 74,
                pricePerHour = 80,
                photoResId = com.helpfinder.app.R.drawable.avatar_male_4,
                phone = "+1-212-555-0107",
                description = "Emergency response coordination.",
                availability = "24/7"
            ),
            Helper(
                id = "8",
                name = "Neighborhood Fixer",
                category = HelpCategory.General,
                latitude = 40.7099,
                longitude = -73.9622,
                locationName = "Brooklyn, NY",
                rating = 4.2,
                reviewCount = 67,
                pricePerHour = 35,
                photoResId = com.helpfinder.app.R.drawable.avatar_female_4,
                phone = "+1-212-555-0108",
                description = "General handyman and support.",
                availability = "Mon-Fri 9am - 6pm"
            )
        )
    }

    fun getReviews(): List<Review> {
        return listOf(
            Review(
                id = "r1",
                helperId = "1",
                name = "Alex P.",
                rating = 4.9,
                comment = "Fast service and very professional. Highly recommend.",
                date = "Jan 12, 2026"
            ),
            Review(
                id = "r2",
                helperId = "1",
                name = "Mina R.",
                rating = 4.7,
                comment = "Clean clinic and friendly staff. Quick check-in.",
                date = "Feb 2, 2026"
            ),
            Review(
                id = "r3",
                helperId = "2",
                name = "Jordan K.",
                rating = 4.6,
                comment = "Arrived in 20 minutes and got me back on the road.",
                date = "Jan 27, 2026"
            ),
            Review(
                id = "r4",
                helperId = "3",
                name = "Sam L.",
                rating = 5.0,
                comment = "Fixed the issue on the first visit. Great communication.",
                date = "Feb 5, 2026"
            ),
            Review(
                id = "r5",
                helperId = "4",
                name = "Priya S.",
                rating = 4.8,
                comment = "Emergency response was quick and effective.",
                date = "Jan 19, 2026"
            ),
            Review(
                id = "r6",
                helperId = "5",
                name = "Chris T.",
                rating = 4.4,
                comment = "Delivery arrived on time. Smooth pickup and dropoff.",
                date = "Feb 1, 2026"
            )
            ,
            Review(
                id = "r7",
                helperId = "6",
                name = "Noah B.",
                rating = 5.0,
                comment = "Great tutor, very patient and clear explanations.",
                date = "Feb 4, 2026"
            ),
            Review(
                id = "r8",
                helperId = "7",
                name = "Isabella M.",
                rating = 4.3,
                comment = "Helpful guidance during an emergency situation.",
                date = "Jan 29, 2026"
            ),
            Review(
                id = "r9",
                helperId = "8",
                name = "Ethan W.",
                rating = 4.2,
                comment = "Reliable and friendly. Got the job done.",
                date = "Feb 6, 2026"
            )
        )
    }
}
