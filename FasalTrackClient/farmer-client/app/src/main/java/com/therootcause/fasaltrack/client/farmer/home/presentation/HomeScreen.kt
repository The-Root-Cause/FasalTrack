package com.therootcause.fasaltrack.client.farmer.home.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen

object HomeScreen: Screen {
    private fun readResolve(): Any = HomeScreen

    @Composable
    override fun Content() {
        val screenModel = rememberScreenModel {
            HomeScreenModel()
        }
        HomeComponent(screenModel)
    }
}