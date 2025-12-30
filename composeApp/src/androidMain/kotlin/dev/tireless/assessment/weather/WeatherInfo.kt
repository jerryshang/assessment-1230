package dev.tireless.assessment.weather

import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Instant

data class WeatherInfo(
  val temperature: Float = Float.NaN,
  val condition: WeatherCondition = WeatherCondition.Unknown,
  val humidity: Float = Float.NaN,
  val windSpeed: Float = Float.NaN,
  val updatedAt: Instant = Instant.DISTANT_PAST,
) {
  companion object {
    fun mock() =
      WeatherInfo(
        temperature = Random.nextFloat() * 45,
        condition = WeatherCondition.entries.random(),
        humidity = Random.nextFloat() * 100,
        windSpeed = Random.nextFloat() * 60,
        updatedAt = Clock.System.now(),
      )
  }
}

enum class WeatherCondition {
  Sunny,
  Cloudy,
  Rainy,
  Unknown,
}
