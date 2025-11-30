package ph.com.alexcr.checkin.presentation.history

import ph.com.alexcr.checkin.domain.model.CheckInData

data class CheckInHistoryState(
    val checkIns: List<CheckInData> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)
