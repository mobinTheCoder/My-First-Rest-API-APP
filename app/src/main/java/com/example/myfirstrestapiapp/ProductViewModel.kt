package com.example.myfirstrestapiapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstrestapiapp.ApiClient.apiService
import kotlinx.coroutines.launch



private fun Unit.getProducts() {
    TODO("Not yet implemented")
}

private fun Unit.postValue(response: Any) {
    TODO("Not yet implemented")
}

class ProductViewModel(private val apiService: ApiService) : ViewModel() { // 1. FIXED: Added dependency

    // 2. FIXED: Initialized MutableLiveData with parentheses
    private val _products = MutableLiveData<List<Product>>()

    // 3. FIXED: Correctly returns the private backing property (_products)
    val products: LiveData<List<Product>>
        get() = _products

    init {
        viewModelScope.launch {
            fetchProducts()
        }
    }

    // 4. FIXED: Added 'suspend' keyword
    private suspend fun fetchProducts(){
        try {
            val response = apiService.getProducts()
            _products.postValue(response)
        }catch (e: Exception){
            // You should add logging here to see network errors!
        }
    }
}