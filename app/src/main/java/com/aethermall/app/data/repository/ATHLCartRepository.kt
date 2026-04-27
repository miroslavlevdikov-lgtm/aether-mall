package com.aethermall.app.data.repository

import com.aethermall.app.data.dao.CartItemDao
import com.aethermall.app.data.entity.ATHLCartItemEntity
import com.aethermall.app.data.model.ATHL
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class ATHLCartRepository(
    private val cartItemDao: CartItemDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeAll(): Flow<List<ATHLCartItemEntity>> {
        return cartItemDao.observeAll()
    }

    suspend fun getAll(): List<ATHLCartItemEntity> {
        return cartItemDao.getAll()
    }

    suspend fun deleteById(id: Int) {
        withContext(coroutineDispatcher) {
            cartItemDao.deleteById(id)
        }
    }

    suspend fun deleteAll() {
        withContext(coroutineDispatcher) {
            cartItemDao.deleteAll()
        }
    }

    suspend fun incrementQuantity(athlId: Int) {
        withContext(coroutineDispatcher) {
            cartItemDao.incrementQuantity(athlId)
        }
    }

    suspend fun incrementATHLQuantityOrAdd(athl: ATHL) {
        withContext(coroutineDispatcher) {
            cartItemDao.incrementATHLQuantityOrAdd(athl)
        }
    }

    suspend fun decrementATHLQuantityOrRemove(athl: ATHL) {
        withContext(coroutineDispatcher) {
            cartItemDao.decrementATHLQuantityOrRemove(athl)
        }
    }
}