package com.coding.rewards_screen_impl

import com.coding.mvi_koin_voyager.provideMviModel
import com.coding.rewards_screen_api.RewardsScreenApi
import com.coding.rewards_screen_impl.data.api.PrizesApi
import com.coding.rewards_screen_impl.data.api.PrizesApiImpl
import com.coding.rewards_screen_impl.data.repository.PrizesRepository
import com.coding.rewards_screen_impl.data.repository.PrizesRepositoryImpl
import com.coding.rewards_screen_impl.rewards_screen.RewardsScreen
import com.coding.rewards_screen_impl.rewards_screen.RewardsScreenModel
import org.koin.dsl.module

val rewardsScreenModule
    get() = module {
        single<PrizesApi> { PrizesApiImpl(httpClient = get()) }
        single<PrizesRepository> { PrizesRepositoryImpl(api = get()) }

        // Регистрируем модель для RewardsScreen
        provideMviModel<RewardsScreen> { tag, _ ->
            RewardsScreenModel(
                tag = tag,
                prizesRepository = get(),
            )
        }

        // Экспортируем API экрана
        single<RewardsScreenApi> { RewardsScreenImpl() }
    }