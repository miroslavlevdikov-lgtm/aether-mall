package com.aethermall.app.di

import com.aethermall.app.data.datastore.GRDSHOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { GRDSHOnboardingPrefs(androidContext()) }
}