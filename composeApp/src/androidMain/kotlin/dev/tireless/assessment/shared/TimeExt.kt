package dev.tireless.assessment.shared

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.byUnicodePattern
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

@OptIn(FormatStringsInDatetimeFormats::class)
val Instant.formatted: String
  get() =
    LocalDateTime
      .Format { byUnicodePattern("yyyy/MM/dd HH:mm:ss") }
      .format(this.toLocalDateTime((TimeZone.currentSystemDefault())))
