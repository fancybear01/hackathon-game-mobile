package com.coding.rewards_screen_impl.data.repository

import com.coding.rewards_screen_impl.rewards_screen.compose.Reward

internal interface PrizesRepository {
    suspend fun getEarnedRewards(): Result<List<Reward>>
    suspend fun getAvailableRewards(): Result<List<Reward>>
}

