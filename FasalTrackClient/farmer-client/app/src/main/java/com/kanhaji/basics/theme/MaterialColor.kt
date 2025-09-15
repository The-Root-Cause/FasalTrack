package com.kanhaji.basics.theme

import android.app.WallpaperManager
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.kanhaji.basics.datastore.PrefsManager
import com.kanhaji.basics.datastore.PrefsResources
import com.kanhaji.basics.screens.settings.components.hexToColor
import com.materialkolor.PaletteStyle
import com.materialkolor.rememberDynamicColorScheme

@Composable
fun BasicKolorTheme(
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val systemPrimaryColor = getSystemPrimaryColor()
    val isSystemDark = isSystemDarkTheme()

    ObserveSystemDarkMode(isSystemDark)
    InitializeThemeFromPreferences(systemPrimaryColor, isSystemDark)

    val seedColor = rememberSeedColor(context)

    val colorScheme = rememberDynamicColorScheme(
        primary = seedColor,
        isDark = ThemeManager.isDarkTheme,
        isAmoled = ThemeManager.isAmoled,
        contrastLevel = ThemeManager.contrastLevel,
        style = ThemeManager.paletteStyle
    )

    ApplySystemUiColors(colorScheme)

    // Draw behind system bars and explicitly color those insets
    val statusBg =
        if (ThemeManager.colorizeBars) colorScheme.primaryContainer
        else colorScheme.background // pick your desired status bar color
    val navBg = colorScheme.background      // pick your desired nav bar color

    MaterialTheme(colorScheme = colorScheme) {
        Box(Modifier.fillMaxSize()) {
            content()

            // Top status bar overlay
            val topInset = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
            if (topInset > 0.dp) {
                Box(
                    Modifier
                        .align(Alignment.TopStart)
                        .fillMaxWidth()
                        .height(topInset)
                        .background(statusBg)
                )
            }

            // Bottom navigation bar overlay
            val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
            if (bottomInset > 0.dp) {
                Box(
                    Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .height(bottomInset)
                        .background(navBg)
                )
            }
        }
    }
}

@Composable
private fun ObserveSystemDarkMode(isSystemDark: Boolean) {
    var hasInitialized by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(isSystemDark) {
        ThemeManager.isSystemDark = isSystemDark
        if (hasInitialized && ThemeManager.currentThemeType == ThemeManager.ThemeType.SYSTEM) {
            ThemeManager.isDarkTheme = isSystemDark
        }
        hasInitialized = true
    }
}

@Composable
private fun InitializeThemeFromPreferences(systemPrimaryColor: Color, isSystemDark: Boolean) {
    var hasInitialized by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        if (!hasInitialized) {
            ThemeManager.defaultSeed = systemPrimaryColor
            ThemeManager.customColor.value = systemPrimaryColor

            val savedTheme = PrefsManager.getString(PrefsResources.APP_THEME)
            val savedAmoled = PrefsManager.getBoolean(PrefsResources.IS_AMOLED)
            val savedDynamic = PrefsManager.getBoolean(PrefsResources.IS_DYNAMIC_COLOR)
            val savedCustomColor = PrefsManager.getString(PrefsResources.CUSTOM_COLOR)
            val savedPaletteStyle = PrefsManager.getString(PrefsResources.PALETTE_STYLE)
            val savedContrastLevel = PrefsManager.getDouble(PrefsResources.CONTRAST_LEVEL)
            val savedColorizeBars = PrefsManager.getBoolean(PrefsResources.COLORIZE_BARS)

            ThemeManager.currentThemeType = savedTheme
                ?.let { runCatching { ThemeManager.ThemeType.valueOf(it) }.getOrNull() }
                ?: ThemeManager.ThemeType.SYSTEM

            ThemeManager.isAmoled = savedAmoled ?: false
            ThemeManager.isDynamicColorSupported = isDynamicColorSupported()
            ThemeManager.isDynamicColor = savedDynamic
                ?: (ThemeManager.isDynamicColor && ThemeManager.isDynamicColorSupported)

            savedCustomColor?.let { hexToColor(it) }?.let { ThemeManager.customColor.value = it }
            savedPaletteStyle?.let { runCatching { PaletteStyle.valueOf(it) }.getOrNull() }?.let {
                ThemeManager.paletteStyle = it
            }
            savedContrastLevel?.let { ThemeManager.contrastLevel = it }

            ThemeManager.isDarkTheme = when (ThemeManager.currentThemeType) {
                ThemeManager.ThemeType.LIGHT -> false
                ThemeManager.ThemeType.DARK -> true
                ThemeManager.ThemeType.SYSTEM -> isSystemDark
            }

            ThemeManager.colorizeBars = savedColorizeBars ?: false

            hasInitialized = true
        }
    }
}

@Composable
private fun rememberSeedColor(context: Context): Color {
    return if (ThemeManager.isDynamicColor && isDynamicColorSupported()) {
        try {
            val wm = WallpaperManager.getInstance(context)
            val sysColor = wm.getWallpaperColors(WallpaperManager.FLAG_SYSTEM)
            Color(sysColor?.primaryColor?.toArgb() ?: ThemeManager.customColor.value.toArgb())
        } catch (_: Exception) {
            ThemeManager.customColor.value
        }
    } else {
        ThemeManager.customColor.value
    }
}

// Kotlin
@Composable
private fun ApplySystemUiColors(colorScheme: ColorScheme) {
    val context = LocalContext.current
    val activity = context as? ComponentActivity ?: return

    val statusBg =
        if (ThemeManager.colorizeBars) colorScheme.primaryContainer else colorScheme.background
    val navBg = colorScheme.background
    val dark =
        if (ThemeManager.colorizeBars) !ThemeManager.isDarkTheme else ThemeManager.isDarkTheme

    SideEffect {
        activity.enableEdgeToEdge(
            statusBarStyle = if (dark) {
                SystemBarStyle.dark(statusBg.toArgb())
            } else {
                SystemBarStyle.light(statusBg.toArgb(), statusBg.toArgb())
            },
            navigationBarStyle = if (dark) {
                SystemBarStyle.dark(navBg.toArgb())
            } else {
                SystemBarStyle.light(navBg.toArgb(), navBg.toArgb())
            }
        )
    }
}