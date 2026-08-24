package com.example.searchretrofitapi.data.remote

import com.example.searchretrofitapi.data.model.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface  GitHubApi{
    @GET("search/users")
    suspend fun getUsers(@Query("q") query: String): SearchResponse
}