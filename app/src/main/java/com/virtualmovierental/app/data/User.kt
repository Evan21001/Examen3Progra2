package com.virtualmovierental.app.data

data class User(
    val id: String = "",
    val email: String = "",
    val fullName: String = "",
    val age: Int = 0,
    val creditCardNumber: String = "",
    val photoUrl: String = "",
    val role: String = "Usuario" // "Usuario" or "Administrador"
)

