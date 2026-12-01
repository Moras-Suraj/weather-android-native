package com.moras.data.remote.api

import retrofit2.http.Query
import com.moras.data.remote.dto.WeatherResponse
import retrofit2.http.GET

interface WeatherApi {

    @GET("weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String
    ): WeatherResponse
}