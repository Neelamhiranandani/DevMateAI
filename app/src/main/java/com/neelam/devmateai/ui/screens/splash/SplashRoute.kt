package com.neelam.devmateai.ui.screens.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay

@Composable
fun SplashRoute(
    onSplashFinished: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(2500)
        onSplashFinished()
    }
    SplashContent()
}