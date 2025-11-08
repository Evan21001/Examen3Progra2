package com.virtualmovierental.app.repository

import android.content.Context
import com.virtualmovierental.app.data.Rental
import com.virtualmovierental.app.data.local.AppDatabase
import com.virtualmovierental.app.data.local.RentalEntity
import java.util.Calendar
import java.util.Date

class RentalRepository(private val context: Context) {
    private val db = AppDatabase.getDatabase(context)
    private val rentalDao = db.rentalDao()

    suspend fun rentMovie(
        movieId: String,
        movieTitle: String,
        userId: String,
        userEmail: String,
        userName: String
    ): Result<String> {
        return try {
            val startDate = Date()
            val calendar = Calendar.getInstance()
            calendar.time = startDate
            calendar.add(Calendar.DAY_OF_MONTH, 7) // 7 days rental
            val endDate = calendar.time

            val rental = RentalEntity(
                movieId = movieId,
                movieTitle = movieTitle,
                userId = userId,
                userEmail = userEmail,
                userName = userName,
                startDate = startDate.time,
                endDate = endDate.time
            )

            val rentalId = rentalDao.insertRental(rental)
            Result.success(rentalId.toString())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getAllRentals(): List<Rental> {
        return try {
            val entities = rentalDao.getAllRentalsSuspend()
            entities.map { it.toRental() }
        } catch (e: Exception) {
            emptyList()
        }
    }
}

fun RentalEntity.toRental(): Rental {
    return Rental(
        id = this.id.toString(),
        movieId = this.movieId,
        movieTitle = this.movieTitle,
        userId = this.userId,
        userEmail = this.userEmail,
        userName = this.userName,
        startDate = Date(this.startDate),
        endDate = Date(this.endDate)
    )
}
