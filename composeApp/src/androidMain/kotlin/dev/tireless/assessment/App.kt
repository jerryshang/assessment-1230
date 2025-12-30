package dev.tireless.assessment

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.tireless.assessment.weather.MockWeatherDataSource
import dev.tireless.assessment.weather.WeatherRepository
import dev.tireless.assessment.weather.WeatherScreen
import dev.tireless.assessment.weather.WeatherViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
  MaterialTheme {
    Scaffold(modifier = Modifier.safeContentPadding()) { innerPaddings ->
      WeatherScreen(
        vm = WeatherViewModel(WeatherRepository(MockWeatherDataSource())),
        modifier = Modifier.padding(innerPaddings),
      )
    }
  }
}
