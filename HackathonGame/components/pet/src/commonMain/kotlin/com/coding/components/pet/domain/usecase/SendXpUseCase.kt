package com.coding.components.pet.domain.usecase

import com.coding.components.pet.domain.repository.PetRepository

interface SendXpUseCase {
    suspend operator fun invoke(exp: Int, userID: Int)
}

internal class SendXpUseCaseImpl(
    private val petRepository: PetRepository,
) : SendXpUseCase {
    override suspend fun invoke(exp: Int, userID: Int) {
        petRepository.sendXp(exp = exp, userID = userID)
    }
}

