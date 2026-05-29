package com.watsidev.codelabamphibians.network

import com.watsidev.codelabamphibians.model.AmphibiansItem
import retrofit2.http.GET

interface AmphibiansApiService {
    @GET("amphibians")
    suspend fun getAmphibians() : List<AmphibiansItem>
}