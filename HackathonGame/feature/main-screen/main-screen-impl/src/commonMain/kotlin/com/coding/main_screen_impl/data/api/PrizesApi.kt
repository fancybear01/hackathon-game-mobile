package com.coding.main_screen_impl.data.api

import com.coding.core.network.Constants
import com.coding.core.network.fetch
import com.coding.core.network.fetchForGet
import com.coding.main_screen_impl.data.dto.GetPrizesRespDto
import io.ktor.client.HttpClient
import io.ktor.http.HttpMethod

internal interface PrizesApi {
    suspend fun getMyPrizes(userId: String = Constants.USER_ID): Result<GetPrizesRespDto>
    suspend fun getAvailablePrizes(userId: String = Constants.USER_ID): Result<GetPrizesRespDto>
}

internal class PrizesApiImpl(
    private val httpClient: HttpClient,
) : PrizesApi {
    override suspend fun getMyPrizes(userId: String): Result<GetPrizesRespDto> {
        return httpClient.fetchForGet("${Constants.BASE_URL}/prizes/$userId/my")
    }

    override suspend fun getAvailablePrizes(userId: String): Result<GetPrizesRespDto> {
        return httpClient.fetch {
            url("${Constants.BASE_URL}/prizes/$userId/available")
            method = HttpMethod.Post
        }
    }
}

