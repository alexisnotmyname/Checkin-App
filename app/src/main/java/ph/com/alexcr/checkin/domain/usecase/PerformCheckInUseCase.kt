package ph.com.alexcr.checkin.domain.usecase

import ph.com.alexcr.checkin.data.repository.CheckInRepositoryImpl
import ph.com.alexcr.checkin.domain.model.CheckInData
import ph.com.alexcr.checkin.domain.model.LocationData
import ph.com.alexcr.checkin.domain.model.Result

class PerformCheckInUseCase(
    private val checkInRepositoryImpl: CheckInRepositoryImpl
) {
    operator fun invoke(location: LocationData, notes: String): Result<CheckInData> {
        val checkInData = CheckInData(
            lat = location.lat,
            lon = location.lon,
            address = location.address,
            timestamp = System.currentTimeMillis(),
            notes = notes
        )
        return try {
            checkInRepositoryImpl.checkIn(checkInData)
            Result.Success(checkInData)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
