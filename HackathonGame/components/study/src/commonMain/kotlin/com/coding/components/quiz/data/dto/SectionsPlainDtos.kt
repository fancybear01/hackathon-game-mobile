package com.coding.components.quiz.data.dto

import kotlinx.serialization.Serializable

/** DTO под ручки /sections и /sections/{id}/items (без статусов). */
@Serializable
data class SectionItemPlainDto(
    val isTest: Boolean,
    val itemID: Int,
    val sectionID: Int,
    val title: String,
)

@Serializable
data class SectionWithItemsPlainDto(
    val id: Int,
    val items: List<SectionItemPlainDto>,
    val title: String,
)

