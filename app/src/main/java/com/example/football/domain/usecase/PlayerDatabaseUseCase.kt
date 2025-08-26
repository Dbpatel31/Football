package com.example.football.domain.usecase

import com.example.football.data.model.DataEntity
import com.example.football.domain.repository.PlayerDatabaseRepo
import javax.inject.Inject

class PlayerInsertUseCase @Inject constructor(
    private val repo: PlayerDatabaseRepo,

) {
    suspend operator fun invoke(data: List<DataEntity>)= repo.insertPlayer(data)
}