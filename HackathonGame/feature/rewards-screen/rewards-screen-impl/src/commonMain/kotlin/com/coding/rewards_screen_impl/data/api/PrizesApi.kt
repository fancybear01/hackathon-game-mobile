package com.coding.rewards_screen_impl.data.api

import com.coding.core.network.Constants
import com.coding.core.network.fetchForGet
import com.coding.rewards_screen_impl.data.dto.GetPrizesRespDto
import io.ktor.client.HttpClient

internal interface PrizesApi {
    suspend fun getMyPrizes(userId: String = Constants.USER_ID): Result<GetPrizesRespDto>
    suspend fun getAvailablePrizes(userId: String = Constants.USER_ID): Result<GetPrizesRespDto>
}

internal class PrizesApiImpl(
    private val httpClient: HttpClient,
) : PrizesApi {

    private val baseUrl: String = Constants.BASE_URL

    override suspend fun getMyPrizes(userId: String): Result<GetPrizesRespDto> {
        return httpClient.fetchForGet("$baseUrl/prizes/$userId/my")
    }

    // В Swagger это POST, но без тела; здесь используем GET-обёртку нельзя.
    // Поэтому сделаем через общий fetch + method POST.
    override suspend fun getAvailablePrizes(userId: String): Result<GetPrizesRespDto> {
        return httpClient.fetch {
            url("$baseUrl/prizes/$userId/available")
            method = io.ktor.http.HttpMethod.Post
        }
    }
}

