package com.example.retrofitnewsdemo


import com.google.gson.annotations.SerializedName

data class NewsSearchResponse(
    @SerializedName("news")
    val news: List<NewsItem>,
    @SerializedName("page")
    val page: Int,
    @SerializedName("status")
    val status: String
)