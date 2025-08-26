package com.example.football.data.model

import com.google.gson.annotations.SerializedName

data class Data (

    @SerializedName("id"            ) var id           : Int?    = null,
    @SerializedName("position"      ) var position     : String? = null,
    @SerializedName("national_team" ) var nationalTeam : String? = null,
    @SerializedName("height"        ) var height       : String? = null,
    @SerializedName("weight"        ) var weight       : String? = null,
    @SerializedName("birth_date"    ) var birthDate    : String? = null,
    @SerializedName("age"           ) var age          : String? = null,
    @SerializedName("name"          ) var name         : String? = null,
    @SerializedName("first_name"    ) var firstName    : String? = null,
    @SerializedName("last_name"     ) var lastName     : String? = null

)