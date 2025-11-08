package com.virtualmovierental.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RentalDao {
    @Query("SELECT * FROM rentals ORDER BY startDate DESC")
    fun getAllRentals(): Flow<List<RentalEntity>>

    @Query("SELECT * FROM rentals ORDER BY startDate DESC")
    suspend fun getAllRentalsSuspend(): List<RentalEntity>

    @Query("SELECT * FROM rentals WHERE userId = :userId ORDER BY startDate DESC")
    suspend fun getRentalsByUserId(userId: String): List<RentalEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRental(rental: RentalEntity): Long

    @Query("SELECT COUNT(*) FROM rentals")
    suspend fun getRentalCount(): Int
}

