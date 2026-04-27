package com.aethermall.app.ui.state

sealed class ATHLDataUiState<out T> {

    object Initial : ATHLDataUiState<Nothing>()
    object Empty : ATHLDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : ATHLDataUiState<T>()

    companion object {

        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): ATHLDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}