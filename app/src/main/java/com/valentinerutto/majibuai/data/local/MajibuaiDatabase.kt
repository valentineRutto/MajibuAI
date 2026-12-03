package com.valentinerutto.majibuai.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

abstract class MajibuaiDatabase: RoomDatabase() {

        companion object Companion {
            @Volatile
            private var INSTANCE: MajibuaiDatabase? = null


            fun getDatabase(context: Context): MajibuaiDatabase {

                return INSTANCE ?: synchronized(this) {
                    val instance = Room.databaseBuilder(
                        context.applicationContext, MajibuaiDatabase::class.java, "majibuai_database"
                    )
                        .allowMainThreadQueries()
                        .fallbackToDestructiveMigration(false).build()
                    INSTANCE = instance
                    instance
                }
            }
          }
}