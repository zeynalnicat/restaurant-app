plugins {
    id("greentasty.android.library.compose")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.greentasty.core.common"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.koin.android)
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.ui)

    // Serialization
    implementation(libs.kotlinx.serialization.json)
}
