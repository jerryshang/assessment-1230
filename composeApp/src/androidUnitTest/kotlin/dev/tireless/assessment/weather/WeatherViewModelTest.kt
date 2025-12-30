package dev.tireless.assessment.weather

import dev.tireless.assessment.shared.ApiError
import dev.tireless.assessment.shared.ScreenState
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {
  @Before
  fun setup() {
    Dispatchers.setMain(StandardTestDispatcher())
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun `fetch weather info should ok`() =
    runTest {
      val weatherInfo = WeatherInfo(temperature = 12.0f)
      val weatherInfoUiModel = weatherInfo.asUiModel()
      val repo = mockk<WeatherRepository>()

      coEvery { repo.fetchWeatherInfo() } returns Result.success(weatherInfo)

      val vm = WeatherViewModel(repo = repo)
      vm.refresh()
      advanceUntilIdle()

      assertEquals(ScreenState.Ready, vm.uiState.value.state, "state should be ready")
      assertEquals(weatherInfoUiModel, vm.uiState.value.data, "data should be fetched")
      assertNull(vm.uiState.value.error, "error should be null")
    }

  @Test
  fun `fetch weather info with failure toggled should ok`() =
    runTest {
      val weatherInfo = WeatherInfo(temperature = 12.0f)
      val error = ApiError("Network error")
      val repo = mockk<WeatherRepository>()

      coEvery { repo.fetchWeatherInfo() } returns Result.success(weatherInfo)
      coEvery { repo.fetchWeatherInfo(true) } returns Result.failure(error)

      val vm =
        WeatherViewModel(repo = repo)
          .apply { onUpdateFailureEnabled(true) }
      vm.refresh()
      advanceUntilIdle()

      assertEquals(ScreenState.Ready, vm.uiState.value.state, "state should be ready")
      assertEquals(
        error.message,
        vm.uiState.value.error
          ?.message,
        "error should be handled",
      )
    }
}
