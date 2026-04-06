package com.coding.components.pet.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class SendXpDto(
    val exp: Int,
    val userID: Int,
)

