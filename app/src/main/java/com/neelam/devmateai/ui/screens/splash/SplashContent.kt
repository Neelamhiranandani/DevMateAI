package com.neelam.devmateai.ui.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neelam.devmateai.R
import com.neelam.devmateai.ui.theme.SplashBackground
import com.neelam.devmateai.ui.theme.SplashPurple
import com.neelam.devmateai.ui.theme.SplashViolet
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

@Composable
fun SplashContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        SplashBackground,
                        SplashPurple,
                        SplashViolet,
                        SplashBackground
                    )
                )
            )
    ) {
        // Decorative purple shapes
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(180.dp)
                .clip(RoundedCornerShape(bottomStart = 140.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF241044),
                            Color(0xFF482080),
                            Color(0xFF7138D4)
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .size(200.dp)
                .clip(RoundedCornerShape(topEnd = 150.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF7138D4),
                            Color(0xFF241044)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.weight(0.8f))

            // App logo
            Image(
                painter = painterResource(id = R.drawable.devmate_logo),
                contentDescription = "DevMate AI logo",
                modifier = Modifier.size(164.dp)
            )

            Spacer(modifier = Modifier.height(22.dp))

            // App name
            Text(
                text = "DevMate AI",
                fontSize = 46.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Tagline
            Text(
                text = "Your AI Developer Assistant",
                fontSize = 23.sp,
                color = Color(0xFFC5B7F5),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(82.dp))

            // Page indicators
            androidx.compose.foundation.layout.Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(31.dp)
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFF9B62FF))
                )

                Box(
                    modifier = Modifier
                        .width(25.dp)
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFF55408F))
                )

                Box(
                    modifier = Modifier
                        .width(25.dp)
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFF302454))
                )
            }

            Spacer(modifier = Modifier.weight(0.55f))

            // Bottom text
            Text(
                text = "A smarter way to build",
                fontSize = 17.sp,
                color = Color(0xFFB9ACED),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(95.dp))
        }
    }
}
