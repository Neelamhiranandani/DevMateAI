package com.neelam.devmateai.ui.screens.home

data class HomeUIState(
    val isLoading : Boolean = false,
    val response : String = "",
    val errorMessage: String? = null
)
