package com.moras.myweather.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun AppBottomBar(
    navController: NavController
) {

    NavigationBar {

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate(
                    "weather"
                )
            },
            icon = {
                Icon(
                    Icons.Default.Home,
                    null
                )
            },
            label = {
                Text("Weather")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate(
                    "explore"
                )
            },
            icon = {
                Icon(
                    Icons.AutoMirrored.Filled.List,
                    null
                )
            },
            label = {
                Text("Explore")
            }
        )
    }
}