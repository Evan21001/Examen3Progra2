package com.virtualmovierental.app.data

data class Movie(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val genre: String = "",
    val year: Int = 0,
    val imageUrl: String = "",
    val rating: Double = 0.0
)

