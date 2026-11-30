
package com.neelam.devmateai.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

import com.neelam.devmateai.ui.theme.HomeBackgroundTop
import com.neelam.devmateai.ui.theme.HomeBackgroundCenter
import com.neelam.devmateai.ui.theme.HomeBackgroundBottom
import com.neelam.devmateai.ui.theme.HomePurple
import com.neelam.devmateai.ui.theme.HomeLightPurple
import com.neelam.devmateai.ui.theme.HomeCard
import com.neelam.devmateai.ui.theme.HomeWhite

@Composable
fun HomeContent(
    isLoading: Boolean,
    response: String,
    errorMessage: String?,
    onEvent: (HomeEvent) -> Unit
) {
    var question by remember { mutableStateOf("") }
    var inputError by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        HomeBackgroundTop,
                        HomeBackgroundCenter,
                        HomeBackgroundBottom
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "◈",
                    color = HomePurple,
                    fontSize = 28.sp
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "DevMate AI",
                    color = HomeWhite,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(65.dp))

            // Greeting
            Text(
                text = "Hi there! 👋",
                color = HomeWhite,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Ask anything, get instant answers, and level up your coding skills.",
                color = HomeLightPurple,
                fontSize = 15.sp,
                lineHeight = 23.sp
            )

            Spacer(modifier = Modifier.height(35.dp))

            // Ask Anything Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = HomeCard
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    OutlinedTextField(
                        value = question,
                        onValueChange = {
                            question = it
                            inputError = ""
                        },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text(
                                text = "Ask anything...",
                                color = HomeLightPurple
                            )
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = HomeWhite,
                            unfocusedTextColor = HomeWhite,
                            cursorColor = HomePurple,
                            focusedBorderColor = HomePurple,
                            unfocusedBorderColor = HomeLightPurple,
                            focusedContainerColor = HomeCard,
                            unfocusedContainerColor = HomeCard
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    if (inputError.isNotEmpty()) {
                        Text(
                            text = inputError,
                            color = MaterialTheme.colorScheme.error,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            if (question.isBlank()) {
                                inputError = "Please enter a question"
                            } else {
                                inputError = ""
                                onEvent(HomeEvent.AskAi(question))
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        enabled = !isLoading,
                        shape = RoundedCornerShape(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HomePurple,
                            contentColor = HomeWhite
                        )
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = HomeWhite,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text(
                                text = "Ask AI  →",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // Response / Error
            if (errorMessage != null || response.isNotBlank()) {
                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth().height(400.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = HomeCard
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ){
                    Text(
                        text = errorMessage ?: response,
                        modifier = Modifier.padding(16.dp),
                        color = HomeWhite,
                        fontSize = 15.sp,
                        lineHeight = 23.sp
                    )}
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Your coding companion, anytime.",
                color = HomeLightPurple,
                fontSize = 13.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeContentPreview() {
    HomeContent(
        isLoading = false,
        response = "",
        errorMessage = null,
        onEvent = {}
    )
}
