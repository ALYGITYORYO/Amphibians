package com.aly_yoryo.amphibians.model
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
//serializar el json conforme lo que se pide

@Serializable
data class Amphibian(
    val name: String,
    val type: String,
    val description: String,
    @SerialName("img_src") val imgSrc: String
)