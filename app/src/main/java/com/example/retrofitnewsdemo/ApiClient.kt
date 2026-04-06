package com.example.retrofitnewsdemo

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    val logInterceptor= HttpLoggingInterceptor().apply {
        setLevel(HttpLoggingInterceptor.Level.BODY)
    }
    val client= OkHttpClient.Builder()
        .addInterceptor(logInterceptor)
        .build()
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.currentsapi.services/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

}
