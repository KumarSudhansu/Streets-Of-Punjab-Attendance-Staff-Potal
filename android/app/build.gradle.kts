plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.streetsofpunjab.staff"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.streetsofpunjab.staff"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
