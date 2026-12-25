plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    jvm()
    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
        }
        jvmMain.dependencies {
            // Exposed and the SQLite driver, same versions as the Topic 10 notes
            implementation("org.xerial:sqlite-jdbc:3.51.0.0")
            implementation("org.jetbrains.exposed:exposed-core:1.0.0-rc-3")
            implementation("org.jetbrains.exposed:exposed-jdbc:1.0.0-rc-3")
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}