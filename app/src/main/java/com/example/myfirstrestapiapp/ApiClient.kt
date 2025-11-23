package com.example.myfirstrestapiapp

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private fun Retrofit.Builder.create(declaration: Class<ApiService>) {
    TODO("Not yet implemented")
}

object ApiClient {
    val retrofit= Retrofit.Builder()
        .baseUrl("https://api.escuelajs.co/api/v1/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()


    val apiService = retrofit.create(ApiService::class.java)
}