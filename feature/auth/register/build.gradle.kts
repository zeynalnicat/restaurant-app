plugins {
    id("greentasty.android.library.compose")
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.example.register"
}

dependencies {

    implementation(project(":core:common"))
    implementation(project(":uikit:foundation"))
    implementation(project(":uikit:components"))
    implementation(project(":core:network"))
    implementation(project(":feature:auth:shared"))

    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
}