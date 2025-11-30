package ph.com.alexcr.checkin.domain.model

data class CheckInData(
    val id: Long? = null,
    val lat: Double,
    val lon: Double,
    val address: String,
    val timestamp: Long,
    val notes: String
)