package com.therootcause.fasaltrack.client.farmer

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.kanhaji.basics.datastore.PrefsManager
import com.kanhaji.basics.screens.settings.SettingsScreen
import com.kanhaji.basics.theme.BasicKolorTheme
import com.therootcause.fasaltrack.client.farmer.registration.presentation.RegistrationScreen
import com.therootcause.fasaltrack.client.farmer.ui.theme.ClientfarmerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        PrefsManager.init(this)
        setContent {
            BasicKolorTheme {
                Navigator(RegistrationScreen) { navigator ->
                    SlideTransition(navigator)
                }
            }
        }
    }
}