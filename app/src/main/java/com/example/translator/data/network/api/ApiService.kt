package com.example.translator.data.network.api

import com.example.translator.data.network.dto.WordDto
import io.reactivex.Single
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("words/search")
    fun searchWord(@Query("search") word: String): Single<List<WordDto>>
}