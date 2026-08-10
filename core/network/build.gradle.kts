plugins {
    id("greentasty.android.library")
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.greentasty.core.network"

    buildFeatures{
        buildConfig = true
    }
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":core:database"))

    // Chucker — full in debug, no-op in release
    debugImplementation(libs.chucker)
    releaseImplementation(libs.chucker.no.op)

    // ktor
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.client.auth)
    implementation(libs.ktor.serialization.kotlinx.json)


    // koin
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    implementation(libs.androidx.navigation.runtime.ktx)
    ksp(libs.koin.ksp.compiler)

}
