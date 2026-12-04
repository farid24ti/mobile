package com.example.farid_24tif.data.api

import com.example.farid_24tif.data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}