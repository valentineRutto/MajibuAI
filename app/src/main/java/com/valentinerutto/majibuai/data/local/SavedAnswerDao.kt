package com.valentinerutto.majibuai.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedAnswerDao {

    // Save a new answer or update an existing one
    @Upsert
    suspend fun saveAnswer(answer: SavedAnswerEntity)

    // Get all saved answers, newest first
    @Query("""
        SELECT * FROM saved_answers
        ORDER BY createdAt DESC
    """)
    fun getAllSavedAnswers(): Flow<List<SavedAnswerEntity>>

    // Get a single saved answer
    @Query("""
        SELECT * FROM saved_answers
        WHERE id = :id
        LIMIT 1
    """)
    fun getSavedAnswerById(id: String): Flow<SavedAnswerEntity?>

    // Get answers belonging to a conversation
    @Query("""
        SELECT * FROM saved_answers
        WHERE conversationId = :conversationId
        ORDER BY createdAt DESC
    """)
    fun getAnswersByConversation(
        conversationId: String
    ): Flow<List<SavedAnswerEntity>>

    // Search saved questions, answers and titles
    @Query("""
        SELECT * FROM saved_answers
        WHERE question LIKE '%' || :query || '%'
        OR answer LIKE '%' || :query || '%'
        OR title LIKE '%' || :query || '%'
        ORDER BY createdAt DESC
    """)
    fun searchSavedAnswers(query: String): Flow<List<SavedAnswerEntity>>

    // Get favorite answers
    @Query("""
        SELECT * FROM saved_answers
        WHERE isFavorite = 1
        ORDER BY createdAt DESC
    """)
    fun getFavoriteAnswers(): Flow<List<SavedAnswerEntity>>

    // Toggle favorite status
    @Query("""
        UPDATE saved_answers
        SET isFavorite = NOT isFavorite
        WHERE id = :id
    """)
    suspend fun toggleFavorite(id: String)

    // Update an answer
    @Update
    suspend fun updateAnswer(answer: SavedAnswerEntity)

    // Delete a specific answer
    @Query("""
        DELETE FROM saved_answers
        WHERE id = :id
    """)
    suspend fun deleteAnswer(id: String)

    // Delete all saved answers
    @Query("DELETE FROM saved_answers")
    suspend fun deleteAllAnswers()

    // Get total number of saved answers
    @Query("SELECT COUNT(*) FROM saved_answers")
    fun getSavedAnswersCount(): Flow<Int>

    @Query("""
    SELECT EXISTS(
        SELECT 1 FROM saved_answers
        WHERE question = :question
        AND answer = :answer
    )
""")
    suspend fun answerExists(
        question: String,
        answer: String
    ): Boolean
}