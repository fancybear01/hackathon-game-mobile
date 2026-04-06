package com.coding.main_screen_impl.data.repository

import com.coding.main_screen_impl.data.api.PrizesApi
import com.coding.main_screen_impl.data.dto.PrizeDto

internal class PrizesRepositoryImpl(
    private val api: PrizesApi,
) : PrizesRepository {
    override suspend fun getDailyPrizes(): Result<List<PrizeDto>> =
        api.getAvailablePrizes().map { it.prizes }
}

