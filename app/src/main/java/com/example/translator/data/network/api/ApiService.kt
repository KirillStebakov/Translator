package com.example.translator.data.network.api

import com.example.translator.data.network.dto.WordDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("words/search")
    suspend fun searchWord(@Query("search") word: String): List<WordDto>
}