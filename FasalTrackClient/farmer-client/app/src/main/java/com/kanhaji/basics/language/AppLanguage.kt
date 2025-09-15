package com.kanhaji.basics.language

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object AppLanguage {
    var currentLanguage by mutableStateOf(Language.ENGLISH)
}