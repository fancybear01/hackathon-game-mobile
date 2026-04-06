package com.coding.components.quiz.data.api

import com.coding.components.quiz.data.dto.CreateSectionItemStatusReqDto
import com.coding.components.quiz.data.dto.CreateSectionItemStatusRespDto
import com.coding.components.quiz.data.dto.QuestionDto
import com.coding.components.quiz.data.dto.SectionDto
import com.coding.components.quiz.data.dto.SectionItemPlainDto
import com.coding.components.quiz.data.dto.SectionItemsStatusRespDto
import com.coding.components.quiz.data.dto.SectionWithItemsPlainDto
import com.coding.components.quiz.data.dto.TheoryDto
import com.coding.components.quiz.data.dto.UpdateSectionItemStatusReqDto
import com.coding.components.quiz.data.dto.UpdateSectionItemStatusRespDto
import com.coding.core.network.Constants
import com.coding.core.network.fetch
import com.coding.core.network.fetchForGet
import io.ktor.client.HttpClient
import io.ktor.http.HttpMethod

internal interface StudyApi {
    suspend fun getQuestions(id: Int): Result<List<QuestionDto>>
    suspend fun getSections(): Result<List<SectionDto>>
    suspend fun getTheory(id: Int): Result<TheoryDto>

    suspend fun createSectionItemStatus(req: CreateSectionItemStatusReqDto): Result<CreateSectionItemStatusRespDto>
    suspend fun updateSectionItemStatus(
        itemId: Int,
        userId: String = Constants.USER_ID,
        req: UpdateSectionItemStatusReqDto,
    ): Result<UpdateSectionItemStatusRespDto>

    suspend fun getSectionItemsStatuses(
        sectionId: Int,
        userId: String = Constants.USER_ID,
    ): Result<List<SectionItemsStatusRespDto>>

    suspend fun getSectionsPlain(): Result<List<SectionWithItemsPlainDto>>
    suspend fun getSectionItemsPlain(sectionId: Int): Result<List<SectionItemPlainDto>>
}

val BASE_URL = Constants.BASE_URL
val USER_ID = Constants.USER_ID

internal class StudyApiImpl(
    private val httpClient: HttpClient
) : StudyApi {

    override suspend fun getQuestions(id: Int): Result<List<QuestionDto>> {
        return httpClient.fetchForGet("$BASE_URL/quiz/$id")
    }

    override suspend fun getSections(): Result<List<SectionDto>> {
        return httpClient.fetchForGet("$BASE_URL/sectionsStatuses?user_id=$USER_ID")
    }

    override suspend fun getTheory(id: Int): Result<TheoryDto> {
        return httpClient.fetchForGet("$BASE_URL/theory/$id")
    }

    override suspend fun createSectionItemStatus(req: CreateSectionItemStatusReqDto): Result<CreateSectionItemStatusRespDto> {
        return httpClient.fetch {
            url("$BASE_URL/section-items-status")
            method = HttpMethod.Post
            setBody(req)
        }
    }

    override suspend fun updateSectionItemStatus(
        itemId: Int,
        userId: String,
        req: UpdateSectionItemStatusReqDto,
    ): Result<UpdateSectionItemStatusRespDto> {
        return httpClient.fetch {
            url("$BASE_URL/section-items-status/$itemId?user_id=$userId")
            method = HttpMethod.Put
            setBody(req)
        }
    }

    override suspend fun getSectionItemsStatuses(
        sectionId: Int,
        userId: String,
    ): Result<List<SectionItemsStatusRespDto>> {
        return httpClient.fetchForGet("$BASE_URL/section-items-status/$sectionId?user_id=$userId")
    }

    override suspend fun getSectionsPlain(): Result<List<SectionWithItemsPlainDto>> {
        return httpClient.fetchForGet("$BASE_URL/sections")
    }

    override suspend fun getSectionItemsPlain(sectionId: Int): Result<List<SectionItemPlainDto>> {
        return httpClient.fetchForGet("$BASE_URL/sections/$sectionId/items")
    }
}