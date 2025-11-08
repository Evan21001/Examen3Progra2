package com.virtualmovierental.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val email: String,
    val password: String, // En producción, esto debería estar hasheado
    val fullName: String,
    val age: Int,
    val creditCardNumber: String,
    val photoUrl: String = "",
    val role: String = "Usuario"
)

