package com.aethermall.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aethermall.app.data.entity.ATHLOrderEntity
import com.aethermall.app.data.repository.ATHLOrderRepository
import com.aethermall.app.ui.state.ATHLDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ATHLOrderViewModel(
    private val orderRepository: ATHLOrderRepository,
) : ViewModel() {
    private val _ordersState =
        MutableStateFlow<ATHLDataUiState<List<ATHLOrderEntity>>>(ATHLDataUiState.Initial)
    val ordersState: StateFlow<ATHLDataUiState<List<ATHLOrderEntity>>>
        get() = _ordersState.asStateFlow()

    init {
        observeOrders()
    }

    private fun observeOrders() {
        viewModelScope.launch {
            orderRepository.observeAll().collect { orders ->
                _ordersState.update { ATHLDataUiState.from(orders) }
            }
        }
    }

    fun deleteOrder(orderNumber: String) {
        viewModelScope.launch {
            orderRepository.deleteByNumber(orderNumber)
        }
    }
}