package com.coding.main_screen_impl.data.repository

import com.coding.main_screen_impl.data.api.TasksApi

internal class TasksRepositoryImpl(
    private val api: TasksApi,
) : TasksRepository {

    override suspend fun getDailyTasks(): Result<List<Pair<String, Boolean>>> =
        api.getDailyTasks().map { list ->
            // бек не отдаёт done/undone, поэтому пока считаем все невыполненными
            list.map { dto -> dto.Title to false }
        }
}

