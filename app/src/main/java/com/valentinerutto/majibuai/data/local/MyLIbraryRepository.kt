package com.valentinerutto.majibuai.data.local

import kotlinx.coroutines.flow.Flow

class MyLIbraryRepository(
    private val dao: SavedAnswerDao,
) {
        fun getAllSavedAnswers(): Flow<List<SavedAnswerEntity>> {        TODO("Not yet implemented")
        }
    fun getSavedAnswerById(id: String): Flow<SavedAnswerEntity?> {        TODO("Not yet implemented")
    }
    fun searchSavedAnswers(query: String): Flow<List<SavedAnswerEntity>> {        TODO("Not yet implemented")
    }
    fun getSavedAnswersCount(): Flow<Int> {
        TODO("Not yet implemented")
    }

    suspend fun saveAnswer(answer: SavedAnswerEntity) {}
    suspend fun toggleFavorite(id: String) {}
    suspend fun updateAnswer(answer: SavedAnswerEntity) {}
    suspend fun deleteAnswer(id: String) {}
    suspend fun deleteAllAnswers() {}

}