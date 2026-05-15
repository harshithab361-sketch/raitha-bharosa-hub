plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)

}

android {

    namespace = "com.example.raithabharosahub"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.raithabharosahub"
        minSdk = 24
        targetSdk = 34
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
}

dependencies {
    dependencies {

        implementation("androidx.activity:activity-compose:1.8.2")

        implementation("androidx.compose.ui:ui:1.6.0")
        implementation("androidx.compose.material3:material3:1.2.0")

        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

        implementation("androidx.room:room-runtime:2.6.1")
        implementation("androidx.room:room-ktx:2.6.1")

        implementation("com.squareup.retrofit2:retrofit:2.9.0")
        implementation("com.squareup.retrofit2:converter-gson:2.9.0")

        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    }
}