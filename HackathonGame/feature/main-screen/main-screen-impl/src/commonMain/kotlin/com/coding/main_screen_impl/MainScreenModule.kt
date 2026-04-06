package com.coding.main_screen_impl

import com.coding.main_screen_api.MainScreenApi
import com.coding.main_screen_impl.data.api.PrizesApi
import com.coding.main_screen_impl.data.api.PrizesApiImpl
import com.coding.main_screen_impl.data.api.TasksApi
import com.coding.main_screen_impl.data.api.TasksApiImpl
import com.coding.main_screen_impl.data.repository.PrizesRepository
import com.coding.main_screen_impl.data.repository.PrizesRepositoryImpl
import com.coding.main_screen_impl.data.repository.TasksRepository
import com.coding.main_screen_impl.data.repository.TasksRepositoryImpl
import com.coding.main_screen_impl.main_screen.MainScreen
import com.coding.main_screen_impl.main_screen.MainScreenModel
import com.coding.mvi_koin_voyager.provideMviModel
import org.koin.dsl.module

val mainScreenModule
    get() = module {
        single<TasksApi> { TasksApiImpl(httpClient = get()) }
        single<TasksRepository> { TasksRepositoryImpl(api = get()) }

        single<PrizesApi> { PrizesApiImpl(httpClient = get()) }
        single<PrizesRepository> { PrizesRepositoryImpl(api = get()) }

        provideMviModel<MainScreen> { tag, _ ->
            MainScreenModel(
                tag = tag,
                getPet = get(),
                tasksRepository = get(),
                prizesRepository = get(),
                sendXp = get(),
            )
        }
        single<MainScreenApi> { MainScreenImpl() }
    }