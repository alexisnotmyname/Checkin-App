package ph.com.alexcr.checkin.domain.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import ph.com.alexcr.checkin.domain.usecase.GetCurrentLocationUseCase
import ph.com.alexcr.checkin.domain.usecase.GetLocationUseCase
import ph.com.alexcr.checkin.domain.usecase.PerformCheckInUseCase

val domainModules = module {
    singleOf(::PerformCheckInUseCase)
    singleOf(::GetLocationUseCase)
    singleOf(::GetCurrentLocationUseCase)
}