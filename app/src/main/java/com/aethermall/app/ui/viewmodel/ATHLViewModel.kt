package com.aethermall.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aethermall.app.data.model.ATHL
import com.aethermall.app.data.repository.ATHLCartRepository
import com.aethermall.app.data.repository.ATHLRepository
import com.aethermall.app.ui.state.ATHLDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ATHLViewModel(
    private val athlRepository: ATHLRepository,
    private val cartRepository: ATHLCartRepository,
) : ViewModel() {
    private val _athlsState = MutableStateFlow<ATHLDataUiState<List<ATHL>>>(ATHLDataUiState.Initial)
    val athlsState: StateFlow<ATHLDataUiState<List<ATHL>>>
        get() = _athlsState.asStateFlow()

    init {
        observeATHLs()
    }

    private fun observeATHLs() {
        viewModelScope.launch {
            athlRepository.observeAll().collect { athls ->
                _athlsState.update { ATHLDataUiState.from(athls) }
            }
        }
    }

    fun addToCart(athlId: Int) {
        viewModelScope.launch {
            val athls = _athlsState.value
            if (athls is ATHLDataUiState.Populated) {
                val athl = athls.data.find { it.id == athlId } ?: return@launch
                cartRepository.incrementATHLQuantityOrAdd(athl)
            }
        }
    }
}