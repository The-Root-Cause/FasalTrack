package com.kanhaji.basics.language

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Language
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.kanhaji.basics.entity.SettingItems
import com.kanhaji.basics.screens.settings.language.SettingsLanguageManager

object LanguageSettings {
    var showLanguageDialog by mutableStateOf(false)

    fun get(): List<SettingItems> {
        val items = mutableListOf<SettingItems>()

        items.add(
            SettingItems(
                id = "language",
                title = SettingsLanguageManager.currentStrings.languageTitle,
                description = SettingsLanguageManager.currentStrings.languageDescription,
                icon = Icons.Outlined.Language,
                onClick = {
                    showLanguageDialog = true
                }
            )
        )
        return items
    }
}