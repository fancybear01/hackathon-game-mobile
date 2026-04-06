package com.coding.rewards_screen_impl.data.repository

import com.coding.rewards_screen_impl.data.api.PrizesApi
import com.coding.rewards_screen_impl.data.mapper.toUi

internal class PrizesRepositoryImpl(
    private val api: PrizesApi,
) : PrizesRepository {

    override suspend fun getEarnedRewards() =
        api.getMyPrizes().map { resp ->
            resp.prizes.mapIndexed { index, dto ->
                dto.toUi(isWon = true, id = "won_$index")
            }
        }

    override suspend fun getAvailableRewards() =
        api.getAvailablePrizes().map { resp ->
            resp.prizes.mapIndexed { index, dto ->
                dto.toUi(isWon = false, id = "available_$index")
            }
        }
}

