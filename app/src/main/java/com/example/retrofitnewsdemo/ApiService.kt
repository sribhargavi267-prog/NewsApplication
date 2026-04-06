package com.example.retrofitnewsdemo


import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("latest-news")
    fun getNews(
        @Query("keywords") keywords: String,
        @Query("apiKey") apiKey: String
    ): Call<NewsSearchResponse>
}