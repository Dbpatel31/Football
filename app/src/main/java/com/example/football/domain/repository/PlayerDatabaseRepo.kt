package com.example.football.domain.repository

import com.example.football.data.model.DataEntity
import kotlinx.coroutines.flow.Flow

interface PlayerDatabaseRepo {

    suspend fun insertPlayer(data: List<DataEntity>)
    fun getAllPlayers():Flow<List<DataEntity>>

}