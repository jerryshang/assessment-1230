package dev.tireless.assessment.weather

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.tireless.assessment.shared.ScreenState
import org.koin.androidx.compose.koinViewModel

@Composable
fun WeatherScreen(
  modifier: Modifier = Modifier,
  vm: WeatherViewModel = koinViewModel(),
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
  Text(text = data.temperatureText)
}

@Preview
@Composable
fun WeatherInfoContentPreview() {
  WeatherScreenContent(
    data =
      WeatherInfoUiModel(
        temperatureText = "23.5",
      ),
  )
}
