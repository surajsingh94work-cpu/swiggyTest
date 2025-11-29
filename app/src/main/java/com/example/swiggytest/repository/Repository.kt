package com.example.swiggytest.repository

import android.util.Log
import com.example.swiggytest.model.Movie
import com.example.swiggytest.network.Api
import com.example.swiggytest.network.OmDbApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Repository {

    fun getMovies(searchText:String): Flow<List<Movie>> = flow {
        try {
            val moviesList= Api.omdbApi.getMovies(searchText)


            if(moviesList.totalResult !=0){
                emit(moviesList.search)
            }else{
                emit(emptyList())
            }
        }catch (ex: Exception){
            Log.e("GetMovies", "getMovies: ${ex.printStackTrace()}", ex)
            emit(emptyList())
        }
    }
}