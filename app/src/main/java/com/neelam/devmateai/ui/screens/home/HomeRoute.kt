package com.neelam.devmateai.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.neelam.devmateai.data.repository.HomeRepositoryImpl
import com.neelam.devmateai.domain.usecase.AskAnythingUseCase

@Composable
fun HomeRoute() {

    val repository = HomeRepositoryImpl()
    val askAnythingUseCase  = AskAnythingUseCase(repository)
    val factory = HomeViewModelFactory(askAnythingUseCase)

    val viewModel : HomeViewModel = viewModel(factory = factory)

    val uiState by viewModel.uiState.collectAsState()

    HomeContent(uiState.isLoading ,uiState.response,uiState.errorMessage, onEvent = { event ->
        viewModel.onEvent(event)
    })


}

@Preview(showBackground = true)
@Composable
fun HomeRoutePreview() {
    HomeRoute()
}

