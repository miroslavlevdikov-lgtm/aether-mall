package com.aethermall.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aethermall.app.data.repository.ATHLCartRepository
import com.aethermall.app.data.repository.ATHLRepository
import com.aethermall.app.ui.state.ATHLCartItemUiState
import com.aethermall.app.ui.state.ATHLDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class ATHLCartViewModel(
    private val cartRepository: ATHLCartRepository,
    private val athlRepository: ATHLRepository,
) : ViewModel() {
    private val _cartItemsState =
        MutableStateFlow<ATHLDataUiState<List<ATHLCartItemUiState>>>(ATHLDataUiState.Initial)
    val cartItemsState: StateFlow<ATHLDataUiState<List<ATHLCartItemUiState>>>
        get() = _cartItemsState.asStateFlow()

    private val _totalPrice = MutableStateFlow<Double>(0.0)
    val totalPrice: StateFlow<Double>
        get() = _totalPrice.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.observeAll(),
                athlRepository.observeAll()
            ) { cartItems, athls ->

                val athlsMap = athls.associateBy { it.id }

                val uiItems = cartItems.mapNotNull { cartItem ->
                    athlsMap[cartItem.id]?.let { athl ->
                        ATHLCartItemUiState(
                            athlId = athl.id,
                            athlTitle = athl.title,
                            athlPrice = athl.price,
                            quantity = cartItem.quantity,
                            athlImageRes = athl.imageRes,
                        )
                    }
                }

                if (uiItems.isEmpty()) ATHLDataUiState.Empty
                else {
                    _totalPrice.value = calculateTotalPrice(uiItems)
                    ATHLDataUiState.Populated(uiItems)
                }
            }.collect { state ->
                _cartItemsState.value = state
            }
        }
    }

    fun incrementATHLInCart(athlId: Int) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(athlId)
        }
    }

    fun deleteFromCart(athlId: Int) {
        viewModelScope.launch {
            cartRepository.deleteById(athlId)
        }
    }

    fun decrementItemInCart(athlId: Int) {
        viewModelScope.launch {
            athlRepository.getById(athlId)?.let { athl ->
                cartRepository.decrementATHLQuantityOrRemove(athl)
            }
        }
    }

    private fun calculateTotalPrice(items: List<ATHLCartItemUiState>): Double = items.sumOf { item ->
        item.athlPrice * item.quantity
    }
}