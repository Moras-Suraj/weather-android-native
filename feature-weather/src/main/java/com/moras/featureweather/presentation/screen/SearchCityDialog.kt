package com.moras.featureweather.presentation.screen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SearchCityDialog(
    city: String,
    onCityChanged: (String) -> Unit,
    onSearch: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Search City")
        },
        text = {
            OutlinedTextField(
                value = city,
                label = { Text("City Name") },
                placeholder = { Text("Enter text here...") },
                onValueChange =
                    onCityChanged
            )
        },
        confirmButton = {
            Button(
                onClick = onSearch
            ) {
                Text("Search")
            }
        }
    )
}