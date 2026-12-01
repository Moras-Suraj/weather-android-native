package com.moras.myweather.navigation

import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.moras.featuresettings.presentation.screen.SettingsScreen
import com.moras.featureweather.presentation.screen.WeatherScreen
import com.moras.featureweather.presentation.viewmodel.WeatherViewModel

@Composable
fun AppRouter(
    modifier: Modifier,
    viewModel: WeatherViewModel = hiltViewModel(),
) {

    val navController =
        rememberNavController()
    val weatherState by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            AppTopBar(searchClicked = viewModel::openSearchDialog)
        },
        bottomBar = {
            AppBottomBar(
                navController
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "weather"
        ) {
            composable("weather") {
                WeatherScreen(
                    modifier = Modifier.padding(
                        padding
                    ),
                    state = weatherState,
                    onCityChanged = viewModel::onCityChanged,
                    searchWeather = viewModel::searchWeather
                )
            }
            composable("explore") {
                SettingsScreen(
                    modifier = Modifier.padding(
                        padding
                    )
                )
            }
        }
    }
}