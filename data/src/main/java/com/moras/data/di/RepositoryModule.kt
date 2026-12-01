package com.moras.data.di


import com.moras.data.repository.WeatherRepositoryImpl
import com.moras.domain.repo.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) // or ViewModelComponent / ActivityRetainedComponent
abstract class RepositoryModule {

    @Binds
    @Singleton // match the scope of your implementation / use case if needed
    abstract fun bindWeatherRepository(
        impl: WeatherRepositoryImpl
    ): WeatherRepository
}
