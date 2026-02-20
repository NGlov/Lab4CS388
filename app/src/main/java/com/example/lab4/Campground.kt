package com.example.lab4

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CampgroundResponse(
    @SerialName("data")
    val campgrounds: List<Campground>?
)

@Serializable
data class Campground(
    @SerialName("name")
    val name: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("images")
    val images: List<CampgroundImage>?,
    @SerialName("latitude")
    val latitude: String?,
    @SerialName("longitude")
    val longitude: String?
) : java.io.Serializable

@Serializable
data class CampgroundImage(
    @SerialName("url")
    val url: String?
) : java.io.Serializable
