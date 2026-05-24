package com.example.basdai.ui

import java.text.DateFormat
import java.util.Date

internal fun formatSurveyDate(timestamp: Long): String =
    DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT).format(Date(timestamp))
