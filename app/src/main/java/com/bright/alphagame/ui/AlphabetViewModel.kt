package com.bright.alphagame.ui

import androidx.lifecycle.ViewModel
import com.bright.alphagame.data.AlphabetData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AlphabetViewModel: ViewModel() {
    private val alphabets = AlphabetData.alphabets
    private val _alphabetUiState = MutableStateFlow(
        AlphabetUiState(
            currentChar = alphabets.first().first,
            currentWord = alphabets.first().second,
            isLoading = false,
            isError = false,
            isCompleted = false
        )
    )
    val alphabetUiState = _alphabetUiState.asStateFlow()

    fun getNextAlphabet() {
        val currentIndex = alphabets.indexOf(_alphabetUiState.value.currentChar to _alphabetUiState.value.currentWord)
        if (currentIndex < alphabets.size - 1) {
            val nextAlphabet = alphabets[currentIndex + 1]
            _alphabetUiState.update {
                it.copy(
                    currentChar = nextAlphabet.first,//Char
                    currentWord = nextAlphabet.second,//String
                    isLoading = false,
                    isError = false,
                    isCompleted = false
                )
            }
        } else {
            if (currentIndex == alphabets.size - 1) {
                _alphabetUiState.update {
                    it.copy(
                        isCompleted = false,
                        isLoading = false,
                        isError = false,
                        currentChar = alphabets.first().first,
                        currentWord = alphabets.first().second,
                    )
                }
            }
        }
        if (currentIndex == alphabets.size - 2) {
            _alphabetUiState.update {
                it.copy(
                    isCompleted = true,
                    isLoading = false,
                    isError = false,
                )
            }
        }
    }
}