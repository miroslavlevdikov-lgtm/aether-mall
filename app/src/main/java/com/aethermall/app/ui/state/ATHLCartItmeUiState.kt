package com.aethermall.app.ui.state

data class ATHLCartItemUiState(
    val athlId: Int,
    val athlTitle: String,
    val athlPrice: Double,
    val quantity: Int,
    val athlImageUrl: String? = null,
)
