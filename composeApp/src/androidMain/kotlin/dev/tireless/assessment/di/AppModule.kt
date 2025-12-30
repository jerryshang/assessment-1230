package dev.tireless.assessment.di

import dev.tireless.assessment.weather.MockWeatherDataSource
import dev.tireless.assessment.weather.WeatherDataSource
import dev.tireless.assessment.weather.WeatherRepository
import dev.tireless.assessment.weather.WeatherViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule =
  module {
    singleOf<WeatherDataSource>(::MockWeatherDataSource)
    singleOf(::WeatherRepository)
    viewModelOf(::WeatherViewModel)
  }
