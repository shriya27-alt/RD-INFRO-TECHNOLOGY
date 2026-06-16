package com.example.newsapp.api

import com.example.newsapp.model.NewsResponse
import retrofit2.Call
import retrofit2.http.GET

interface NewsApi {

    @GET("v4/articles/")
    fun getArticles(): Call<NewsResponse>
}