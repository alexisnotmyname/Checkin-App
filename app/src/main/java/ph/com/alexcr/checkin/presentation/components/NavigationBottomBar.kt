package ph.com.alexcr.checkin.presentation.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ph.com.alexcr.checkin.presentation.TopLevelDestination

@Composable
fun NavigationBottomBar(
    onNavigationClick: (TopLevelDestination) -> Unit
) {
    var selectedItem by remember { mutableIntStateOf(0) }

    val colors = NavigationBarItemDefaults.colors().copy(
        selectedTextColor = MaterialTheme.colorScheme.primary,
        selectedIconColor = MaterialTheme.colorScheme.primary,
        selectedIndicatorColor = Color.Transparent
    )
    BottomAppBar(modifier = Modifier.fillMaxWidth()) {
        TopLevelDestination.entries.forEachIndexed { index, destination ->
            BottomNavigationItem(
                selected = selectedItem == index,
                label = { Text(text = stringResource(destination.iconTextId)) },
                icon = {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        imageVector = destination.unselectedIcon,
                        contentDescription = null
                    )
                },
                selectedIcon = {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        imageVector = destination.selectedIcon,
                        contentDescription = null
                    )
                },
                onClick = {
                    selectedItem = index
                    onNavigationClick(destination)
                },
                colors = colors
            )
        }
    }
}

@Composable
fun RowScope.BottomNavigationItem(
    label: @Composable (() -> Unit)? = null,
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    selectedIcon: @Composable () -> Unit,
    colors: NavigationBarItemColors = NavigationBarItemDefaults.colors()
) {
    NavigationBarItem(
        icon = {
            if(selected)
                selectedIcon()
            else
                icon()
        },
        label = label,
        selected = selected,
        onClick = onClick,
        colors = colors
    )
}
