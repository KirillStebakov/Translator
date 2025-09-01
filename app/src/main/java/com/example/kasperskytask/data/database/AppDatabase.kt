package com.example.kasperskytask.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [WordDb::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
}