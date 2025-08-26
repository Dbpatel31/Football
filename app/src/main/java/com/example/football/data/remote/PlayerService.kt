package com.example.football.data.remote

import com.example.football.data.model.Data
import com.example.football.data.model.DataResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Query


interface PlayerService {

    @GET("teams/1/players")
    suspend fun getPlayers(
        @Query("season") season:Int,
        @Header("Authorization") authorization: String
    ) : DataResponse

}