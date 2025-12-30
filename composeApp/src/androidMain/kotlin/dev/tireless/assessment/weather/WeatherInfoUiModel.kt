package dev.tireless.assessment.weather

data class WeatherInfoUiModel(
  val temperatureText: String,
  val condition: String,
  val humidityText: String,
  val windSpeedText: String,
  val timeText: String,
) {
  companion object {
    val nil =
      WeatherInfoUiModel(
        temperatureText = "-",
        condition = "Unknown",
        humidityText = "-%",
        windSpeedText = "- km/h",
        timeText = "-",
      )
  }
}
