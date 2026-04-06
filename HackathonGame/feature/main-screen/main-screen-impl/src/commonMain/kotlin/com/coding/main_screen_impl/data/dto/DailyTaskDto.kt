package com.coding.main_screen_impl.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class DailyTaskDto(
    val ID: Int,
    val Title: String,
)

