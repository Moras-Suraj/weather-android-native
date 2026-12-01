package com.moras.data.repository

import com.moras.data.local.dao.WeatherDao
import com.moras.data.local.mapper.toDomain
import com.moras.data.local.mapper.toEntity
import com.moras.data.remote.api.WeatherApi
import com.moras.data.remote.mapper.toDomain
import com.moras.domain.model.Weather
import com.moras.domain.repo.WeatherRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import com.moras.domain.result.Result

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
    private val dao: WeatherDao
) : WeatherRepository {

    override suspend fun getCurrentWeather(city: String): Result<Weather> {

        try {

            val response = api.getWeather(
                city,
                "53a09bfa09cd16745045456b26bb3dab"
            )

            dao.insert(response.toDomain().toEntity())

            return Result.Success(response.toDomain())

        } catch (e: Exception) {

            val cachedData =
                dao.observeWeather(city).first()

            if (cachedData != null) {
                return Result.Success(cachedData.toDomain())
            }
            return Result.Error(e.message.toString())
        }
    }

    override fun observeWeather(
        city: String
    ): Flow<Weather> {

        return dao.observeWeather(city)
            .filterNotNull()
            .map { it.toDomain() }
    }
}