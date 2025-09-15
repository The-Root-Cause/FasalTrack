package com.kanhaji.basics.language

import androidx.compose.runtime.Composable
import com.kanhaji.basics.composables.RadioItem
import com.kanhaji.basics.composables.RadioSelectionDialog
import com.therootcause.fasaltrack.client.farmer.util.toTitleCase

@Composable
fun LanguageSelectionDialog(
    initialSelection: Int? = null,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    RadioSelectionDialog(
        title = "Select Language",
        options = listOf(
            RadioItem(
                label = Language.ENGLISH.toString().toTitleCase(),
                onClick = {
                    AppLanguage.currentLanguage = Language.ENGLISH
                }
            ),
            RadioItem(
                label = Language.HINDI.toString().toTitleCase(),
                onClick = {
                    AppLanguage.currentLanguage = Language.HINDI
                }
            ),
            RadioItem(
                label = Language.ODIA.toString().toTitleCase(),
                onClick = {
                    AppLanguage.currentLanguage = Language.ODIA
                }
            )
        ),
        initialSelection = initialSelection,
        onDismiss = onDismiss,
        onConfirm = onConfirm
    )
}