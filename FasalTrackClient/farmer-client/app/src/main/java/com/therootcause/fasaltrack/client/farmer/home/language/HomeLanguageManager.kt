package com.therootcause.fasaltrack.client.farmer.home.language

import com.kanhaji.basics.language.AppLanguage
import com.kanhaji.basics.language.Language

object HomeLanguageManager {
    val currentStrings: HomeStrings
        get() = when (AppLanguage.currentLanguage) {
            Language.ENGLISH -> EnglishHomeStrings
            Language.HINDI -> HindiHomeStrings
            Language.ODIA -> OdiaHomeStrings
        }
}