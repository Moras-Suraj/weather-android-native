package com.moras.data.di

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.moras.data.local.dao.WeatherDao
import com.moras.data.local.entity.WeatherEntity

@Database(
    entities = [WeatherEntity::class],
    version = 1
)
abstract class WeatherDatabase : RoomDatabase() {

    abstract fun weatherDao(): WeatherDao
}