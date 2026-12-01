package com.moras.data.local.mapper

import com.moras.data.local.entity.WeatherEntity
import com.moras.domain.model.Weather

fun WeatherEntity.toDomain(): Weather {
    return Weather(
        city = city,
        temperature = temperature,
        humidity = humidity,
        description = description,
        icon = icon
    )
}

fun Weather.toEntity(): WeatherEntity {
    return WeatherEntity(
        city = city,
        temperature = temperature,
        humidity = humidity,
        description = description,
        icon = icon,
        updatedAt = 0//TODO should be a timestamp the row is updated to DB
    )
}
