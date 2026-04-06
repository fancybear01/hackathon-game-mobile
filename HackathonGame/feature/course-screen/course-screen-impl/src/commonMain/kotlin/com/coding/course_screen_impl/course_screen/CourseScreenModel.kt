package com.coding.course_screen_impl.course_screen

import com.coding.components.quiz.domain.usecase.GetSectionsUseCase
import com.coding.components.quiz.domain.usecase.ToggleSectionItemCompletedUseCase
import com.coding.core.network.Constants
import com.coding.course_screen_impl.course_screen.mvi.CourseScreenAction
import com.coding.course_screen_impl.course_screen.mvi.CourseScreenEffect
import com.coding.course_screen_impl.course_screen.mvi.CourseScreenEvent
import com.coding.course_screen_impl.course_screen.mvi.CourseScreenState
import com.coding.mvi_koin_voyager.MviModel

internal class CourseScreenModel(
    tag: String,
    private val getSections: GetSectionsUseCase,
    private val toggleItemCompleted: ToggleSectionItemCompletedUseCase,
) : MviModel<CourseScreenAction, CourseScreenEffect, CourseScreenEvent, CourseScreenState>(
    defaultState = CourseScreenState.DEFAULT,
    tag = tag
) {
    override suspend fun bootstrap() {
        getSections()
            .onSuccess { list ->
                push(CourseScreenEffect.GetSections(list))
            }
            .onFailure {
                /* TODO: обработать ошибку */
            }
    }

    override suspend fun actor(action: CourseScreenAction) {
        when (action) {
            is CourseScreenAction.ClickButtonToBack -> {
                push(CourseScreenEvent.NavigateBack)
            }

            is CourseScreenAction.ClickOnQuiz -> {
                push(CourseScreenEvent.NavigateToQuizScreen(action.quizId))
            }

            is CourseScreenAction.ClickOnTheory -> {
                push(CourseScreenEvent.NavigateToTheoryScreen(theoryId = action.theoryId))
            }

            is CourseScreenAction.ToggleItemCompleted -> {
                val userId = Constants.USER_ID.toIntOrNull() ?: 1
                toggleItemCompleted(
                    itemId = action.itemId,
                    userId = userId,
                    completed = action.completed,
                ).onSuccess {
                    push(CourseScreenEffect.UpdateItemCompleted(action.itemId, action.completed))
                }
            }
        }
    }

    override fun reducer(
        effect: CourseScreenEffect,
        previousState: CourseScreenState
    ): CourseScreenState =
        when (effect) {
            is CourseScreenEffect.GetSections -> previousState.copy(
                sections = effect.sections
            )

            is CourseScreenEffect.UpdateItemCompleted -> previousState.copy(
                sections = previousState.sections.map { section ->
                    section.copy(
                        items = section.items.map { item ->
                            if (item.itemID == effect.itemId) item.copy(isCompleted = effect.completed) else item
                        }
                    )
                }
            )
        }
}