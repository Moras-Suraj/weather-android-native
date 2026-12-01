package com.moras.data.remote.mapper

import com.moras.data.remote.dto.WeatherResponse
import com.moras.domain.model.Weather
import kotlin.collections.first

fun WeatherResponse.toDomain() = Weather(
    city = name,
    temperature = main.temp,
    humidity = main.humidity,
    description = weather.first().description,
    icon = weather.first().icon
)