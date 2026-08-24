package com.example.searchretrofitapi.data.repository

import com.example.searchretrofitapi.data.model.GitHubUser
import com.example.searchretrofitapi.data.model.SearchResponse
import com.example.searchretrofitapi.data.remote.GitHubApi

class GitHubRepository (
   private val api: GitHubApi
){
    suspend fun getUsers(query: String): List<GitHubUser>{
        return api.getUsers(query).items
    }
}