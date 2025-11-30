package ph.com.alexcr.checkin.domain.repository

import kotlinx.coroutines.flow.Flow
import ph.com.alexcr.checkin.domain.model.CheckInData

interface CheckInRepository {
    fun checkIn(checkInData: CheckInData)
    fun getAllCheckIns(): Flow<List<CheckInData>>
}