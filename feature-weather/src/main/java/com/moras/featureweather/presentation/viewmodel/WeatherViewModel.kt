package com.moras.featureweather.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moras.domain.usecase.GetCurrentWeatherUseCase
import com.moras.featureweather.presentation.state.WeatherUiState
import dagger.hilt.android.lifecycle.HiltViewModel;
import jakarta.inject.Inject;
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class WeatherViewModel @Inject
constructor(
    private val getCurrentWeather: GetCurrentWeatherUseCase
) : ViewModel() {

    private val _state =
        MutableStateFlow<WeatherUiState>(
            WeatherUiState()
        )

    val state = _state.asStateFlow()


    init {
        loadWeather("Bangalore")
    }

    fun loadWeather(
        city: String
    ) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    showSearchDialog = false
                )
            }
            runCatching {
                getCurrentWeather(city)
            }.onSuccess { weather ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        weather = weather
                    )
                }
            }.onFailure { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = error.message
                    )
                }
            }
        }
    }

    fun openSearchDialog() {
        _state.update {
            it.copy(
                showSearchDialog = true
            )
        }
    }

    fun onCityChanged(
        city: String
    ) {
        _state.update {
            it.copy(
                cityInput = city
            )
        }
    }

    fun searchWeather(
        city: String
    ) {

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                )
            }

            val weather =
                getCurrentWeather(city)

            _state.update {

                it.copy(
                    weather = weather,
                    isLoading = false,
                    showSearchDialog = false
                )
            }
        }
    }
}