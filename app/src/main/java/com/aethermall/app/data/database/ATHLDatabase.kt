package com.aethermall.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.aethermall.app.data.dao.CartItemDao
import com.aethermall.app.data.dao.OrderDao
import com.aethermall.app.data.database.converter.Converters
import com.aethermall.app.data.entity.ATHLCartItemEntity
import com.aethermall.app.data.entity.ATHLOrderEntity

@Database(
    entities = [ATHLCartItemEntity::class, ATHLOrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ATHLGRDSHDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}