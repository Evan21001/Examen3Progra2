package com.virtualmovierental.app.data

import java.util.Date

data class Rental(
    val id: String = "",
    val movieId: String = "",
    val movieTitle: String = "",
    val userId: String = "",
    val userEmail: String = "",
    val userName: String = "",
    val startDate: Date = Date(),
    val endDate: Date = Date()
)

