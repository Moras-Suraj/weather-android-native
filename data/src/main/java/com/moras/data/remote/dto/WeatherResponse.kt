package com.moras.data.remote.dto

data class WeatherResponse(
    val name: String,
    val weather: List<WeatherDto>,
    val main: MainDto
)

data class WeatherDto(
    val main: String,
    val description: String,
    val icon: String
)
data class MainDto(
    val temp: Double,
    val humidity: Int,
    val pressure: Int
)
