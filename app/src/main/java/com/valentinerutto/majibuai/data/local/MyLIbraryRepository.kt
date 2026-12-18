package com.valentinerutto.majibuai.data.local

import kotlinx.coroutines.flow.Flow
import java.util.UUID

class MyLIbraryRepository(
    private val dao: SavedAnswerDao,
) {
        fun getAllSavedAnswers(): Flow<List<SavedAnswerEntity>> {
            return dao.getAllSavedAnswers()
        }


    fun getSavedAnswerById(id: String): Flow<SavedAnswerEntity?> {        TODO("Not yet implemented")
    }
    fun searchSavedAnswers(query: String): Flow<List<SavedAnswerEntity>> {        TODO("Not yet implemented")
    }
    fun getSavedAnswersCount(): Flow<Int> {
        TODO("Not yet implemented")
    }

    suspend fun saveAnswer(
        question: String,
        answer: String,
        category: String? = null,
    ) {
        if (question.isBlank() || answer.isBlank()) return

        val alreadySaved = dao.answerExists(question, answer)

        if (alreadySaved) return

        val answer = SavedAnswerEntity(
            id = UUID.randomUUID().toString(),
            question = question,
            answer = answer,
            category = category?.trim()?.takeIf { it.isNotEmpty() },
        )

        dao.saveAnswer(answer)

    }

    fun getFavoriteAnswers(): Flow<List<SavedAnswerEntity>> {
        return dao.getFavoriteAnswers()
    }

    suspend fun toggleFavorite(id: String) {
        dao.toggleFavorite(id)
    }

    suspend fun updateAnswer(answer: SavedAnswerEntity) {}

    suspend fun deleteAllAnswers() {}
    suspend fun deleteAnswer(id: String) {
        dao.deleteAnswer(id)
    }
}
