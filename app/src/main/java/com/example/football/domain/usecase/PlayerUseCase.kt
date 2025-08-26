package com.example.football.domain.usecase

import com.example.football.data.model.Data
import com.example.football.data.repositiory.PlayerRepoImpl
import com.example.football.domain.repository.PlayerRepo
import javax.inject.Inject

class PlayerUseCase @Inject constructor(
    private val repo: PlayerRepo
) {
    suspend operator fun invoke(): List<Data> = repo.fetchPlayer()
}