package com.moras.featureweather.presentation.state

import com.moras.domain.model.Weather

data class WeatherUiState(

    val isLoading: Boolean = false,

    val weather: Weather? = null,

    val cityInput: String = "Bangalore",

    val showSearchDialog: Boolean = false,

    val error: String? = null
)