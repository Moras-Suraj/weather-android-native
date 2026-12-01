package com.moras.domain.model

data class Weather(
    val city: String,
    val temperature: Double,
    val humidity: Int,
    val description: String,
    val icon: String
)