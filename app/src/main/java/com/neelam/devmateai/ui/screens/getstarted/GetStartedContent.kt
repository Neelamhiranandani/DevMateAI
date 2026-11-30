
package com.neelam.devmateai.ui.screens.getstarted

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neelam.devmateai.R
import com.neelam.devmateai.ui.theme.*

@Composable
fun GetStartedContent(onGetStartedClick : () -> Unit) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        GetStartedBackgroundTop,
                        GetStartedBackgroundCenter,
                        GetStartedBackgroundBottom
                    )
                )
            )
    ) {

        // Bottom Wave
        Canvas(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(120.dp)
        ) {
            val wavePath = Path().apply {

                moveTo(0f, 0f)

                cubicTo(
                    size.width * 0.18f,
                    size.height * 0.12f,
                    size.width * 0.28f,
                    size.height * 0.72f,
                    size.width * 0.5f,
                    size.height * 0.82f
                )

                cubicTo(
                    size.width * 0.72f,
                    size.height * 0.72f,
                    size.width * 0.82f,
                    size.height * 0.12f,
                    size.width,
                    0f
                )

                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }

            drawPath(
                path = wavePath,
                color = Color(0xFFEAE2FF)
            )
        }

        // Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(64.dp))

            // AI for Developers Badge
            Box(
                modifier = Modifier
                    .align(Alignment.End)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFFECE5FF))
                    .padding(
                        horizontal = 16.dp,
                        vertical = 9.dp
                    )
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "✦",
                        fontSize = 20.sp,
                        color = GetStartedPurple
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "AI for Developers",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = GetStartedPurple
                    )
                }
            }

            // Coding Illustration
            Spacer(modifier = Modifier.height(30.dp))
            Image(
                painter = painterResource(
                    id = R.drawable.devmate_logo
                ),
                contentDescription = "AI Coding Laptop Illustration",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(270.dp),
                contentScale = ContentScale.Fit
            )

            // Heading
            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Your Coding Journey,",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = GetStartedText,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Smarter.",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = GetStartedPurple,
                textAlign = TextAlign.Center
            )

            // Description
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Ask questions, understand concepts\nand build your coding skills with\nyour AI companion.",
                fontSize = 16.sp,
                lineHeight = 23.sp,
                color = GetStartedSubText,
                textAlign = TextAlign.Center
            )

            // Flexible Space
            Spacer(modifier = Modifier.weight(1f))

            // Get Started Button
            Button(
                onClick = {
                    onGetStartedClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GetStartedPurple
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Get Started",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Image(
                        painter = painterResource(
                            id = R.drawable.outline_arrow_forward_24
                        ),
                        contentDescription = "Arrow",
                        modifier = Modifier.size(20.dp),
                        colorFilter = ColorFilter.tint(Color.White)
                    )
                }
            }

            // Bottom Tagline
            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Learn · Build · Grow",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = GetStartedViolet
            )

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}


// Coding Illustration

