package com.virtualmovierental.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val genre: String,
    val year: Int,
    val imageUrl: String,
    val rating: Double
)

