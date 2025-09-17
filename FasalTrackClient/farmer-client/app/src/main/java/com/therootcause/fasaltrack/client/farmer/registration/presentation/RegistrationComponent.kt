package com.therootcause.fasaltrack.client.farmer.registration.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.kanhaji.basics.composables.KAppBar
import com.kanhaji.basics.composables.KButton
import com.therootcause.fasaltrack.client.farmer.home.presentation.HomeScreen
import com.therootcause.fasaltrack.client.farmer.registration.presentation.components.InputField
import com.therootcause.fasaltrack.client.farmer.registration.presentation.components.OtpInput
import com.therootcause.fasaltrack.client.farmer.registration.presentation.components.OtpStatus
import com.therootcause.fasaltrack.client.farmer.registration.presentation.strings.RegistrationLanguageManager
import com.therootcause.fasaltrack.client.farmer.util.toTitleCase

@Composable
fun RegistrationComponent(
    screenModel: RegistrationScreenModel
) {
    val navigator = LocalNavigator.currentOrThrow
    val registrationString = remember { RegistrationLanguageManager.currentStrings }
    Scaffold(
        topBar = { KAppBar(title = registrationString.screenTitle) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 32.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val fieldShape = RoundedCornerShape(16.dp)

//                SelectionContainer {
//                    Text(screenModel.testString)
//                }
//
                OtpInput(
                    otpLength = 6,
                    onOtpComplete = { enteredOtp, setStatus ->
                        if (enteredOtp == "123456") {
                            screenModel.testString = "true"
                            setStatus(OtpStatus.Success) // ✅ triggers green animation
                        } else {
                            screenModel.testString = "false"
                            setStatus(OtpStatus.Error)   // ❌ triggers red shake animation
                        }
                    }
                )

                InputField(
                    value = screenModel.name.toTitleCase(),
                    onValueChange = { screenModel.name = it },
                    label = { Text(registrationString.nameLabel) },
                    placeholder = { Text(registrationString.namePlaceholder) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = fieldShape
                )
                InputField(
                    value = screenModel.aadhaarNo,
                    onValueChange = { screenModel.aadhaarNo = it },
                    label = { Text(registrationString.aadhaarLabel) },
                    placeholder = { Text(registrationString.aadhaarPlaceholder) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = fieldShape
                )
                InputField(
                    value = screenModel.phoneNo,
                    onValueChange = { screenModel.phoneNo = it },
                    label = { Text(registrationString.phoneLabel) },
                    placeholder = { Text(registrationString.phonePlaceholder) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = fieldShape
                )
                InputField(
                    value = screenModel.address,
                    onValueChange = { screenModel.address = it },
                    label = { Text(registrationString.addressLabel) },
                    placeholder = { Text(registrationString.aadhaarPlaceholder) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = fieldShape
                )
                InputField(
                    value = screenModel.village,
                    onValueChange = { screenModel.village = it },
                    label = { Text(registrationString.villageLabel) },
                    placeholder = { Text(registrationString.villagePlaceholder) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = fieldShape
                )
                InputField(
                    value = screenModel.district,
                    onValueChange = { screenModel.district = it },
                    label = { Text(registrationString.districtLabel) },
                    placeholder = { Text(registrationString.districtPlaceholder) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = fieldShape
                )
                InputField(
                    value = screenModel.state,
                    onValueChange = { screenModel.state = it },
                    label = { Text(registrationString.stateLabel) },
                    placeholder = { Text(registrationString.statePlaceholder) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = fieldShape
                )

                Spacer(modifier = Modifier.height(24.dp))

                KButton(
                    onClick = {
//                        screenModel.registerApiCall()
                        navigator.push(HomeScreen)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = fieldShape
                ) {
                    Text(
                        registrationString.registerButton,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}