package com.bright.alphagame.ui

data class AlphabetUiState(
    val currentChar: Char,
    val currentWord: String,
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val isCompleted: Boolean = false
)
