package org.example.guidedclimbs.ae2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.PasswordVisualTransformation

@Composable
fun LoginScreen(climbSystem: ClimbSystem) {
    val username = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val message = remember { mutableStateOf("Please log in") }

    Column {
        Text(message.value)
        OutlinedTextField(
            username.value,
            singleLine = true,
            label = { Text("Username") },
            onValueChange = { username.value = it }
        )
        OutlinedTextField(
            password.value,
            singleLine = true,
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(), // hides the password
            onValueChange = { password.value = it }
        )
        Button(onClick = {
            if (!climbSystem.loginSystem.login(username.value, password.value)) {
                message.value = "Incorrect login details"
            }
        }) { Text("Login") }
    }
}
