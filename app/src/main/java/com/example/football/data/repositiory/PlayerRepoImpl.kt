package com.example.football.data.repositiory

import com.example.football.data.model.Data
import com.example.football.data.model.DataResponse
import com.example.football.data.remote.PlayerService
import com.example.football.domain.repository.PlayerRepo
import javax.inject.Inject

class PlayerRepoImpl @Inject constructor(
    private val repo : PlayerService
): PlayerRepo {
    override suspend fun fetchPlayer(): List<Data> {

        return  try {

         val response= repo.getPlayers(
             season = 2024,
             authorization = "82796606-adde-4c4b-bb0b-486d3b231795"
         )

        response.data

      }
      catch (e: Exception){
          e.printStackTrace()
          emptyList()
      }
    }

}