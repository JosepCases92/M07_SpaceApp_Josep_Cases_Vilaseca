package com.example.spaceappsjosepcases.data.model

import com.google.gson.annotations.SerializedName

data class Rocket(
    @SerializedName("id")
    val id: String,

    @SerializedName("name")
    val name: String,

    @SerializedName("active")
    val active: Boolean,

    @SerializedName("first_flight")
    val firstFlight: String,

    @SerializedName("country")
    val country: String,

    @SerializedName("company")
    val company: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("success_rate_pct")
    val successRatePct: Int,

    @SerializedName("cost_per_launch")
    val costPerLaunch: Long,

    @SerializedName("flickr_images")
    val flickrImages: List<String>,

    @SerializedName("wikipedia")
    val wikipedia: String?
)