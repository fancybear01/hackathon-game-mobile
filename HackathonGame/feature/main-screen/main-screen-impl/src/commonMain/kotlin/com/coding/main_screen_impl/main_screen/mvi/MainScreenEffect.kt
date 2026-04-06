package com.coding.main_screen_impl.main_screen.mvi

import com.coding.components.pet.domain.model.Pet
import com.coding.main_screen_impl.data.dto.PrizeDto
import com.coding.mvi_general.MviEffect

internal sealed interface MainScreenEffect : MviEffect {
    data class SetPet(val pet: Pet) : MainScreenEffect
    data class SetDailyTasks(val tasks: List<Pair<String, Boolean>>) : MainScreenEffect
    data class SetDailyPrizes(val prizes: List<PrizeDto>) : MainScreenEffect
    data class CompleteDailyTask(val index: Int) : MainScreenEffect
    data object ShowDialogDailyTasks : MainScreenEffect
}