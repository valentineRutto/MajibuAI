package com.valentinerutto.majibuai.data.local

import kotlinx.coroutines.flow.Flow

interface MyLIbraryRepository {
        fun getAllSavedAnswers(): Flow<List<SavedAnswerEntity>>
        fun getSavedAnswerById(id: String): Flow<SavedAnswerEntity?>
        fun searchSavedAnswers(query: String): Flow<List<SavedAnswerEntity>>
        fun getFavoriteAnswers(): Flow<List<SavedAnswerEntity>>
        fun getSavedAnswersCount(): Flow<Int>

        suspend fun saveAnswer(answer: SavedAnswerEntity)
        suspend fun toggleFavorite(id: String)
        suspend fun updateAnswer(answer: SavedAnswerEntity)
        suspend fun deleteAnswer(id: String)
        suspend fun deleteAllAnswers()

}