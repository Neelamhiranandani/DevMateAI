package com.neelam.devmateai.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun HomeContent(
    isLoading: Boolean,
    response: String,
    errorMessage: String?,
    onEvent: (HomeEvent) -> Unit
) {

    var question by remember { mutableStateOf("") }
    var inputError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "DevMate AI", fontSize = 28.sp, fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(20.dp))

        TextField(value = question, onValueChange = { newText -> question = newText })

        if (inputError.isNotEmpty()) {
            Text(
                text = inputError,
                color = Color.Red,
                fontSize = 14.sp
            )
        }

        if (isLoading) {
            Text(
                text = "loading...", fontSize = 24.sp
            )
        } else if (errorMessage != null) {
            Text(
                text = errorMessage, fontSize = 24.sp
            )
        } else {

            Text(
                text = response, fontSize = 24.sp
            )
        }
        Spacer(modifier = Modifier.height(20.dp))



        Button(
            onClick = {
                if (question.isBlank()) {
                    inputError = "Please enter a question"
                } else {
                    inputError = ""
                    onEvent(HomeEvent.AskAi(question))
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Text("Ask AI", fontSize = 18.sp)
        }
    }
}