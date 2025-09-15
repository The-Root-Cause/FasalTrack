package com.therootcause.fasaltrack.client.farmer.registration.presentation.strings

interface RegistrationStrings {
    // Labels
    val screenTitle: String
    val nameLabel: String
    val aadhaarLabel: String
    val phoneLabel: String
    val addressLabel: String
    val villageLabel: String
    val districtLabel: String
    val stateLabel: String
    val registerButton: String

    // Placeholders (always in English)
    val namePlaceholder: String
    val aadhaarPlaceholder: String
    val phonePlaceholder: String
    val addressPlaceholder: String
    val villagePlaceholder: String
    val districtPlaceholder: String
    val statePlaceholder: String

    // Error / helper strings
    val errorInvalidOtp: String
    val welcomeMessage: String
    val loginButton: String
}

object EnglishRegistrationStrings : RegistrationStrings {
    override val screenTitle = "Registration"
    override val nameLabel = "Name"
    override val aadhaarLabel = "Aadhaar Number"
    override val phoneLabel = "Phone Number"
    override val addressLabel = "Address"
    override val villageLabel = "Village"
    override val districtLabel = "District"
    override val stateLabel = "State"
    override val registerButton = "Register"

    override val namePlaceholder = "e.g.: Ramesh Kumar"
    override val aadhaarPlaceholder = "e.g.: 123456789012"
    override val phonePlaceholder = "e.g.: 9876543210"
    override val addressPlaceholder = "e.g.: 123, Main Street"
    override val villagePlaceholder = "e.g.: Rampur"
    override val districtPlaceholder = "e.g.: Prayagraj"
    override val statePlaceholder = "e.g.: Uttar Pradesh"

    override val errorInvalidOtp = "Invalid OTP"
    override val welcomeMessage = "Welcome"
    override val loginButton = "Login"
}

object HindiRegistrationStrings : RegistrationStrings {
    override val screenTitle = "पंजीकरण"
    override val nameLabel = "नाम"
    override val aadhaarLabel = "आधार संख्या"
    override val phoneLabel = "फ़ोन नंबर"
    override val addressLabel = "पता"
    override val villageLabel = "गाँव"
    override val districtLabel = "ज़िला"
    override val stateLabel = "राज्य"
    override val registerButton = "पंजीकरण"

    // Placeholders remain in English
    override val namePlaceholder = "e.g.: Ramesh Kumar"
    override val aadhaarPlaceholder = "e.g.: 123456789012"
    override val phonePlaceholder = "e.g.: 9876543210"
    override val addressPlaceholder = "e.g.: 123, Main Street"
    override val villagePlaceholder = "e.g.: Rampur"
    override val districtPlaceholder = "e.g.: Prayagraj"
    override val statePlaceholder = "e.g.: Uttar Pradesh"

    override val errorInvalidOtp = "अमान्य OTP"
    override val welcomeMessage = "स्वागत है"
    override val loginButton = "लॉगिन"
}

object OdiaRegistrationStrings : RegistrationStrings {
    override val screenTitle = "ପଞ୍ଜିକରଣ"
    override val nameLabel = "ନାମ"
    override val aadhaarLabel = "ଆଧାର ସଂଖ୍ୟା"
    override val phoneLabel = "ଫୋନ୍ ନମ୍ବର"
    override val addressLabel = "ଠିକଣା"
    override val villageLabel = "ଗାଁ"
    override val districtLabel = "ଜିଲ୍ଲା"
    override val stateLabel = "ରାଜ୍ୟ"
    override val registerButton = "ପଞ୍ଜିକରଣ"

    // Placeholders remain in English
    override val namePlaceholder = "e.g.: Ramesh Kumar"
    override val aadhaarPlaceholder = "e.g.: 123456789012"
    override val phonePlaceholder = "e.g.: 9876543210"
    override val addressPlaceholder = "e.g.: 123, Main Street"
    override val villagePlaceholder = "e.g.: Rampur"
    override val districtPlaceholder = "e.g.: Prayagraj"
    override val statePlaceholder = "e.g.: Uttar Pradesh"

    override val errorInvalidOtp = "ଅବୈଧ OTP"
    override val welcomeMessage = "ସ୍ବାଗତମ୍"
    override val loginButton = "ଲଗଇନ୍"
}