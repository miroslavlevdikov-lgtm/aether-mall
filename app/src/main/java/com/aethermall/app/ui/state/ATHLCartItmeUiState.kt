package com.aethermall.app.ui.state

import androidx.annotation.DrawableRes

data class ATHLCartItemUiState(
    val athlId: Int,
    val athlTitle: String,
    val athlPrice: Double,
    val quantity: Int,
    @field:DrawableRes val athlImageRes: Int? = null,
)