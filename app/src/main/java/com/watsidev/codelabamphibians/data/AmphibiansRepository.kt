package com.watsidev.codelabamphibians.data

import com.watsidev.codelabamphibians.model.AmphibiansItem
import com.watsidev.codelabamphibians.network.AmphibiansApiService

interface AmphibiansRepository {
    suspend fun getAmphibians(): List<AmphibiansItem>
}

class NetworkAmphibiansRepository(
    private val amphibiansApiService: AmphibiansApiService
) : AmphibiansRepository {
    override suspend fun getAmphibians(): List<AmphibiansItem> = amphibiansApiService.getAmphibians()
}