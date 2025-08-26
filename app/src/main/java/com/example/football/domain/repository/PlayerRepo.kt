package com.example.football.domain.repository

import com.example.football.data.model.Data
import com.example.football.data.model.DataResponse

interface PlayerRepo {
    suspend fun fetchPlayer():List<Data>
}