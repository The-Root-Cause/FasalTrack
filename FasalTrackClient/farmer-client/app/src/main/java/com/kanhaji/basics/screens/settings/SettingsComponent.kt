package com.kanhaji.basics.screens.settings

//import com.mwi.frontend.util.AppSettingsItems
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import cafe.adriel.voyager.core.model.screenModelScope
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.kanhaji.basics.composables.Group
import com.kanhaji.basics.composables.GroupedLazyColumn
import com.kanhaji.basics.composables.KAppBar
import com.kanhaji.basics.datastore.PrefsManager
import com.kanhaji.basics.datastore.PrefsResources
import com.kanhaji.basics.screens.settings.components.ColorPickerDialog
import com.kanhaji.basics.screens.settings.components.ThemeSelectionDialog
import com.kanhaji.basics.screens.settings.components.colorToHex
import com.kanhaji.basics.theme.ThemeManager
import com.kanhaji.basics.language.AppLanguage
import com.kanhaji.basics.language.Language
import com.kanhaji.basics.language.LanguageSettings
import com.kanhaji.basics.language.LanguageSelectionDialog
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsComponent() {
    // Make the settings list reactive to state changes
    val navigator = LocalNavigator.currentOrThrow
    val settingItems by remember {
        derivedStateOf { SettingsScreenModel.getSettingItems() }
    }
    val listState = rememberLazyListState()

    val context = LocalContext.current

    val settingsGroup = listOf(
        Group(
            header = "Themes",
            items = settingItems
        ),
        Group(
            header = "Language",
            items = LanguageSettings.get()
        )
    )


    Scaffold(
        topBar = {
            KAppBar(title = "Settings", showSettingsIcon = false)
        },
        modifier = Modifier
            .fillMaxSize()
    ) { innerPadding ->
        GroupedLazyColumn(
            groups = settingsGroup,
            keySelector = { it.id },
            contentPadding = innerPadding,
            listState = listState,
            onItemClick = { gIndex, iIndex, item ->
                item.onClick()
            },
        ) { gIndex, iIndex, item ->
            SettingsCard(item)
        }

        if (SettingsScreenModel.showThemeDialog) {
            ThemeSelectionDialog(
                onDismiss = { SettingsScreenModel.showThemeDialog = false },
                onConfirm = { SettingsScreenModel.showThemeDialog = false },
                initialSelection = when (ThemeManager.currentThemeType) {
                    ThemeManager.ThemeType.LIGHT -> 0
                    ThemeManager.ThemeType.DARK -> 1
                    ThemeManager.ThemeType.SYSTEM -> 2
                }
            )
        }

        if (SettingsScreenModel.showColorPicker) {
            ColorPickerDialog(
                customColor = ThemeManager.customColor,
                onDismiss = {
                    SettingsScreenModel.showColorPicker = false
                },
                onColorSelected = { color ->
                    ThemeManager.customColor.value = color
                    // Save the selected color to preferences
                    SettingsScreenModel.screenModelScope.launch {
                        PrefsManager.saveString(
                            PrefsResources.CUSTOM_COLOR,
                            colorToHex(color)
                        )
                    }
                }
            )
        }

        // app level settings
        if (LanguageSettings.showLanguageDialog) {
            LanguageSelectionDialog(
                onDismiss = { LanguageSettings.showLanguageDialog = false },
                onConfirm = { LanguageSettings.showLanguageDialog = false },
                initialSelection = when (AppLanguage.currentLanguage) {
                    Language.ENGLISH -> 0
                    Language.HINDI -> 1
                    Language.ODIA -> 2
                }
            )
        }
    }
}