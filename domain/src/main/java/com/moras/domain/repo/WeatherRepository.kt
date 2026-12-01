package com.moras.domain.repo

import com.moras.domain.model.Weather
import kotlinx.coroutines.flow.Flow
import com.moras.domain.result.Result

interface WeatherRepository {

    suspend fun getCurrentWeather(
        city: String
    ): Result<Weather>

    fun observeWeather(
        city: String
    ): Flow<Weather>
}