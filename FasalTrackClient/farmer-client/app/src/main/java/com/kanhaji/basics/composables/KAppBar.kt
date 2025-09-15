package com.kanhaji.basics.composables

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.kanhaji.basics.theme.ThemeManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KAppBar(
    title: String = "MyBuddies",
    showSettingsIcon: Boolean = true,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val navigator = LocalNavigator.currentOrThrow

    TopAppBar(
        title = { Text(title) },
        actions = {
            NavigationActions(
                navigator = navigator,
                showSettingsIcon = showSettingsIcon
            ) {
                actions()
            }
        },
        navigationIcon = { BackNavigationIcon(navigator) },
        colors = appBarColorsFor()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun appBarColorsFor(): TopAppBarColors {
    val cs = MaterialTheme.colorScheme
    return if (ThemeManager.colorizeBars) {
        TopAppBarDefaults.topAppBarColors(
            containerColor = cs.primaryContainer,
            scrolledContainerColor = cs.primaryContainer,
            titleContentColor = cs.onPrimaryContainer,
            actionIconContentColor = cs.onPrimaryContainer,
            navigationIconContentColor = cs.onPrimaryContainer
        )
    } else {
        TopAppBarDefaults.topAppBarColors(
            containerColor = cs.surface,
            scrolledContainerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp),
            titleContentColor = cs.onSurface,
            actionIconContentColor = cs.onSurfaceVariant,
            navigationIconContentColor = cs.onSurfaceVariant
        )
    }
}