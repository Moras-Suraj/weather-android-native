package com.moras.domain.usecase

import com.moras.domain.model.Weather
import com.moras.domain.repo.WeatherRepository
import jakarta.inject.Inject
import com.moras.domain.result.Result

class GetCurrentWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {

    suspend operator fun invoke(
        city: String
    ): Result<Weather> {
        return repository.getCurrentWeather(city)
    }
}