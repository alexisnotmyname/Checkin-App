package ph.com.alexcr.checkin.data.di

import app.cash.sqldelight.db.SqlDriver
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ph.com.alexcr.checkin.ACheckinDb
import ph.com.alexcr.checkin.data.local.DatabaseDriverFactory
import ph.com.alexcr.checkin.data.provider.LocationProvider
import ph.com.alexcr.checkin.data.provider.ReverseGeocoderProvider
import ph.com.alexcr.checkin.data.repository.CheckInRepositoryImpl
import ph.com.alexcr.checkin.domain.repository.CheckInRepository

val dataModule = module {
    single { LocationProvider(get()) }
    single { ReverseGeocoderProvider(get()) }
    single<SqlDriver> { DatabaseDriverFactory.createDriver(get()) }
    single<ACheckinDb> { ACheckinDb(get()) }
    singleOf(::CheckInRepositoryImpl).bind<CheckInRepository>()
}