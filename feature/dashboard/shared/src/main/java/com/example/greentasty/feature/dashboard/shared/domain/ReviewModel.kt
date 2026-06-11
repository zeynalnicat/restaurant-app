package com.example.greentasty.feature.dashboard.shared.domain

data class ReviewModel(

    val id: String,
    val reviewerName: String,
    val description: String,
    val reviewerImageUrl: String,
    val rating: Double,
    val date: String


) {
    companion object {
        val mock = ReviewModel(
            id = "1",
            reviewerName = "John Doe",
            reviewerImageUrl = "https://static.vecteezy.com/system/resources/thumbnails/005/346/410/small/close-up-portrait-of-smiling-handsome-young-caucasian-man-face-looking-at-camera-on-isolated-light-gray-studio-background-photo.jpg",
            description = "Absolutely loved this restaurant! The outdoor terrace was perfect for a relaxing evening, and the menu had so many fresh, healthy options. I’m vegetarian, and it’s great to see so many plant-based dishes with authentic Georgian flavors. Definitely coming back soon!",
            rating = 4.0,
            date = "12.12.2023"
        )

    }
}
