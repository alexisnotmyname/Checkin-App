package ph.com.alexcr.checkin.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Surface(
        modifier
            .fillMaxSize(),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)
    ) {
        Box {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MovieScreenLoadingPreview() {
    LoadingScreen()
}