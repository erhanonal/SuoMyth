package com.erhanonal.suomyth.poemlist.domain

import com.erhanonal.suomyth.poemlist.data.PoemListRepository
import kotlinx.coroutines.flow.Flow


class GetPoemListUseCase(
    private val poemRepository: PoemListRepository
) {
    // Fetch poems from the repository
    operator fun invoke(): Flow<List<PoemModel>> = poemRepository.getPoems()
}
