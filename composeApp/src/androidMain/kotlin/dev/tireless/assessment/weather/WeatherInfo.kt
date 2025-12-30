package dev.tireless.assessment.weather

import kotlin.random.Random

data class WeatherInfo(
  val temperature: Float = Float.NaN,
) {
  companion object {
    fun mock() =
      WeatherInfo(
        temperature = Random.nextFloat() * 45,
      )
  }
}
