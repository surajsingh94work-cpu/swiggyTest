package com.example.swiggytest.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


//create retrofit instance
object Api{

    private const val baseUrl="https://www.omdbapi.com/"
    val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val omdbApi: OmDbApiService by lazy {
        retrofit.create(OmDbApiService::class.java)
    }
}