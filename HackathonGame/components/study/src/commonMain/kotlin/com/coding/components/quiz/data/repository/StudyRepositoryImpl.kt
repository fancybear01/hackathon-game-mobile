package com.coding.components.quiz.data.repository

import com.coding.components.quiz.data.api.StudyApi
import com.coding.components.quiz.data.dto.CreateSectionItemStatusReqDto
import com.coding.components.quiz.data.dto.QuestionDto
import com.coding.components.quiz.data.dto.SectionDto
import com.coding.components.quiz.data.dto.UpdateSectionItemStatusReqDto
import com.coding.components.quiz.data.mapper.toDomain
import com.coding.components.quiz.domain.model.Question
import com.coding.components.quiz.domain.model.Section
import com.coding.components.quiz.domain.model.Theory
import com.coding.components.quiz.domain.repostory.StudyRepository

internal class StudyRepositoryImpl(
    private val studyApi: StudyApi,
) : StudyRepository {

    override suspend fun getQuestions(id: Int): Result<List<Question>> = studyApi
        .getQuestions(id)
        .map { list -> list.map(QuestionDto::toDomain) }

    override suspend fun getSections(): Result<List<Section>> = studyApi
        .getSections()
        .map { sections -> sections.map(SectionDto::toDomain) }

    override suspend fun getTheory(id: Int): Result<Theory> = studyApi
        .getTheory(id = id)
        .map { it.toDomain() }

    override suspend fun createSectionItemStatus(
        itemId: Int,
        userId: Int,
        completed: Boolean?,
    ): Result<String?> = studyApi
        .createSectionItemStatus(
            CreateSectionItemStatusReqDto(
                completed = completed,
                item_id = itemId,
                user_id = userId,
            )
        )
        .map { it.message }

    override suspend fun updateSectionItemStatus(
        itemId: Int,
        userId: Int,
        completed: Boolean,
    ): Result<String?> = studyApi
        .updateSectionItemStatus(
            itemId = itemId,
            userId = userId.toString(),
            req = UpdateSectionItemStatusReqDto(completed = completed),
        )
        .map { it.message }
}