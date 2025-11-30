package ph.com.alexcr.checkin.presentation.checkin

import ph.com.alexcr.checkin.domain.model.LocationData

data class CheckInScreenState(
    val location: LocationData? = null,
    val notes: String = "",
    val isLoading: Boolean = true,
    val error: String? = null
)
