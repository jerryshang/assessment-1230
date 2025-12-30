package dev.tireless.assessment.di

import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.test.KoinTest
import org.koin.test.verify.verify
import kotlin.test.Test

class AppModuleTest : KoinTest {
  @OptIn(KoinExperimentalAPI::class)
  @Test
  fun `check koin modules`() {
    appModule.verify()
  }
}
