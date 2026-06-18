plugins {
    alias(libs.plugins.greentasty.android.application.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.greentasty"

    defaultConfig {
        applicationId = "com.example.greentasty"
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    // Feature Modules
    implementation(project(":feature:auth"))
    implementation(project(":feature:auth:login"))
    implementation(project(":feature:dashboard"))
    implementation(project(":feature:dashboard:home"))
    implementation(project(":feature:dashboard:book_table"))
    implementation(project(":feature:dashboard:reservations"))
    implementation(project(":feature:dashboard:profile"))
    implementation(project(":feature:auth:register"))
    implementation(project(":feature:dashboard:cart"))

    // UI Kit Modules
    implementation(project(":uikit:foundation"))
    implementation(project(":uikit:components"))

    // Core Modules
    implementation(project(":core:common"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))

    // Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)

    // Serialization
    implementation(libs.kotlinx.serialization.json)

    // Koin DI

    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    ksp(libs.koin.ksp.compiler)

    // AndroidX
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.core.splashscreen)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
