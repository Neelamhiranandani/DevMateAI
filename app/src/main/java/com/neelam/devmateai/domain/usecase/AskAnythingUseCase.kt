package com.neelam.devmateai.domain.usecase

import com.neelam.devmateai.domain.repository.HomeRepository


class AskAnythingUseCase(val homeRepository: HomeRepository) {

    suspend fun askAnything(question :String): Result<String>{
        return homeRepository.askAnything(question)
    }
}