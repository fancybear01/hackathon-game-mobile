package com.coding.rewards_screen_impl.data.mapper

import com.coding.rewards_screen_impl.data.dto.PrizeDto
import com.coding.rewards_screen_impl.rewards_screen.compose.Reward

internal fun PrizeDto.toUi(isWon: Boolean, id: String): Reward =
    Reward(
        id = id,
        title = title,
        description = description,
        imageUrl = "", // бек не отдаёт картинки
        isWon = isWon,
    )

