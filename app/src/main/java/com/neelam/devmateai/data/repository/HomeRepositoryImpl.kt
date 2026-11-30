package com.neelam.devmateai.data.repository

import android.util.Log
import com.neelam.devmateai.BuildConfig
import com.neelam.devmateai.data.remote.RetrofitInstance
import com.neelam.devmateai.data.remote.model.Content
import com.neelam.devmateai.data.remote.model.GeminiRequest
import com.neelam.devmateai.data.remote.model.Part
import com.neelam.devmateai.domain.repository.HomeRepository
import retrofit2.HttpException

class HomeRepositoryImpl : HomeRepository {

    override suspend fun askAnything(question: String): Result<String> {

        val part = Part(
            text = question
        )

        val content = Content(
            parts = listOf(part)
        )

        val request = GeminiRequest(
            contents = listOf(content)
        )

        return try {

            val response = RetrofitInstance.api.askSomething(
                "gemini-3.5-flash-lite",
                BuildConfig.GEMINI_API_KEY,
                request
            )
            Log.d("GeminiResponse", response.toString())

            val answer = response
                .candidates
                .firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text

            if (answer != null) {
                Result.success(answer)
            } else {
                Result.failure(Exception("No answer received"))
            }

        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()

            Result.failure(
                Exception(errorBody ?: "HTTP ${e.code()}")
            )
        }
        catch (e: Exception) {
            Result.failure(e)
        }
    }
}