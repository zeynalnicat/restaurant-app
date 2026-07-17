plugins {
    id("greentasty.android.library.compose")
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.greentasty.feature.auth.login"
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":uikit:foundation"))
    implementation(project(":uikit:components"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))
    implementation(project(":core:validation"))

    implementation(libs.androidx.activity.compose.v1130)
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    implementation(libs.androidx.navigation.runtime.ktx)
    ksp(libs.koin.ksp.compiler)

    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.turbine)
    testImplementation(libs.kotlinx.coroutines.test)

    implementation(libs.play.services.auth.v2120)
}
