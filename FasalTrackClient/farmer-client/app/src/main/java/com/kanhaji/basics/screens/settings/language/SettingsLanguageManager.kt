package com.kanhaji.basics.screens.settings.language

import com.kanhaji.basics.language.AppLanguage
import com.kanhaji.basics.language.Language
import com.therootcause.fasaltrack.client.farmer.registration.presentation.strings.EnglishRegistrationStrings
import com.therootcause.fasaltrack.client.farmer.registration.presentation.strings.HindiRegistrationStrings
import com.therootcause.fasaltrack.client.farmer.registration.presentation.strings.OdiaRegistrationStrings
import com.therootcause.fasaltrack.client.farmer.registration.presentation.strings.RegistrationStrings

//object RegistrationLanguageManager {
//    val currentStrings: RegistrationStrings
//        get() = when (AppLanguage.currentLanguage) {
//            Language.ENGLISH -> EnglishRegistrationStrings
//            Language.HINDI -> HindiRegistrationStrings
//            Language.ODIA -> OdiaRegistrationStrings
//        }
//}


object SettingsLanguageManager {
    val currentStrings: SettingsLanguageStrings
        get() = when (AppLanguage.currentLanguage) {
            Language.ENGLISH -> EnglishSettingsStrings
            Language.HINDI -> HindiSettingsStrings
            Language.ODIA -> OdiaSettingsStrings
        }
}