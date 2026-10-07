package com.neelam.devmateai.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.neelam.devmateai.domain.usecase.AskAnythingUseCase

class HomeViewModelFactory(val askAnythingUseCase: AskAnythingUseCase) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(askAnythingUseCase) as T
        } else {
            return throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}