package dev.tireless.assessment.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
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
  val failureEnabled by vm.failureEnabled.collectAsStateWithLifecycle()

  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.Center,
  ) {
    Column(modifier = Modifier.fillMaxSize()) {
      state.error?.let {
        Text(
          text = it.message ?: "",
          style = MaterialTheme.typography.bodyLarge,
          color = MaterialTheme.colorScheme.error,
          modifier = Modifier.weight(1.0f),
        )
      } ?: WeatherScreenContent(
        data = state.data,
        modifier = Modifier.weight(1.0f),
      )
      Button(
        onClick = vm::onClickRefresh,
        enabled = state.state != ScreenState.Loading,
      ) {
        Text(text = "Refresh")
      }
      Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Checkbox(checked = failureEnabled, onCheckedChange = { vm.onUpdateFailureEnabled(it) })
        Text("Simulate Network Issue")
      }
    }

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
  Column(modifier = modifier) {
    Row(
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(
        text = "Weather Info",
        style = MaterialTheme.typography.titleMedium,
      )
    }
    Row(
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(text = "Temperature")
      Text(text = data.temperatureText)
    }
    Row(
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(text = "Condition")
      Text(text = data.condition)
    }
    Row(
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(text = "Humidity")
      Text(text = data.humidityText)
    }
    Row(
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(text = "Wind speed")
      Text(text = data.windSpeedText)
    }
    Row(
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(text = "Last update time")
      Text(text = data.timeText)
    }
  }
}

@Preview
@Composable
fun WeatherInfoContentPreview() {
  WeatherScreenContent(
    data =
      WeatherInfoUiModel(
        temperatureText = "23.5°C",
        condition = "Cloudy",
        humidityText = "45%",
        windSpeedText = "15 km/h",
        timeText = "2025/12/30 12:26:31",
      ),
  )
}
