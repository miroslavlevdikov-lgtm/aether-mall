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

class ATHLDetailsViewModel(
    private val athlRepository: ATHLRepository,
    private val cartRepository: ATHLCartRepository,
) : ViewModel() {
    private val _athlDetailState =
        MutableStateFlow<ATHLDataUiState<ATHL>>(ATHLDataUiState.Initial)
    val athlDetailsState: StateFlow<ATHLDataUiState<ATHL>>
        get() = _athlDetailState.asStateFlow()

    fun observeATHLDetails(athlId: Int) {
        viewModelScope.launch {
            athlRepository.observeById(athlId).collect { athl ->
                _athlDetailState.update {
                    ATHLDataUiState.from(athl)
                }
            }
        }
    }

    fun addATHLToCart() {
        viewModelScope.launch {
            val state = _athlDetailState.value
            if (state is ATHLDataUiState.Populated) {
                cartRepository.incrementATHLQuantityOrAdd(state.data)
            }
        }
    }
}