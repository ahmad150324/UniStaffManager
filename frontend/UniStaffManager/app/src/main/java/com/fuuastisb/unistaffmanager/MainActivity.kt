package com.fuuastisb.unistaffmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.fuuastisb.unistaffmanager.ui.theme.UniStaffManagerTheme
import com.fuuastisb.unistaffmanager.ui.auth.login.LoginScreen
import com.fuuastisb.unistaffmanager.ui.auth.login.LoginViewModel
import com.fuuastisb.unistaffmanager.ui.navigation.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: LoginViewModel by viewModels()
            UniStaffManagerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        AppNavGraph()
                    }
                }
            }
        }
    }
}