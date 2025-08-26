package com.example.football.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "player_table")
data class DataEntity (
    @PrimaryKey val id:Int,
    val position:String,
    val nationalTeam:String,
    val name:String
)


