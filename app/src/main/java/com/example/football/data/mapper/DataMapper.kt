package com.example.football.data.mapper

import com.example.football.data.model.Data
import com.example.football.data.model.DataEntity

fun Data.toEntity() = DataEntity(
    id = id!!,
    name = name!!,
    position = position!!,
    nationalTeam = nationalTeam!!
)

fun DataEntity.toData() = Data(
    id = id,
    name = name,
    position = position,
    nationalTeam = nationalTeam
)