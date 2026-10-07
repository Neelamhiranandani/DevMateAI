package com.neelam.devmateai.ui.screens.home


sealed interface HomeEvent {

    data class AskAi(val question: String) : HomeEvent
}