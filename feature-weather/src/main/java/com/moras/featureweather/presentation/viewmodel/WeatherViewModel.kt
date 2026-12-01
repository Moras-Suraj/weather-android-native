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
import com.moras.domain.result.Result
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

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

    private val _events = MutableSharedFlow<String>()
    val events = _events.asSharedFlow()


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
            }.onSuccess { result ->
                when (result){
                    is Result.Success -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                showSearchDialog = false,
                                weather = result.data
                            )
                        }
                    }

                    is Result.Error -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                showSearchDialog = false,
                            )
                        }
                        _events.emit("Searching Failed for $city")
                    }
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
}