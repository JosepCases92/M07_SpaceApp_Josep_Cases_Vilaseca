package com.example.spaceappsjosepcases.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rockets")
data class RocketEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val active: Boolean,
    val firstFlight: String,
    val country: String,
    val company: String,
    val description: String,
    val successRatePct: Int,
    val costPerLaunch: Long,
    val imageUrl: String?,
    val wikipedia: String?
)