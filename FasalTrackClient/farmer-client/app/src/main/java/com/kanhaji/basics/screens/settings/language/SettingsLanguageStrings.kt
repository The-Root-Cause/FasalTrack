package com.kanhaji.basics.screens.settings.language

interface SettingsLanguageStrings {

    val settingsTitle: String
    val appThemeTitle: String
    val appThemeDescription: String

    val pitchBlackTitle: String
    val pitchBlackDescription: String

    val dynamicColorTitle: String
    val dynamicColorDescription: String

    val appColorTitle: String
    val appColorDescription: String

    val colorizeBarsTitle: String
    val colorizeBarsDescription: String

    val languageTitle: String
    val languageDescription: String
}

object EnglishSettingsStrings : SettingsLanguageStrings {

    override val settingsTitle = "Settings"

    override val appThemeTitle = "App Theme"
    override val appThemeDescription = "Select the theme for app"

    override val pitchBlackTitle = "Pitch Black"
    override val pitchBlackDescription = "Useful for OLED displays to save battery"

    override val dynamicColorTitle = "Dynamic Color"
    override val dynamicColorDescription = "Enable wallpaper based colors"

    override val appColorTitle = "App Color"
    override val appColorDescription = "Select a color for your app"

    override val colorizeBarsTitle = "Colorize Bars"
    override val colorizeBarsDescription = "Colorize status and app bars"

    override val languageTitle = "Language"
    override val languageDescription = "Change App Language"
}

object HindiSettingsStrings : SettingsLanguageStrings {

    override val settingsTitle = "सेटिंग्स"

    override val appThemeTitle = "ऐप थीम"
    override val appThemeDescription = "ऐप के लिए थीम चुनें"

    override val pitchBlackTitle = "पिच ब्लैक"
    override val pitchBlackDescription = "OLED डिस्प्ले के लिए बैटरी बचाने में मददगार"

    override val dynamicColorTitle = "डायनामिक रंग"
    override val dynamicColorDescription = "वॉलपेपर आधारित रंग सक्षम करें"

    override val appColorTitle = "ऐप रंग"
    override val appColorDescription = "अपने ऐप के लिए रंग चुनें"

    override val colorizeBarsTitle = "बार को रंग दें"
    override val colorizeBarsDescription = "स्टेटस और ऐप बार को रंग दें"

    override val languageTitle = "भाषा"
    override val languageDescription = "ऐप की भाषा बदलें"
}

object OdiaSettingsStrings : SettingsLanguageStrings {

    override val settingsTitle = "ସେଟିଂସ୍"

    override val appThemeTitle = "ଆପ୍ ଥିମ୍"
    override val appThemeDescription = "ଆପ୍ ପାଇଁ ଥିମ୍ ବାଛନ୍ତୁ"

    override val pitchBlackTitle = "ପିଚ୍ ବ୍ଲାକ୍"
    override val pitchBlackDescription = "OLED ଡିସପ୍ଲେ ପାଇଁ ବ୍ୟାଟେରି ବଞ୍ଚାଇବାରେ ସାହାଯ୍ୟକାରୀ"

    override val dynamicColorTitle = "ଡାଇନାମିକ୍ କଲର୍"
    override val dynamicColorDescription = "ୱାଲପେପର୍ ଆଧାରିତ ରଙ୍ଗ ସକ୍ରିୟ କରନ୍ତୁ"

    override val appColorTitle = "ଆପ୍ କଲର୍"
    override val appColorDescription = "ଆପ୍ ପାଇଁ ରଙ୍ଗ ବାଛନ୍ତୁ"

    override val colorizeBarsTitle = "ବାରକୁ ରଙ୍ଗିନ କରନ୍ତୁ"
    override val colorizeBarsDescription = "ସ୍ଟେଟସ୍ ଏବଂ ଆପ୍ ବାରକୁ ରଙ୍ଗିନ କରନ୍ତୁ"

    override val languageTitle = "ଭାଷା"
    override val languageDescription = "ଆପ୍ ଭାଷା ପରିବର୍ତ୍ତନ କରନ୍ତୁ"
}
