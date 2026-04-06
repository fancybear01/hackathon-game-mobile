package com.coding.components.quiz.domain.usecase

import com.coding.components.quiz.domain.repostory.StudyRepository

/**
 * Пытаемся обновить completed через PUT.
 * Если на бэке ещё нет записи статуса для айтема и PUT вернёт ошибку,
 * можно будет дополнить фоллбеком на POST create.
 */
interface ToggleSectionItemCompletedUseCase {
    suspend operator fun invoke(itemId: Int, userId: Int, completed: Boolean): Result<String?>
}

internal class ToggleSectionItemCompletedUseCaseImpl(
    private val update: UpdateSectionItemStatusUseCase,
    private val create: CreateSectionItemStatusUseCase,
) : ToggleSectionItemCompletedUseCase {

    override suspend fun invoke(itemId: Int, userId: Int, completed: Boolean): Result<String?> {
        val updateResult = update(itemId = itemId, userId = userId, completed = completed)
        return if (updateResult.isSuccess) {
            updateResult
        } else {
            // на случай если статуса ещё не было
            create(itemId = itemId, userId = userId, completed = completed)
        }
    }
}

