package com.example.swiggytest.network

import com.google.gson.annotations.SerializedName

data class ApiResponse<T>(
    @SerializedName("Search")
    val search:T,
    val totalResult:Int,
    val response: Boolean

)