plugins {
    id("greentasty.android.library.compose")
}

android {
    namespace = "com.example.validation"
}

dependencies {

    implementation(project(":core:common"))
    implementation(project(":uikit:components"))
    implementation(project(":uikit:foundation"))

    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.ui)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}