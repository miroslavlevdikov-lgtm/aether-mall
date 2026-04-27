package com.aethermall.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aethermall.app.data.repository.ATHLCartRepository
import com.aethermall.app.ui.state.ATHLDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ATHLAppViewModel(
    private val cartRepository: ATHLCartRepository,
) : ViewModel() {
    private val _cartPopulatedState =
        MutableStateFlow<ATHLDataUiState<Unit>>(ATHLDataUiState.Initial)
    val cartPopulatedState: StateFlow<ATHLDataUiState<Unit>>
        get() = _cartPopulatedState.asStateFlow()

    private val _itemsInCartState = MutableStateFlow<Int>(0)
    val itemsInCartState: StateFlow<Int>
        get() = _itemsInCartState.asStateFlow()

    init {
        observeCart()
    }

    private fun observeCart() {
        viewModelScope.launch {
            cartRepository.observeAll().collect { items ->
                _cartPopulatedState.update {
                    if (items.isNotEmpty()) {
                        ATHLDataUiState.Populated(Unit)
                    } else {
                        ATHLDataUiState.Empty
                    }
                }
                _itemsInCartState.update { items.sumOf { it.quantity } }
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.deleteAll()
        }
    }
}