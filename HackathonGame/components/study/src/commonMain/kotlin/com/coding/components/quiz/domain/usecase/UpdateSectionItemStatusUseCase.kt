package com.coding.components.quiz.domain.usecase

import com.coding.components.quiz.domain.repostory.StudyRepository

interface UpdateSectionItemStatusUseCase {
    suspend operator fun invoke(itemId: Int, userId: Int, completed: Boolean): Result<String?>
}

internal class UpdateSectionItemStatusUseCaseImpl(
    private val repository: StudyRepository,
) : UpdateSectionItemStatusUseCase {
    override suspend fun invoke(itemId: Int, userId: Int, completed: Boolean): Result<String?> {
        return repository.updateSectionItemStatus(itemId = itemId, userId = userId, completed = completed)
    }
}

