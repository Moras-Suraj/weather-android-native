package com.moras.domain.mapper

import java.util.Locale

fun String.getWeatherInfoForIcon(): String {
    return when (this) {
        "01d" -> "Clear sky (day)"
        "01n" -> "Clear sky (night)"
        "02d" -> "Few clouds"
        "03d" -> "Scattered clouds"
        "09d" -> "Shower rain"
        "10d" -> "Rain"
        "11d" -> "Thunderstorm"
        "13d" -> "Snow"
        "50d" -> "Mist"
        else -> "Unknown"
    }
}

fun Double.kelvinToCelsius():String {
    var temp = 23.0
    try {
        temp = this - 273.0
    } catch (e: Exception){
        e.printStackTrace()
    }

    return "${String.format(Locale.getDefault(), "%.2f", temp)}°C"
}

fun String.toWeatherEmoji(): String {

    return when(this) {
        "01d" -> "☀️"
        "01n" -> "🌙"
        "02d" -> "🌤️"
        "02n" -> "☁️"
        "03d", "03n" -> "☁️"
        "04d", "04n" -> "☁️"
        "09d", "09n" -> "🌧️"
        "10d", "10n" -> "🌦️"
        "11d", "11n" -> "⛈️"
        "13d", "13n" -> "❄️"
        "50d", "50n" -> "🌫️"
        else -> "🌍"
    }
}