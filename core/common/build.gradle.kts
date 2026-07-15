plugins {
    id("greentasty.android.library.compose")
    alias(libs.plugins.ksp)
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

    implementation(libs.androidx.activity.compose.v1130)
    implementation(libs.coil.kt.coil.compose)

    // koin
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    implementation(libs.androidx.navigation.runtime.ktx)
    ksp(libs.koin.ksp.compiler)
}
