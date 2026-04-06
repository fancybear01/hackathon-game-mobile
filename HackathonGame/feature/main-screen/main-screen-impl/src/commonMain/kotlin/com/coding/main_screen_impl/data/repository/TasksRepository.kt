package com.coding.main_screen_impl.data.repository

internal interface TasksRepository {
    suspend fun getDailyTasks(): Result<List<Pair<String, Boolean>>>
}

