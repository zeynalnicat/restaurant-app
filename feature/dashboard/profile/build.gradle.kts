plugins {
    id("greentasty.android.library.compose")
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.greentasty.feature.dashboard.profile"
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":uikit:foundation"))
    implementation(project(":uikit:components"))
    implementation(project(":core:network"))
    implementation(project(":feature:dashboard:shared"))
    implementation(project(":core:validation"))
    implementation(project(":core:database"))
    implementation(project(":feature:auth:login"))

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.navigation.runtime.ktx)

    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    ksp(libs.koin.ksp.compiler)


    // Ktor
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.client.auth)

    // icons
    implementation(libs.androidx.compose.material.icons.extended)

    // room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
}
