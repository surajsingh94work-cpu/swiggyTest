package com.example.swiggytest.viewmodel

import androidx.collection.emptyFloatList
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swiggytest.model.Movie
import com.example.swiggytest.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class Viewmodel: ViewModel() {

    val repo= Repository()


    private var _moviesList = MutableStateFlow<RequestState<List<Movie>>?> (null)
    val moviesList= mutableStateOf( _moviesList.value)
    fun getMovies(searchText: String)=viewModelScope.launch {
        //laoding

        repo.getMovies(searchText)
            .onStart {
                _moviesList.value= RequestState.IDLE()
            }
            .catch {
                _moviesList.value= RequestState.FAILURE(Exception(it))
            }
            .collect {
                _moviesList.value= RequestState.SUCCESS(it)
            }
    }

}

sealed class RequestState<T>{
    data class SUCCESS<T>(val data:T): RequestState<T>()
    data class FAILURE<T>(val error:Exception): RequestState<T>()
    class LOADING<T>: RequestState<T>()
    class IDLE<T>: RequestState<T>()

}