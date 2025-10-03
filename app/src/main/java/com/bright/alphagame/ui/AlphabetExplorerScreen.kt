package com.bright.alphagame.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AlphabetExplorerScreen(modifier: Modifier = Modifier) {
    Scaffold { innerPadding->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val alphabetViewModel: AlphabetViewModel = viewModel()
            val alphabetUiState: AlphabetUiState by alphabetViewModel.alphabetUiState.collectAsState()
            Text(
                text = "${alphabetUiState.currentChar} - ${alphabetUiState.currentWord}",
            )
            Button(
                onClick = {
                    alphabetViewModel.getNextAlphabet()
                },
            ) {
                Text(
                    text = "Explore",
                )
            }
            when {
                alphabetUiState.isLoading -> {
                    Text(
                        text = "Loading...",
                    )
                }
                alphabetUiState.isError -> {
                    Text(
                        text = "Error",
                    )
                }
                alphabetUiState.isCompleted -> {
                    Text(
                        text = "Completed",
                    )
                }

            }
        }
    }
}