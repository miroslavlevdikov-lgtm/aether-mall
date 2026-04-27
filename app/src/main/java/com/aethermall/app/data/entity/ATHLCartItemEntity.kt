package com.aethermall.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class ATHLCartItemEntity(
    @PrimaryKey val id: Int,
    val quantity: Int,
)