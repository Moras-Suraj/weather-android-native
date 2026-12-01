package com.moras.featureweather.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moras.domain.mapper.kelvinToCelsius
import com.moras.domain.mapper.toWeatherEmoji
import com.moras.domain.model.Weather
import com.moras.featureweather.presentation.state.WeatherUiState
import com.moras.featureweather.presentation.utils.Utility


@Composable
fun WeatherScreen(
    modifier: Modifier,
    state: WeatherUiState,
    onCityChanged: (String) -> Unit,
    searchWeather: (String) -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            state.isLoading -> {
                CircularProgressIndicator()
            }

            state.error != null -> {
                state.error?.let {
                    Text(it)
                }
            }

            state.weather != null -> {
                WeatherHome(
                    state.weather
                )
            }
        }

        if (state.showSearchDialog) {
            SearchCityDialog(
                city = state.cityInput,
                onCityChanged = {
                    onCityChanged(it)
                },
                onSearch = {
                    searchWeather(state.cityInput)
                },
                onDismiss = {
                    //do nothing or reset the UI state to default weather
                }
            )
        }
    }
}

@Composable
fun WeatherHome(weather: Weather?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE1E1E1)),
        contentAlignment = Alignment.TopCenter
    ) {

        Column {

            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                text = Utility.getCurrentDateTime(),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                style =
                    MaterialTheme.typography.headlineSmall
            )


            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFD6EDFF)
                )
            ) {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Text(
                        text = weather?.icon?.toWeatherEmoji().orEmpty(),
                        fontSize = 48.sp
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "\uD83D\uDCCD ${weather?.city.orEmpty()}",
                        style =
                            MaterialTheme.typography.headlineSmall
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "\uD83C\uDF21\uFE0F ${weather?.temperature?.kelvinToCelsius()}",
                        style =
                            MaterialTheme.typography.displaySmall
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text =
                            "\uD83D\uDCA7 Humidity: ${weather?.humidity}%"
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )
                    Text(
                        text = weather?.description.orEmpty(),
                        style =
                            MaterialTheme.typography.bodyLarge
                    )

                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherCardPreview() {
    WeatherHome(
        weather = Weather(
            city = "Bengaluru",
            temperature = 301.0,
            humidity = 65,
            description = "Clear Sky",
            icon = "01d"
        )
    )
}