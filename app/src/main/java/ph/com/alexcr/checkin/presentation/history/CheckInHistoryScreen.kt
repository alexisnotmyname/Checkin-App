package ph.com.alexcr.checkin.presentation.history

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ph.com.alexcr.checkin.domain.model.CheckInData
import ph.com.alexcr.checkin.presentation.components.LoadingScreen
import ph.com.alexcr.checkin.presentation.util.millisDateToReadableDate

@Composable
fun CheckInHistoryRoot(
    viewModel: CheckInHistoryViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    if(state.isLoading) {
        LoadingScreen()
    } else {
        CheckInHistoryScreen(
            state = state
        )
    }
}

@Composable
fun CheckInHistoryScreen(
    modifier: Modifier = Modifier,
    state: CheckInHistoryState
) {
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        items(items = state.checkIns, key = { it.id!! }) { checkIn ->
            CheckInItems(checkInData = checkIn)
        }
    }
}

@Composable
fun CheckInItems(
    checkInData: CheckInData,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Date: ${checkInData.timestamp.millisDateToReadableDate()}",
                style = MaterialTheme.typography.labelSmall
            )
            Text(
                text = "Address: ${checkInData.address}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Lat: ${checkInData.lat}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "Lon: ${checkInData.lon}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "Notes: ${checkInData.notes}",
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Preview
@Composable
private fun CheckInHistoryScreenPreview() {
    val checkins = listOf(
        CheckInData(
            id = 1,
            lat = 12.9,
            lon = 12.1,
            address = "test",
            timestamp = System.currentTimeMillis(),
            notes = "notes test1"
        ),
        CheckInData(
            id = 2,
            lat = 12.9,
            lon = 12.1,
            address = "test1",
            timestamp = System.currentTimeMillis(),
            notes = "notes test2"
        )
    )
    val state = CheckInHistoryState(
        checkIns = checkins,
        isLoading = false,
        error = null
    )

    CheckInHistoryScreen(
        state = state
    )
}