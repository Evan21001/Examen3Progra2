package com.virtualmovierental.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rentals")
data class RentalEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val movieId: String,
    val movieTitle: String,
    val userId: String,
    val userEmail: String,
    val userName: String,
    val startDate: Long, // Timestamp
    val endDate: Long // Timestamp
)

