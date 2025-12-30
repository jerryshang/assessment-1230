package dev.tireless.assessment.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.tireless.assessment.shared.ApiError
import dev.tireless.assessment.shared.ScreenState
import dev.tireless.assessment.shared.UiState
import dev.tireless.assessment.shared.formatted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel(
  val repo: WeatherRepository,
) : ViewModel() {
  private val _uiState =
    MutableStateFlow(
      UiState(
        state = ScreenState.Loading,
        data = WeatherInfoUiModel.nil,
        error = null,
      ),
    )
  val uiState = _uiState.asStateFlow()

  private val _failureEnabled = MutableStateFlow<Boolean>(false)
  val failureEnabled = _failureEnabled.asStateFlow()

  init {
    refresh()
  }

  fun onClickRefresh() {
    refresh()
  }

  fun onUpdateFailureEnabled(value: Boolean) = _failureEnabled.update { value }

  fun refresh() =
    viewModelScope.launch {
      _uiState.update { it.copy(state = ScreenState.Loading) }
      repo
        .fetchWeatherInfo(_failureEnabled.value)
        .onSuccess { data ->
          _uiState.update { it.copy(data = data.asUiModel(), error = null) }
        }.onFailure { error ->
          _uiState.update { it.copy(error = ApiError(error.message)) }
        }
      _uiState.update { it.copy(state = ScreenState.Ready) }
    }
}

fun WeatherInfo.asUiModel() =
  WeatherInfoUiModel(
    temperatureText = if (temperature.isNaN()) "-" else "%.1f°C".format(temperature),
    condition = condition.name,
    humidityText = if (humidity.isNaN()) "-" else ("%.0f%%".format(humidity)),
    windSpeedText = if (windSpeed.isNaN()) "-" else ("%.0f km/h".format(windSpeed)),
    timeText = updatedAt.formatted,
  )
