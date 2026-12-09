package com.example.ucp2pam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.first
import com.example.ucp2pam.data.local.TokenManager
import com.example.ucp2pam.navigation.AppNavigation
import com.example.ucp2pam.navigation.Routes
import com.example.ucp2pam.ui.theme.UCP2PAMTheme
import com.example.ucp2pam.ui.viewmodel.AuthViewModel
import com.example.ucp2pam.ui.viewmodel.HewanViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UCP2PAMTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.Black) {
                    val context = LocalContext.current
                    val authVm: AuthViewModel = viewModel()
                    val hewanVm: HewanViewModel = viewModel()
                    var start by remember { mutableStateOf<String?>(null) }

                    LaunchedEffect(Unit) {
                        val token = TokenManager(context).token.first()
                        start = if (token.isNullOrEmpty()) Routes.LOGIN else Routes.LIST
                    }

                    start?.let {
                        AppNavigation(startDestination = it, authVm = authVm, hewanVm = hewanVm)
                    }
                }
            }
        }
    }
}