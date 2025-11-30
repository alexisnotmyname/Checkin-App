package ph.com.alexcr.checkin.presentation.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ph.com.alexcr.checkin.presentation.checkin.CheckInViewModel
import ph.com.alexcr.checkin.presentation.history.CheckInHistoryViewModel

val appModule = module {
    viewModelOf(::CheckInViewModel)
    viewModelOf(::CheckInHistoryViewModel)
}