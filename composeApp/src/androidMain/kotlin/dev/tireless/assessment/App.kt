package dev.tireless.assessment

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.tireless.assessment.weather.WeatherScreen

@Composable
fun App() {
  MaterialTheme {
    Scaffold(modifier = Modifier.safeContentPadding()) { innerPaddings ->
      WeatherScreen(
        modifier = Modifier.padding(innerPaddings),
      )
    }
  }
}
