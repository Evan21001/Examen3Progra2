package com.virtualmovierental.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.virtualmovierental.app.data.Rental
import com.virtualmovierental.app.repository.RentalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RentalViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RentalRepository(application.applicationContext)

    private val _rentals = MutableStateFlow<List<Rental>>(emptyList())
    val rentals: StateFlow<List<Rental>> = _rentals.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    fun rentMovie(
        movieId: String,
        movieTitle: String,
        userId: String,
        userEmail: String,
        userName: String
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.rentMovie(movieId, movieTitle, userId, userEmail, userName)
                .onSuccess {
                    _message.value = "Película rentada exitosamente"
                    loadRentals()
                }
                .onFailure { e ->
                    _message.value = "Error al rentar: ${e.message}"
                }
            _isLoading.value = false
        }
    }

    fun loadRentals() {
        viewModelScope.launch {
            _isLoading.value = true
            _rentals.value = repository.getAllRentals()
            _isLoading.value = false
        }
    }

    fun clearMessage() {
        _message.value = null
    }
}
