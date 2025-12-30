package dev.tireless.assessment.weather

import dev.tireless.assessment.shared.ApiError

class WeatherRepository(
  private val ds: WeatherDataSource,
) {
  fun fetchWeatherInfo(failure: Boolean = false): Result<WeatherInfo> {
    try {
      if (failure) return Result.failure(ApiError("Network error"))
      val resp = ds.fetchWeatherInfo()
      return Result.success(resp)
    } catch (e: Exception) {
      return Result.failure(ApiError(e.message))
    }
  }
}
