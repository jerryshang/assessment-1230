package dev.tireless.assessment.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.tireless.assessment.shared.ScreenState
import dev.tireless.assessment.shared.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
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

  private fun refresh() =
    viewModelScope.launch {
      repo
        .fetchWeatherInfo()
        .onSuccess {
        }.onFailure {
        }
    }
}
