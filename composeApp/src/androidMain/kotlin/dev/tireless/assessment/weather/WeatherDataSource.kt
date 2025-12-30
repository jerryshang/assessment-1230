package dev.tireless.assessment.weather

interface WeatherDataSource {
  fun fetchWeatherInfo(): WeatherInfo
}
