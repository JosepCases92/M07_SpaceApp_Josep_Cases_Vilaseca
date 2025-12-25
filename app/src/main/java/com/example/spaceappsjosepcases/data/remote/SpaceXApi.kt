package com.example.spaceappsjosepcases.data.remote

import com.example.spaceappsjosepcases.data.model.Rocket
import retrofit2.http.GET

interface SpaceXApi {

    @GET("v4/rockets")
    suspend fun getRockets(): List<Rocket>
}