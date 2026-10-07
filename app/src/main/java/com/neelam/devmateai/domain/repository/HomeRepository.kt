package com.neelam.devmateai.domain.repository

interface  HomeRepository {

    suspend fun askAnything(question : String) : Result<String>
}
