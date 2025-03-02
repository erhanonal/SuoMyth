package com.erhanonal.suomyth.poemlist.data


import com.erhanonal.suomyth.poemlist.domain.PoemModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import suomyth.composeapp.generated.resources.Res
import suomyth.composeapp.generated.resources.kantele

class PoemListRepository {

    fun getPoems(): Flow<List<PoemModel>> = flow {
        val poems = listOf(
            PoemModel(
                id = "1",
                name = "Väinämöinen",
                image = Res.drawable.kantele
            ),
            PoemModel(
                id = "2",
                name = "Lemminkäinen",
                image = Res.drawable.kantele
            ),
            PoemModel(
                id = "3",
                name = "Ilmarinen",
                image = Res.drawable.kantele
            ),
            PoemModel(
                id = "4",
                name = "Louhi",
                image = Res.drawable.kantele
            ),
            PoemModel(
                id = "5",
                name = "Kullervo",
                image = Res.drawable.kantele
            )
        )
        emit(poems)
    }
}
