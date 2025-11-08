package com.virtualmovierental.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.virtualmovierental.app.data.Movie
import com.virtualmovierental.app.viewmodel.AuthViewModel
import com.virtualmovierental.app.viewmodel.MovieViewModel
import com.virtualmovierental.app.viewmodel.RentalViewModel
import kotlinx.coroutines.delay

@Composable
fun MovieListScreen(
    onBack: () -> Unit,
    movieViewModel: MovieViewModel = viewModel(),
    rentalViewModel: RentalViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel()
) {
    val movies by movieViewModel.movies.collectAsState()
    val isLoading by movieViewModel.isLoading.collectAsState()
    val currentUser by authViewModel.currentUser.collectAsState()
    val rentalMessage by rentalViewModel.message.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        authViewModel.loadUserData()
        movieViewModel.loadMovies()
    }

    var showRentalDialog by remember { mutableStateOf<Movie?>(null) }

    LaunchedEffect(rentalMessage) {
        rentalMessage?.let { message ->
            showRentalDialog = null
            snackbarHostState.showSnackbar(message)
            rentalViewModel.clearMessage()
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver"
                    )
                }
                Text(
                    text = "Lista de Películas",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(movies) { movie ->
                        MovieCard(
                            movie = movie,
                            onRentClick = {
                                showRentalDialog = movie
                            }
                        )
                    }
                }
            }
        }
    }

    showRentalDialog?.let { movie ->
        AlertDialog(
            onDismissRequest = { showRentalDialog = null },
            title = { Text("Rentar Película") },
            text = {
                Column {
                    Text("¿Deseas rentar \"${movie.title}\"?")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "La renta será por 7 días.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        currentUser?.let { user ->
                            rentalViewModel.rentMovie(
                                movieId = movie.id,
                                movieTitle = movie.title,
                                userId = user.id,
                                userEmail = user.email,
                                userName = user.fullName
                            )
                        }
                    }
                ) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRentalDialog = null }) {
                    Text("Cancelar")
                }
            }
        )
    }

}

@Composable
fun MovieCard(
    movie: Movie,
    onRentClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(400.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = movie.imageUrl,
                contentDescription = movie.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${movie.year} • ${movie.genre}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = movie.description,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 3,
                    textAlign = TextAlign.Justify
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "⭐ ${movie.rating}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onRentClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Rentar")
                }
            }
        }
    }
}

