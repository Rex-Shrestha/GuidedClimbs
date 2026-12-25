package org.example.guidedclimbs.ae2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun App(climbSystem: ClimbSystem) {
    // Observer pattern: the state is updated when somebody logs in or out.
    // This is inside remember, so the observer is only added once.
    val userState = remember {
        val state = mutableStateOf<User?>(null)
        climbSystem.loginSystem.addObserver { state.value = it }
        state
    }
    val user = userState.value

    MaterialTheme {
        Column(Modifier.padding(16.dp)) {
            Text("Guided Mountain Climbs", fontSize = 24.sp)

            if (user == null) {
                LoginScreen(climbSystem)
            } else {
                Text("Logged in as ${user.name}")
                Button(onClick = { climbSystem.loginSystem.logout() }) { Text("Logout") }
                Spacer(Modifier.height(16.dp))
                Text(if (user is Staff) "You are a staff member" else "You are a tourist")
            }
        }
    }
}
