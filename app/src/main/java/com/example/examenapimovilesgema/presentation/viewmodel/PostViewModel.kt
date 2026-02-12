package com.example.examenapimovilesgema.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.examenapimovilesgema.data.model.Product
import com.example.examenapimovilesgema.data.remote.RetrofitInstance
import com.example.examenapimovilesgema.data.repository.PostRepository

class PostViewModel : ViewModel() {
    private val repository = PostRepository(RetrofitInstance.api)
    var state by mutableStateOf<UiState<List<Product>>>(UiState.Loading)
        private set

    init {
        loadProducts()
    }

    fun loadProducts(page: Int = 1) {
        viewModelScope.launch {
            state = UiState.Loading
            state = try {
                UiState.Success(repository.getProducts(page))
            } catch (e: Exception) {
                UiState.Error(e.message ?: "Error cargando productos")
            }
        }
    }
}