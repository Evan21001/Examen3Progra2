package com.virtualmovierental.app.util

import android.content.Context
import com.virtualmovierental.app.repository.AuthRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object AdminHelper {
    /**
     * Convierte un usuario en administrador por email
     */
    fun convertirUsuarioAAdministrador(context: Context, email: String, onResult: (Boolean, String) -> Unit) {
        val repository = AuthRepository(context)
        CoroutineScope(Dispatchers.IO).launch {
            repository.updateUserRoleByEmail(email, "Administrador")
                .onSuccess {
                    onResult(true, "Usuario convertido a Administrador exitosamente")
                }
                .onFailure { e ->
                    onResult(false, "Error: ${e.message}")
                }
        }
    }

    /**
     * Convierte un usuario en administrador por ID
     */
    fun convertirUsuarioAAdministradorPorId(context: Context, userId: String, onResult: (Boolean, String) -> Unit) {
        val repository = AuthRepository(context)
        CoroutineScope(Dispatchers.IO).launch {
            repository.updateUserRole(userId, "Administrador")
                .onSuccess {
                    onResult(true, "Usuario convertido a Administrador exitosamente")
                }
                .onFailure { e ->
                    onResult(false, "Error: ${e.message}")
                }
        }
    }
}

