package com.therootcause.fasaltrack.client.farmer.registration.presentation.strings

import com.kanhaji.basics.language.AppLanguage
import com.kanhaji.basics.language.Language

object RegistrationLanguageManager {
    val currentStrings: RegistrationStrings
        get() = when (AppLanguage.currentLanguage) {
            Language.ENGLISH -> EnglishRegistrationStrings
            Language.HINDI -> HindiRegistrationStrings
            Language.ODIA -> OdiaRegistrationStrings
        }
}
