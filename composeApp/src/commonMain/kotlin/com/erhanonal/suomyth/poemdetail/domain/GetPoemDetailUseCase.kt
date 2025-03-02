package com.erhanonal.suomyth.poemdetail.domain

import com.erhanonal.suomyth.poemdetail.data.PoemDetailRepository
import kotlinx.coroutines.flow.Flow

class GetPoemDetailUseCase(
    private val poemRepository: PoemDetailRepository
) {
    // Fetch poem details from the repository
    operator fun invoke(id: String): Flow<PoemDetailModel> =
        poemRepository.getPoemDetail(id)
}
