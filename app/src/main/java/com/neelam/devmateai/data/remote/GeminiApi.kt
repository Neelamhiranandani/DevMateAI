package com.neelam.devmateai.data.remote

import com.neelam.devmateai.data.remote.model.GeminiRequest
import com.neelam.devmateai.data.remote.model.GeminiResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface GeminiApi {

   // @POST("generateContent")

//    suspend fun askSomething(request : GeminiRequest ,  @Query("key") apiKey: String): GeminiResponse
    @POST("models/{model}:generateContent")
    suspend fun askSomething(
        @Path("model") model: String,
        @Header("x-goog-api-key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse


}