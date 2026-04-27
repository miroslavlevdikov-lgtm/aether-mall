package com.aethermall.app

import android.app.Application
import com.aethermall.app.di.dataModule
import com.aethermall.app.di.dispatcherModule
import com.aethermall.app.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class ATHLGRDSHApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@ATHLGRDSHApplication)
            modules(appModules)
        }
    }
}