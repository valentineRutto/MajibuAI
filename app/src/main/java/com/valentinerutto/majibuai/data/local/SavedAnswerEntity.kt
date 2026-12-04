package com.valentinerutto.majibuai.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_answers")
data class SavedAnswerEntity(
    @PrimaryKey
    val id: String,

    val title: String? = null,
    val question: String,
    val answer: String,

    val category: String? = null,
    val conversationId: String? = null,

    val isFavorite: Boolean = false,

    val createdAt: Long = System.currentTimeMillis()
)