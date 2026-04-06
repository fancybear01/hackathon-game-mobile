package com.coding.main_screen_impl.main_screen.mvi

import com.coding.components.pet.domain.model.Pet
import com.coding.main_screen_impl.data.dto.PrizeDto
import com.coding.mvi_general.MviState

internal data class MainScreenState(
    val pet: Pet?,
    val dailyTasks: List<Pair<String, Boolean>>,
    val dailyPrizes: List<PrizeDto>,
) : MviState {
    companion object {
        val DEFAULT = MainScreenState(
            pet = null,
            dailyTasks = emptyList(),
            dailyPrizes = emptyList(),
        )
    }
}