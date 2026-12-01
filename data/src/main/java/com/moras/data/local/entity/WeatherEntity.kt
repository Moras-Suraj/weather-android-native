package com.moras.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class WeatherEntity(
    @PrimaryKey
    val city: String,
    val temperature: Double,
    val humidity: Int,
    val description: String,
    val icon: String,
    val updatedAt: Long
)