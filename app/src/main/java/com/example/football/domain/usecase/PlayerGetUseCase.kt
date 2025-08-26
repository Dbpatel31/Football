package com.example.football.domain.usecase

import com.example.football.data.model.DataEntity
import com.example.football.domain.repository.PlayerDatabaseRepo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PlayerGetUseCase @Inject constructor(
    private val repo: PlayerDatabaseRepo
) {
     operator fun invoke(): Flow<List<DataEntity>> = repo.getAllPlayers()
}