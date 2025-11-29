package com.example.swiggytest.network

import com.example.swiggytest.model.Movie
import retrofit2.http.GET
import retrofit2.http.Query

interface OmDbApiService {
    @GET("/search")
    suspend fun getMovies(@Query("searchText") searchText: String,@Query("API_KEY") API_KEY: String=""):ApiResponse<List<Movie>>
}