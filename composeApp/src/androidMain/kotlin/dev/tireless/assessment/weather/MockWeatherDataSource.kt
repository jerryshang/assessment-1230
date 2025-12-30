package dev.tireless.assessment.weather

class MockWeatherDataSource : WeatherDataSource {
  override fun fetchWeatherInfo(): WeatherInfo = WeatherInfo.mock()
}
