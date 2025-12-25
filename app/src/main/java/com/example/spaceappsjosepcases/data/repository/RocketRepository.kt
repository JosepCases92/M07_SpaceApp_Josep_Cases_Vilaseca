package com.example.spaceappsjosepcases.data.repository

import com.example.spaceappsjosepcases.data.local.RocketDao
import com.example.spaceappsjosepcases.data.local.RocketEntity
import com.example.spaceappsjosepcases.data.model.Rocket
import com.example.spaceappsjosepcases.data.remote.SpaceXApi

class RocketRepository(
    private val api: SpaceXApi,
    private val dao: RocketDao
) {

    suspend fun getRockets(): List<RocketEntity> {
        return try {

            val rocketsFromApi = api.getRockets()

            val entities = rocketsFromApi.map { it.toEntity() }

            dao.clearAll()
            dao.insertAll(entities)

            entities
        } catch (e: Exception) {
            dao.getAllRockets()
        }
    }
}


private fun Rocket.toEntity(): RocketEntity {
    return RocketEntity(
        id = id,
        name = name,
        active = active,
        firstFlight = firstFlight,
        country = country,
        company = company,
        description = description,
        successRatePct = successRatePct,
        costPerLaunch = costPerLaunch,
        imageUrl = flickrImages.firstOrNull(),
        wikipedia = wikipedia
    )
}
