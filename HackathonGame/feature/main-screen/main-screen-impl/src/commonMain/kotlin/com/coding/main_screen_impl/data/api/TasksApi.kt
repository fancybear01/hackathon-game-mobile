package com.coding.main_screen_impl.data.api

import com.coding.core.network.Constants
import com.coding.core.network.fetchForGet
import com.coding.main_screen_impl.data.dto.DailyTaskDto
import io.ktor.client.HttpClient

internal interface TasksApi {
    suspend fun getDailyTasks(): Result<List<DailyTaskDto>>
}

internal class TasksApiImpl(
    private val httpClient: HttpClient,
) : TasksApi {
    override suspend fun getDailyTasks(): Result<List<DailyTaskDto>> {
        return httpClient.fetchForGet("${Constants.BASE_URL}/tasks/daily")
    }
}

