plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "cloud.bothosting.authgram"
    compileSdk = 35

    defaultConfig {
        applicationId = "cloud.bothosting.authgram"
        minSdk = 23
        targetSdk = 35
        versionCode = 3
        versionName = "1.2"
    }
}
