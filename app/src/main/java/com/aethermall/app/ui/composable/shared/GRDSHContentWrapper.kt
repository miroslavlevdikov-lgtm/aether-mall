package com.aethermall.app.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.aethermall.app.ui.state.ATHLDataUiState

@Composable
fun <T> GRDSHContentWrapper(
    modifier: Modifier = Modifier,
    dataState: ATHLDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is ATHLDataUiState.Populated -> {
                dataPopulated()
            }

            ATHLDataUiState.Empty -> {
                dataEmpty()
            }

            ATHLDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}