plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "org.circleopensearch"
    compileSdk = 35
    defaultConfig { applicationId = "org.circleopensearch"; minSdk = 29; targetSdk = 35; versionCode = 13; versionName = "0.5.2" }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
