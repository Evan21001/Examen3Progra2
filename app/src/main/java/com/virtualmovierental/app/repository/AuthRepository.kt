package com.virtualmovierental.app.repository

import android.content.Context
import android.content.SharedPreferences
import com.virtualmovierental.app.data.User
import com.virtualmovierental.app.data.local.AppDatabase
import com.virtualmovierental.app.data.local.UserEntity
import java.util.UUID

class AuthRepository(private val context: Context) {
    private val db = AppDatabase.getDatabase(context)
    private val userDao = db.userDao()
    
    private val prefs: SharedPreferences = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
    
    private fun getCurrentUserIdFromPrefs(): String? {
        return prefs.getString("current_user_id", null)
    }
    
    private fun setCurrentUserId(userId: String?) {
        prefs.edit().putString("current_user_id", userId).apply()
    }

    suspend fun login(email: String, password: String): Result<String> {
        return try {
            val userEntity = userDao.getUserByEmailAndPassword(email, password)
            if (userEntity != null) {
                setCurrentUserId(userEntity.id)
                Result.success(userEntity.id)
            } else {
                Result.failure(Exception("Credenciales inválidas"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(
        email: String,
        password: String,
        fullName: String,
        age: Int,
        creditCardNumber: String
    ): Result<String> {
        return try {
            // Verificar si el email ya existe
            val existingUser = userDao.getUserByEmail(email)
            if (existingUser != null) {
                return Result.failure(Exception("El correo electrónico ya está registrado"))
            }
            
            val userId = UUID.randomUUID().toString()
            // Si el email es el del administrador, asignar rol de Administrador
            val role = if (email == "evan.duarte.admin@example.com") {
                "Administrador"
            } else {
                "Usuario"
            }
            
            val userEntity = UserEntity(
                id = userId,
                email = email,
                password = password, // En producción, esto debería estar hasheado
                fullName = fullName,
                age = age,
                creditCardNumber = creditCardNumber,
                role = role
            )
            
            userDao.insertUser(userEntity)
            setCurrentUserId(userId)
            Result.success(userId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getCurrentUser(): User? {
        val userId = getCurrentUserIdFromPrefs() ?: return null
        return try {
            val userEntity = userDao.getUserById(userId)
            userEntity?.toUser()
        } catch (e: Exception) {
            null
        }
    }

    suspend fun updateUserRole(userId: String, newRole: String): Result<Unit> {
        return try {
            val userEntity = userDao.getUserById(userId)
            if (userEntity != null) {
                val updatedUser = userEntity.copy(role = newRole)
                userDao.updateUser(updatedUser)
                Result.success(Unit)
            } else {
                Result.failure(Exception("Usuario no encontrado"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateUserRoleByEmail(email: String, newRole: String): Result<Unit> {
        return try {
            val userEntity = userDao.getUserByEmail(email)
            if (userEntity != null) {
                val updatedUser = userEntity.copy(role = newRole)
                userDao.updateUser(updatedUser)
                Result.success(Unit)
            } else {
                Result.failure(Exception("Usuario no encontrado"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun logout() {
        setCurrentUserId(null)
    }

    fun getCurrentUserId(): String? = getCurrentUserIdFromPrefs()
}

fun UserEntity.toUser(): User {
    return User(
        id = this.id,
        email = this.email,
        fullName = this.fullName,
        age = this.age,
        creditCardNumber = this.creditCardNumber,
        photoUrl = this.photoUrl,
        role = this.role
    )
}
