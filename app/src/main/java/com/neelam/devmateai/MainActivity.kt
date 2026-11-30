
package com.neelam.devmateai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.neelam.devmateai.ui.navigation.AppNavigation
import com.neelam.devmateai.ui.screens.getstarted.GetStartedContent
import com.neelam.devmateai.ui.screens.splash.SplashContent
import com.neelam.devmateai.ui.theme.DevMateAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DevMateAITheme {
                AppNavigation()
            }
        }
    }
}