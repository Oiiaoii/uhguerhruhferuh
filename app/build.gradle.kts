plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.barry.playground"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.barry.playground"
        minSdk = 26
        targetSdk = 34
        versionCode = 2
        versionName = "1.9"
    }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    androidResources { noCompress += listOf("js", "html") }
}
dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
