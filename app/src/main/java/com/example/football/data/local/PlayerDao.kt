package com.example.football.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.football.data.model.DataEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(player:List<DataEntity>)

    @Query("SELECT * FROM player_table")
    fun getAllPlayers(): Flow<List<DataEntity>>
}