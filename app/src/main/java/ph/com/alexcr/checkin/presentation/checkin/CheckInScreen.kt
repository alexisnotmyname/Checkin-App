package ph.com.alexcr.checkin.presentation.checkin

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ph.com.alexcr.checkin.domain.model.LocationData
import ph.com.alexcr.checkin.presentation.components.LoadingScreen

@Composable
fun CheckInScreenRoot(
    viewModel: CheckInViewModel = koinViewModel()
) {
    var showMessagePermissionDenied by remember { mutableStateOf(false) }
    RequestLocationPermissionUsingRememberLauncherForActivityResult(
        onPermissionGranted = {
            viewModel.getLocation()
        },
        onPermissionDenied = {
            //show permission denied info
            showMessagePermissionDenied = true
        },
    )

    val state by viewModel.state.collectAsStateWithLifecycle()
    if(state.isLoading) {
        LoadingScreen()
    } else {
        CheckInScreen(
            state = state,
            onCheckIn = viewModel::checkIn,
            onRefreshLocation = viewModel::getCurrentLocation,
            onNotesChange = viewModel::onNotesChange
        )
    }
}

@Composable
fun CheckInScreen(
    modifier: Modifier = Modifier,
    state: CheckInScreenState,
    onCheckIn: () -> Unit,
    onRefreshLocation: () -> Unit,
    onNotesChange: (String) -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "Current Location",
                    style = MaterialTheme.typography.titleSmall,
                )
                Spacer(Modifier.height(12.dp))
                state.location?.let { locationData ->
                    Text(
                        text = state.location.address,
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Lat: ${state.location.lat}\nLon: ${state.location.lon}",
                    )
                }

                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = onRefreshLocation,
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text("Refresh Location")
                }
            }
        }

        NoteTextField(
            modifier = Modifier
                .padding(16.dp),
            note = state.notes,
            onNoteChange = onNotesChange
        )

        Button(
            onClick = onCheckIn,
            shape = CircleShape,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("\uD83D\uDCCD Check in Here")
        }

    }
}

@Composable
fun NoteTextField(
    note: String,
    onNoteChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = note,
        onValueChange = onNoteChange,
        label = { Text("Note (optional)") },
        placeholder = { Text("Enter a note...") },
        modifier = modifier.fillMaxWidth(),
        maxLines = 5,
        singleLine = false
    )
}

@Composable
fun RequestLocationPermissionUsingRememberLauncherForActivityResult(
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit
) {
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissionsMap ->
        val arePermissionsGranted = permissionsMap.values.reduce { acc, next ->
            acc && next
        }

        if (arePermissionsGranted) {
            onPermissionGranted.invoke()
        } else {
            onPermissionDenied.invoke()
        }
    }

    LaunchedEffect(Unit) {
        locationPermissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CheckInScreenPreview() {
    val locationData = LocationData(
        lat = 0.0,
        lon = 0.0,
        address = "Suite 530 698 Pinkie Courts, South Randy, NM 15691-3540"
    )
    val state = CheckInScreenState(
        location = locationData,
        isLoading = false,
        error = null
    )

    CheckInScreen(
        modifier = Modifier.fillMaxSize(),
        state = state,
        onCheckIn = {},
        onRefreshLocation = {},
        onNotesChange = {}
    )
}