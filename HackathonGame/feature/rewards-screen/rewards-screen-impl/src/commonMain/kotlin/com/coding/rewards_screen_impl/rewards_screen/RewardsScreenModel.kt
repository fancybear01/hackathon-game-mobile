package com.coding.rewards_screen_impl.rewards_screen

import com.coding.mvi_koin_voyager.MviModel
import com.coding.rewards_screen_impl.data.repository.PrizesRepository
import com.coding.rewards_screen_impl.rewards_screen.mvi.RewardsAction
import com.coding.rewards_screen_impl.rewards_screen.mvi.RewardsEffect
import com.coding.rewards_screen_impl.rewards_screen.mvi.RewardsEvent
import com.coding.rewards_screen_impl.rewards_screen.mvi.RewardsState

internal class RewardsScreenModel(
    tag: String,
    private val prizesRepository: PrizesRepository,
) : MviModel<RewardsAction, RewardsEffect, RewardsEvent, RewardsState>(
    defaultState = RewardsState(),
    tag = tag,
) {

    init {
        // грузим данные сразу
        pushAction(RewardsAction.Load)
    }

    override suspend fun actor(action: RewardsAction) =
        when (action) {
            RewardsAction.Load -> load()
            RewardsAction.ClickButtonExample -> Unit
            is RewardsAction.OnRewardClick -> Unit
        }

    private suspend fun load() {
        val earned = prizesRepository.getEarnedRewards().getOrDefault(emptyList())
        val locked = prizesRepository.getAvailableRewards().getOrDefault(emptyList())
        updateState { it.copy(earnedRewards = earned, lockedRewards = locked) }
    }
}