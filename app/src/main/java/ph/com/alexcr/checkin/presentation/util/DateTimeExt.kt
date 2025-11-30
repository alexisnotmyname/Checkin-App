package ph.com.alexcr.checkin.presentation.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.millisDateToReadableDate(format: String = "yyyy-MM-dd HH:mm:ss"): String {
    val formatter = SimpleDateFormat(format, Locale.getDefault())
    return formatter.format(Date(this))
}