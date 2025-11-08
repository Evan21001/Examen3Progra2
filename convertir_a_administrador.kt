// Script para convertir un usuario en administrador
// Este código puede ejecutarse en una función de la aplicación o manualmente

package com.virtualmovierental.app.util

import android.content.Context
import com.virtualmovierental.app.repository.AuthRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Función para convertir un usuario en administrador por email
 * 
 * Uso:
 * convertirUsuarioAAdministrador(context, "evan.duarte.admin@example.com")
 */
fun convertirUsuarioAAdministrador(context: Context, email: String) {
    val repository = AuthRepository(context)
    CoroutineScope(Dispatchers.IO).launch {
        repository.updateUserRoleByEmail(email, "Administrador")
            .onSuccess {
                println("✓ Usuario $email convertido a Administrador exitosamente")
            }
            .onFailure { e ->
                println("✗ Error al convertir usuario: ${e.message}")
            }
    }
}

