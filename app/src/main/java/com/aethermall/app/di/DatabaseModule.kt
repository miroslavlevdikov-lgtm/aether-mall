package com.aethermall.app.di

import androidx.room.Room
import com.aethermall.app.data.database.ATHLGRDSHDatabase
import org.koin.dsl.module

private const val DB_NAME = "grdsh_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = ATHLGRDSHDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<ATHLGRDSHDatabase>().cartItemDao() }

    single { get<ATHLGRDSHDatabase>().orderDao() }
}