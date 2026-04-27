package com.aethermall.app.di

import com.aethermall.app.data.repository.ATHLCartRepository
import com.aethermall.app.data.repository.GRDSHOnboardingRepo
import com.aethermall.app.data.repository.ATHLOrderRepository
import com.aethermall.app.data.repository.ATHLRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        GRDSHOnboardingRepo(
            grdshOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ATHLRepository() }

    single {
        ATHLCartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        ATHLOrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}