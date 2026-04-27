package com.aethermall.app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.aethermall.app.data.entity.ATHLCartItemEntity
import com.aethermall.app.data.model.ATHL
import kotlinx.coroutines.flow.Flow

@Dao
interface CartItemDao {

    @Query("SELECT * FROM cart_items")
    fun observeAll(): Flow<List<ATHLCartItemEntity>>

    @Query("SELECT * FROM cart_items WHERE id = :id")
    fun observeById(id: Int): Flow<ATHLCartItemEntity?>

    @Query("SELECT * FROM cart_items")
    suspend fun getAll(): List<ATHLCartItemEntity>

    @Query("SELECT * FROM cart_items WHERE id = :id")
    suspend fun getById(id: Int): ATHLCartItemEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun save(cartItemEntity: ATHLCartItemEntity)

    @Query("DELETE FROM cart_items WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM cart_items")
    suspend fun deleteAll()

    @Query("UPDATE cart_items SET quantity = quantity + 1 WHERE id = :athlId")
    suspend fun incrementQuantity(athlId: Int): Int

    @Transaction
    suspend fun incrementATHLQuantityOrAdd(athl: ATHL) {
        val updated = incrementQuantity(athl.id)

        if (updated == 0) {
            save(
                ATHLCartItemEntity(
                    id = athl.id,
                    quantity = 1,
                )
            )
        }
    }

    @Query("UPDATE cart_items SET quantity = quantity - 1 WHERE id = :athlId AND quantity > 1")
    suspend fun decrementQuantity(athlId: Int): Int

    @Query("DELETE FROM cart_items WHERE id = :id AND quantity = 1")
    suspend fun deleteIfQuantityOne(id: Int)

    @Transaction
    suspend fun decrementATHLQuantityOrRemove(athl: ATHL) {
        val updated = decrementQuantity(athl.id)
        if (updated == 0) {
            deleteIfQuantityOne(athl.id)
        }
    }
}