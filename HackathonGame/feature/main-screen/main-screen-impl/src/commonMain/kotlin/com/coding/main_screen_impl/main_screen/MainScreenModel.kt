package com.coding.main_screen_impl.main_screen

import com.coding.components.pet.domain.usecase.GetPetUseCase
import com.coding.components.pet.domain.usecase.SendXpUseCase
import com.coding.core.network.Constants
import com.coding.main_screen_impl.data.repository.PrizesRepository
import com.coding.main_screen_impl.data.repository.TasksRepository
import com.coding.main_screen_impl.main_screen.mvi.MainScreenAction
import com.coding.main_screen_impl.main_screen.mvi.MainScreenEffect
import com.coding.main_screen_impl.main_screen.mvi.MainScreenEvent
import com.coding.main_screen_impl.main_screen.mvi.MainScreenState
import com.coding.mvi_koin_voyager.MviModel

private const val DAILY_TASK_XP_REWARD = 10

internal class MainScreenModel(
    tag: String,
    private val getPet: GetPetUseCase,
    private val tasksRepository: TasksRepository,
    private val prizesRepository: PrizesRepository,
    private val sendXp: SendXpUseCase,
) : MviModel<MainScreenAction, MainScreenEffect, MainScreenEvent, MainScreenState>(
    defaultState = MainScreenState.DEFAULT,
    tag = tag,
) {
    override suspend fun bootstrap() {
        getPet()
            .onSuccess { pet -> push(MainScreenEffect.SetPet(pet)) }
            .onFailure { /* TODO: обработать ошибку */ }

        tasksRepository.getDailyTasks()
            .onSuccess { tasks -> push(MainScreenEffect.SetDailyTasks(tasks)) }
            .onFailure { /* TODO: обработать ошибку */ }

        prizesRepository.getDailyPrizes()
            .onSuccess { prizes -> push(MainScreenEffect.SetDailyPrizes(prizes)) }
            .onFailure { /* TODO: обработать ошибку */ }
    }

    override suspend fun actor(action: MainScreenAction) {
        when (action) {
            is MainScreenAction.ClickButtonOnCourse -> {
                push(MainScreenEvent.NavigateToCourseScreen)
            }

            is MainScreenAction.ClickButtonOnDailyTasks -> {
                push(MainScreenEffect.ShowDialogDailyTasks)
            }

            is MainScreenAction.ClickMenuRewards -> {
                push(MainScreenEvent.NavigateToRewardsScreen)
            }

            is MainScreenAction.CompleteDailyTask -> {
                val current = state.value.dailyTasks
                if (action.index !in current.indices) return
                if (current[action.index].second) return // уже выполнено

                val userId = Constants.USER_ID.toIntOrNull() ?: 1
                // начисляем XP
                sendXp(exp = DAILY_TASK_XP_REWARD, userID = userId)

                // локально помечаем выполненным
                push(MainScreenEffect.CompleteDailyTask(action.index))
            }
        }
    }

    override fun reducer(
        effect: MainScreenEffect,
        previousState: MainScreenState
    ): MainScreenState =
        when (effect) {
            is MainScreenEffect.ShowDialogDailyTasks -> previousState
            is MainScreenEffect.SetPet -> previousState.copy(pet = effect.pet)
            is MainScreenEffect.SetDailyTasks -> previousState.copy(dailyTasks = effect.tasks)
            is MainScreenEffect.SetDailyPrizes -> previousState.copy(dailyPrizes = effect.prizes)
            is MainScreenEffect.CompleteDailyTask -> previousState.copy(
                dailyTasks = previousState.dailyTasks.mapIndexed { idx, pair ->
                    if (idx == effect.index) pair.first to true else pair
                }
            )
        }

}