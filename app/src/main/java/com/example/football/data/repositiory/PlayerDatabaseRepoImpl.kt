package com.example.football.data.repositiory

import com.example.football.data.local.PlayerDao
import com.example.football.data.local.PlayerDatabase
import com.example.football.data.model.DataEntity
import com.example.football.domain.repository.PlayerDatabaseRepo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PlayerDatabaseRepoImpl @Inject constructor(
    private val dao:PlayerDao
) : PlayerDatabaseRepo{
    override suspend fun insertPlayer(data: List<DataEntity>) = dao.insert(data)

    override fun getAllPlayers(): Flow<List<DataEntity>> = dao.getAllPlayers()

}