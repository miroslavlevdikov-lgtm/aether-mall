package com.aethermall.app.data.model

data class ATHL(
    val id: Int,
    val title: String,
    val description: String,
    val category: ATHLCategory,
    val price: Double,
    val imageUrl: String,
)
