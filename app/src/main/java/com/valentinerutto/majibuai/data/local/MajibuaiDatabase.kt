package com.valentinerutto.majibuai.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        SavedAnswerEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class MajibuaiDatabase : RoomDatabase() {

    abstract fun savedAnswerDao(): SavedAnswerDao

    companion object {

        @Volatile
        private var INSTANCE: MajibuaiDatabase? = null

        fun getDatabase(context: Context): MajibuaiDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    MajibuaiDatabase::class.java,
                    "majibuai_database"
                )
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}