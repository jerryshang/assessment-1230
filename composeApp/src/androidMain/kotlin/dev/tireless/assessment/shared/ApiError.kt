package dev.tireless.assessment.shared

class ApiError(
  override val message: String?,
) : Exception()
