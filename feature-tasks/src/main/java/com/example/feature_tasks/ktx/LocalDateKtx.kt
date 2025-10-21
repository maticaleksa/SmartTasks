package com.example.feature_tasks.ktx

import kotlinx.datetime.LocalDate
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
 fun LocalDate.formatDate(): String {
    val calendar = Calendar.getInstance().apply {
        set(year, monthNumber - 1, dayOfMonth)
    }
    return SimpleDateFormat("MMM dd yyyy", Locale.getDefault()).format(calendar.time)
}