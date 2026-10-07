package com.neelam.devmateai.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neelam.devmateai.domain.repository.HomeRepository
import com.neelam.devmateai.domain.usecase.AskAnythingUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class HomeViewModel(val askAnythingUseCase: AskAnythingUseCase) : ViewModel() {


    private val _uiState = MutableStateFlow(HomeUIState())
    val uiState : StateFlow<HomeUIState> = _uiState


    fun onEvent(event : HomeEvent){
       when(event) {
           is HomeEvent.AskAi -> {
               viewModelScope.launch {

                   _uiState.value = _uiState.value.copy(
                       isLoading = true,
                       response = " ",
                       errorMessage = null
                   )
                   val result =     askAnythingUseCase.askAnything(event.question)
                   result.onSuccess { response ->
                       _uiState.value = _uiState.value.copy(
                       isLoading = false,
                       response = response,
                       errorMessage = null
                   )
                  }
                   result.onFailure { exception ->
                       _uiState.value = _uiState.value.copy(
                       isLoading = false,
                       response = " ",
                       errorMessage = exception.message
                   )
                   }
//                   delay(2000.milliseconds)
//                   _uiState.value = _uiState.value.copy(
//                       isLoading = false,
//                       response = " ",
//                       errorMessage = "Error alert"
//                   )
               }
               }


       }

    }
}