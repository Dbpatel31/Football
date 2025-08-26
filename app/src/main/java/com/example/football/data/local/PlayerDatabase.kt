package com.example.football.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.football.data.model.DataEntity

@Database(entities = [DataEntity::class], version = 1, exportSchema = false)
abstract class PlayerDatabase : RoomDatabase() {
    abstract fun playerDao():PlayerDao
}