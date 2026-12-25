package org.example.guidedclimbs.ae2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import java.io.File
import java.time.LocalDate

fun main() {
    // Load the database before the window opens. The database is in the top-level project folder,
    // but the program might be run from either that folder or from the desktopApp folder.
    val filename = if (File("../guided_climbs.db").exists()) "../guided_climbs.db" else "guided_climbs.db"
    DatabaseSetup.connect(filename)
    val climbSystem = DatabaseSetup.createClimbSystem(LocalDate.now().toString())

    application {
        Window(onCloseRequest = ::exitApplication, title = "Guided Mountain Climbs") {
            App(climbSystem)
        }
    }
}
