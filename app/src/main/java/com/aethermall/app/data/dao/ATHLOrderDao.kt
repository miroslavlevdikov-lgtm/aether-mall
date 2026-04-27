package com.aethermall.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.aethermall.app.data.entity.ATHLOrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Query("SELECT * FROM orders")
    fun observeAll(): Flow<List<ATHLOrderEntity>>

    @Query("SELECT * FROM orders")
    suspend fun getAll(): List<ATHLOrderEntity>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    fun observeByNumber(orderNumber: String): Flow<ATHLOrderEntity?>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    suspend fun getByNumber(orderNumber: String): ATHLOrderEntity?

    @Insert
    suspend fun save(orderEntity: ATHLOrderEntity): Long

    @Query("DELETE FROM orders WHERE order_number = :orderNumber")
    suspend fun deleteByNumber(orderNumber: String)
}