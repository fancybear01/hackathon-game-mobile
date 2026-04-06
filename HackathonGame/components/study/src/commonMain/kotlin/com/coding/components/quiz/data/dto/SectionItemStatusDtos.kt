package com.coding.components.quiz.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateSectionItemStatusReqDto(
    val completed: Boolean? = null,
    val item_id: Int,
    val user_id: Int,
)

@Serializable
data class CreateSectionItemStatusRespDto(
    val message: String? = null,
)

@Serializable
data class UpdateSectionItemStatusReqDto(
    val completed: Boolean,
)

@Serializable
data class UpdateSectionItemStatusRespDto(
    val message: String? = null,
)

@Serializable
data class SectionItemsStatusRespDto(
    val is_completed: Boolean,
    val is_test: Boolean,
    val item_id: Int,
    val title: String,
)

