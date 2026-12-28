plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "br.com.nossoencontro"
    compileSdk = 35
    defaultConfig {
        applicationId = "br.com.nossoencontro"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
dependencies {
    implementation("org.jitsi.react:jitsi-meet-sdk:13.4.0") { isTransitive = true }
}
