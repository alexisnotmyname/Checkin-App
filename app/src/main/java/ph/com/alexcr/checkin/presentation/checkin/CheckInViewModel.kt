package ph.com.alexcr.checkin.presentation.checkin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ph.com.alexcr.checkin.domain.model.onError
import ph.com.alexcr.checkin.domain.model.onSuccess
import ph.com.alexcr.checkin.domain.usecase.GetCurrentLocationUseCase
import ph.com.alexcr.checkin.domain.usecase.GetLocationUseCase
import ph.com.alexcr.checkin.domain.usecase.PerformCheckInUseCase

class CheckInViewModel(
    private val getLocationUseCase: GetLocationUseCase,
    private val getCurrentLocationUseCase: GetCurrentLocationUseCase,
    private val performCheckInUseCase: PerformCheckInUseCase,
): ViewModel() {

    private val _state = MutableStateFlow(CheckInScreenState())
    val state = _state
        .onStart {
            getLocation()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onNotesChange(notes: String) {
        _state.update {
            it.copy(
                notes = notes
            )
        }
    }

    fun checkIn() {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        viewModelScope.launch {
            _state.value.location?.let { locationData ->
                performCheckInUseCase(locationData, _state.value.notes)
                    .onSuccess { checkInData ->
                        _state.update {
                            it.copy(
                                isLoading = false
                            )
                        }
                    }
                    .onError { error ->
                        _state.update {
                            it.copy(
                                error = error.message,
                                isLoading = false
                            )
                        }
                    }
            }
        }
    }

    fun getCurrentLocation() {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        viewModelScope.launch {
            getCurrentLocationUseCase()
                .onSuccess { locationData ->
                    _state.update {
                        it.copy(
                            location = locationData,
                            isLoading = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            error = error.message,
                            isLoading = false
                        )
                    }
                }
        }
    }

    fun getLocation() {
        viewModelScope.launch {
            getLocationUseCase()
                .onSuccess { locationData ->
                    _state.update {
                        it.copy(
                            location = locationData,
                            isLoading = false
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            error = error.message,
                            isLoading = false
                        )
                    }
                }
        }
    }
}