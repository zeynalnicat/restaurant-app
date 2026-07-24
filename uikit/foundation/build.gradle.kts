plugins {
    id("greentasty.android.library.compose")
}

android {
    namespace = "com.example.greentasty.uikit.foundation"
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.ui.tooling.preview)
    debugImplementation(libs.androidx.ui.tooling)

    implementation(libs.colormath)
    implementation(libs.colormath.compose.ext)
}
