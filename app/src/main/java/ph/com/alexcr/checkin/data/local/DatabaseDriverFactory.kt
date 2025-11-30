package ph.com.alexcr.checkin.data.local

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import checkin.CheckInEntity
import ph.com.alexcr.checkin.ACheckinDb

object DatabaseDriverFactory {
    fun createDriver(context: Context): SqlDriver {
        return AndroidSqliteDriver(
            schema = ACheckinDb.Schema,
            context = context,
            name = "checkin.db"
        )
    }
}