package dev.tireless.assessment.weather

data class WeatherInfoUiModel(
  val temperatureText: String,
) {
  companion object {
    val nil =
      WeatherInfoUiModel(
        temperatureText = "-",
      )
  }
}
