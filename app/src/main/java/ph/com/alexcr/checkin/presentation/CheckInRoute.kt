package ph.com.alexcr.checkin.presentation

import kotlinx.serialization.Serializable

sealed interface CheckInRoute {

    @Serializable
    data object CheckIn: CheckInRoute

    @Serializable
    data object History: CheckInRoute
}