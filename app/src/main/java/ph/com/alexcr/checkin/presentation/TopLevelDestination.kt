package ph.com.alexcr.checkin.presentation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.ui.graphics.vector.ImageVector
import ph.com.alexcr.checkin.R

enum class TopLevelDestination(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    @StringRes val iconTextId: Int,
) {
    CHECK_IN(
        selectedIcon = Icons.Rounded.LocationOn,
        unselectedIcon = Icons.Outlined.LocationOn,
        iconTextId = R.string.checkin,
    ),
    HISTORY(
        selectedIcon = Icons.Rounded.History,
        unselectedIcon = Icons.Outlined.History,
        iconTextId = R.string.checkin_history,
    ),
}