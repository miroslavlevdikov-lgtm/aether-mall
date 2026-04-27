package com.aethermall.app.data.model

import androidx.annotation.DrawableRes

data class ATHL(
    val id: Int,
    val title: String,
    val description: String,
    val category: ATHLCategory,
    val price: Double,
    @field:DrawableRes val imageRes: Int,
)