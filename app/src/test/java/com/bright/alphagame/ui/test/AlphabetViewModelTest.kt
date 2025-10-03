package com.bright.alphagame.ui.test

import com.bright.alphagame.ui.AlphabetViewModel
import org.junit.Before
import org.junit.Test

class AlphabetViewModelTest {
    private lateinit var viewModel: AlphabetViewModel

    @Before
    fun setup() {
        viewModel = AlphabetViewModel()
    }
    //...

    @Test
    fun testInitialUiState() {
        val uiState = viewModel.alphabetUiState.value
        assert(uiState.currentChar == 'A')
        assert(uiState.currentWord == "Alpha")
        assert(!uiState.isLoading)
        assert(!uiState.isError)
    }

    @Test
    fun testNextAlphabet() {
        viewModel.getNextAlphabet()
        val uiState = viewModel.alphabetUiState.value
        assert(uiState.currentChar == 'B')
        assert(uiState.currentWord == "Bravo")
        assert(!uiState.isLoading)
        assert(!uiState.isError)
    }

    @Test
    fun testCompletedAlphabet() {
        repeat(25) {
            viewModel.getNextAlphabet()
        }
        val uiState = viewModel.alphabetUiState.value
        assert(uiState.isCompleted)
        assert(!uiState.isLoading)
        assert(!uiState.isError)
    }
}