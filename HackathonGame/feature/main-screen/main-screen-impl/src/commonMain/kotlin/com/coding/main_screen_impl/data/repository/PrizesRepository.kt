package com.coding.main_screen_impl.data.repository

import com.coding.main_screen_impl.data.dto.PrizeDto

internal interface PrizesRepository {
    suspend fun getDailyPrizes(): Result<List<PrizeDto>>
}

