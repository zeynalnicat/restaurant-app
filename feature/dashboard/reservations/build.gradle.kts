plugins {
    id("greentasty.android.library.compose")
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.greentasty.feature.dashboard.reservations"
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":uikit:foundation"))
    implementation(project(":uikit:components"))
    implementation(project(":core:network"))
    implementation(project(":feature:dashboard:shared"))
    implementation(project(":core:database"))

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.foundation)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.navigation.runtime.ktx)
    implementation(libs.androidx.ui.tooling.preview)

    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    debugImplementation(libs.androidx.ui.tooling)
    ksp(libs.koin.ksp.compiler)

    // Ktor
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)

    // Serialization
    implementation(libs.kotlinx.serialization.json)

    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.turbine)
    testImplementation(libs.ktor.client.mock)

    //ZXing ("Zebra Crossing") - for generating QR
    implementation(libs.core)

    // coil
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    // room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
}
