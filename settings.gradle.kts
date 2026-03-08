pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
    versionCatalogs {
        create("libs") {
            // Kotlin
            version("kotlin", "2.1.0")
            version("kotlinCompilerExtension", "1.5.15")
            
            // Android
            version("compileSdk", "35")
            version("minSdk", "26")
            version("targetSdk", "35")
            version("agp", "8.6.0")
            
            // Compose
            version("composeBom", "2024.04.00")
            version("composeActivity", "1.8.2")
            version("composeNavigation", "2.7.7")
            
            // Room
            version("room", "2.6.1")
            
            // Hilt
            version("hilt", "2.54")
            version("hiltNavigationCompose", "1.2.0")
            
            // Coroutines
            version("coroutines", "1.7.3")
            
            // AWS SDK
            version("awsSdk", "1.3.77")
            
            // Lifecycle
            version("lifecycle", "2.7.0")
            
            // Plugins
            plugin("android-application", "com.android.application").versionRef("agp")
            plugin("kotlin-android", "org.jetbrains.kotlin.android").versionRef("kotlin")
            plugin("kotlin-kapt", "org.jetbrains.kotlin.kapt").versionRef("kotlin")
            plugin("compose-compiler", "org.jetbrains.kotlin.plugin.compose").versionRef("kotlin")
            plugin("hilt", "com.google.dagger.hilt.android").versionRef("hilt")
            plugin("ksp", "com.google.devtools.ksp").version("2.1.0-1.0.29")
            
            // Compose BOM
            library("compose-bom", "androidx.compose", "compose-bom").versionRef("composeBom")
            library("compose-ui", "androidx.compose.ui", "ui").withoutVersion()
            library("compose-ui-graphics", "androidx.compose.ui", "ui-graphics").withoutVersion()
            library("compose-ui-tooling", "androidx.compose.ui", "ui-tooling").withoutVersion()
            library("compose-ui-tooling-preview", "androidx.compose.ui", "ui-tooling-preview").withoutVersion()
            library("compose-material3", "androidx.compose.material3", "material3").withoutVersion()
            library("compose-material-icons-extended", "androidx.compose.material", "material-icons-extended").withoutVersion()
            library("compose-activity", "androidx.activity", "activity-compose").versionRef("composeActivity")
            library("compose-navigation", "androidx.navigation", "navigation-compose").versionRef("composeNavigation")
            
            // Room
            library("room-runtime", "androidx.room", "room-runtime").versionRef("room")
            library("room-ktx", "androidx.room", "room-ktx").versionRef("room")
            library("room-compiler", "androidx.room", "room-compiler").versionRef("room")
            
            // Hilt
            library("hilt-android", "com.google.dagger", "hilt-android").versionRef("hilt")
            library("hilt-compiler", "com.google.dagger", "hilt-compiler").versionRef("hilt")
            library("hilt-navigation-compose", "androidx.hilt", "hilt-navigation-compose").versionRef("hiltNavigationCompose")
            
            // Coroutines
            library("coroutines-core", "org.jetbrains.kotlinx", "kotlinx-coroutines-core").versionRef("coroutines")
            library("coroutines-android", "org.jetbrains.kotlinx", "kotlinx-coroutines-android").versionRef("coroutines")
            
            // AWS SDK
            library("aws-bedrock-runtime", "aws.sdk.kotlin", "bedrockruntime").versionRef("awsSdk")
            
            // Lifecycle
            library("lifecycle-viewmodel-ktx", "androidx.lifecycle", "lifecycle-viewmodel-ktx").versionRef("lifecycle")
            library("lifecycle-viewmodel-compose", "androidx.lifecycle", "lifecycle-viewmodel-compose").versionRef("lifecycle")
            library("lifecycle-runtime-compose", "androidx.lifecycle", "lifecycle-runtime-compose").versionRef("lifecycle")
            
            // Core
            library("androidx-core-ktx", "androidx.core", "core-ktx").version("1.12.0")
        }
    }
}

rootProject.name = "Prakriti-Sahayak"
include(":app")
