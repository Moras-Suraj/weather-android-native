package com.moras.domain.repo

import com.moras.domain.model.Weather
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {

    suspend fun getCurrentWeather(
        city: String
    ): Weather

    fun observeWeather(
        city: String
    ): Flow<Weather>
}