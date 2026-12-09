package com.example.ucp2pam.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ucp2pam.ui.components.*
import com.example.ucp2pam.ui.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    vm: AuthViewModel,
    onLoginSuccess: () -> Unit,
    onGoRegister: () -> Unit
) {
    val state by vm.state.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { vm.clearError() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            "TernakKU",
            style = MaterialTheme.typography.displayLarge,
            color = Color.White
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Masuk untuk mengelola katalog hewan",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF8C8C8C)
        )
        Spacer(Modifier.height(24.dp))

        GrayscaleOutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        GrayscalePasswordTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth()
        )

        state.error?.let {
            Spacer(Modifier.height(8.dp))
            Text(
                it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelMedium
            )
        }

        Spacer(Modifier.height(16.dp))

        GrayscaleFilledButton(
            text = "Login",
            onClick = { vm.login(email, password, onLoginSuccess) },
            enabled = !state.isLoading,
            containerColor = Color.White,
            contentColor = Color.Black
        )

        TextButton(onClick = onGoRegister) {
            Text(
                "Belum punya akun? Daftar",
                color = Color(0xFF8C8C8C),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}