plugins {
    id("greentasty.android.library.compose")
}

android {
    namespace = "com.example.greentasty.uikit.components"
}

dependencies {
    implementation(project(":uikit:foundation"))
    implementation(project(":core:common"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.navigation.runtime.ktx)

    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    implementation(libs.colormath)
    implementation(libs.colormath.compose.ext)
}
