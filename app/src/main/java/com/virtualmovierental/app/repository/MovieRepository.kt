package com.virtualmovierental.app.repository

import android.content.Context
import com.virtualmovierental.app.data.Movie
import com.virtualmovierental.app.data.local.AppDatabase
import com.virtualmovierental.app.data.local.MovieEntity

class MovieRepository(private val context: Context) {
    private val db = AppDatabase.getDatabase(context)
    private val movieDao = db.movieDao()

    suspend fun getAllMovies(): List<Movie> {
        return try {
            val entities = movieDao.getAllMoviesSuspend()
            entities.map { it.toMovie() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun initializeMovies() {
        try {
            // Verificar si ya hay películas
            if (movieDao.getMovieCount() > 0) {
                return
            }

            val movies = listOf(
                MovieEntity(
                    id = "1",
                    title = "The Matrix",
                    description = "Un programador descubre que la realidad es una simulación.",
                    genre = "Ciencia Ficción",
                    year = 1999,
                    imageUrl = "https://via.placeholder.com/300x400?text=The+Matrix",
                    rating = 8.7
                ),
                MovieEntity(
                    id = "2",
                    title = "Inception",
                    description = "Un ladrón que roba secretos a través de la tecnología de los sueños.",
                    genre = "Ciencia Ficción",
                    year = 2010,
                    imageUrl = "https://via.placeholder.com/300x400?text=Inception",
                    rating = 8.8
                ),
                MovieEntity(
                    id = "3",
                    title = "The Dark Knight",
                    description = "Batman enfrenta al Joker en Gotham City.",
                    genre = "Acción",
                    year = 2008,
                    imageUrl = "https://via.placeholder.com/300x400?text=The+Dark+Knight",
                    rating = 9.0
                ),
                MovieEntity(
                    id = "4",
                    title = "Pulp Fiction",
                    description = "Historias entrelazadas de criminales en Los Ángeles.",
                    genre = "Crimen",
                    year = 1994,
                    imageUrl = "https://via.placeholder.com/300x400?text=Pulp+Fiction",
                    rating = 8.9
                ),
                MovieEntity(
                    id = "5",
                    title = "Forrest Gump",
                    description = "La vida de un hombre con un coeficiente intelectual bajo.",
                    genre = "Drama",
                    year = 1994,
                    imageUrl = "https://via.placeholder.com/300x400?text=Forrest+Gump",
                    rating = 8.8
                ),
                MovieEntity(
                    id = "6",
                    title = "The Godfather",
                    description = "La saga de la familia Corleone.",
                    genre = "Crimen",
                    year = 1972,
                    imageUrl = "https://via.placeholder.com/300x400?text=The+Godfather",
                    rating = 9.2
                )
            )

            movieDao.insertMovies(movies)
        } catch (e: Exception) {
            // Error al inicializar, ignorar
        }
    }
}

fun MovieEntity.toMovie(): Movie {
    return Movie(
        id = this.id,
        title = this.title,
        description = this.description,
        genre = this.genre,
        year = this.year,
        imageUrl = this.imageUrl,
        rating = this.rating
    )
}
