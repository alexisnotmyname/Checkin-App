package ph.com.alexcr.checkin.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ph.com.alexcr.checkin.ACheckinDb
import ph.com.alexcr.checkin.domain.model.CheckInData
import ph.com.alexcr.checkin.domain.repository.CheckInRepository

class CheckInRepositoryImpl(
    val database: ACheckinDb
): CheckInRepository {

    private val query = database.checkInEntityQueries

    override fun checkIn(checkInData: CheckInData) {
        query.transaction {
            query.insertCheckIn(
                checkInData.lat,
                checkInData.lon,
                checkInData.address,
                checkInData.timestamp,
                checkInData.notes
            )
        }
    }

    override fun getAllCheckIns(): Flow<List<CheckInData>> {
        return query.selectAllCheckIns()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { checkIn ->
                checkIn.map { row ->
                    CheckInData(
                        id = row.id,
                        lat = row.lat,
                        lon = row.lon,
                        address = row.address,
                        timestamp = row.checkin_time,
                        notes = row.notes
                    )
                }
            }

    }
}