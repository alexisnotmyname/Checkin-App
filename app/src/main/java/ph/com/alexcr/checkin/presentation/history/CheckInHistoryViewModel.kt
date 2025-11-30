package ph.com.alexcr.checkin.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import ph.com.alexcr.checkin.domain.repository.CheckInRepository

class CheckInHistoryViewModel(
    private val checkInRepository: CheckInRepository
): ViewModel() {

    private var observeCheckInJob: Job? = null

    private val _state = MutableStateFlow(CheckInHistoryState())
    val state = _state
        .onStart {
            observeCheckIns()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    private fun observeCheckIns() {
        observeCheckInJob?.cancel()
        observeCheckInJob = checkInRepository.getAllCheckIns()
            .onEach { checkIns ->
                _state.value = _state.value.copy(
                    checkIns = checkIns
                )
            }
            .launchIn(viewModelScope)
    }
}