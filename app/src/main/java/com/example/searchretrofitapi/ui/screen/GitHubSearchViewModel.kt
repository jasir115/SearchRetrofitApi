package com.example.searchretrofitapi.ui.screen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.searchretrofitapi.data.model.GitHubUser
import com.example.searchretrofitapi.data.remote.GitHubApi
import com.example.searchretrofitapi.data.remote.RetrofitInstance
import com.example.searchretrofitapi.data.repository.GitHubRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlin.collections.emptyList

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Loading : SearchUiState()
    data class Success(val users: List<GitHubUser>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}

@OptIn(FlowPreview::class)
class GitHubSearchViewModel: ViewModel() {
private  val api: GitHubApi= RetrofitInstance.api
val gitHubRepository = GitHubRepository(api)
    private val _searchQuery= MutableStateFlow("")
//    val searchQuery: StateFlow<String> =_searchQuery
    val searchQuery = _searchQuery.asStateFlow()

    val uiState: StateFlow<SearchUiState> = _searchQuery
        .debounce(500)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                flow { emit(SearchUiState.Idle) }
            } else {
                flow {
                    emit(SearchUiState.Loading)
                    try {
                        val usersList = gitHubRepository.getUsers(query)
                        emit(SearchUiState.Success(usersList))
                    } catch (e: Exception) {
                        emit(SearchUiState.Error(e.message ?: "Unknown Error"))
                    }
                }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SearchUiState.Idle
        )

    fun onSearchQueryChanaged(query:String){
        _searchQuery.value=query
    }
}