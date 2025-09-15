package com.therootcause.fasaltrack.client.farmer.registration.presentation

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen

object RegistrationScreen: Screen {
    private fun readResolve(): Any = RegistrationScreen

    @Composable
    override fun Content() {

        val screenModel = rememberScreenModel { RegistrationScreenModel() }
        RegistrationComponent(screenModel)

    }
}