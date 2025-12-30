package dev.tireless.assessment.weather

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.tireless.assessment.shared.ScreenState

@Composable
fun WeatherScreen(
  vm: WeatherViewModel,
  modifier: Modifier = Modifier,
) {
  val state by vm.uiState.collectAsStateWithLifecycle()

  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.Center,
  ) {
    WeatherScreenContent(
      data = state.data,
      modifier = Modifier.fillMaxSize(),
    )
    if (ScreenState.Loading == state.state) {
      CircularProgressIndicator()
    }
  }
}

@Composable
fun WeatherScreenContent(
  data: WeatherInfoUiModel,
  modifier: Modifier = Modifier,
) {
}
