package com.coding.rewards_screen_impl.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class PrizeDto(
    val description: String,
    val title: String,
    val type: String,
)

@Serializable
data class GetPrizesRespDto(
    val prizes: List<PrizeDto>,
)

