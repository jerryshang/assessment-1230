package dev.tireless.assessment.shared

data class UiState<T>(
  val state: ScreenState,
  val data: T,
  val error: ApiError?,
)
