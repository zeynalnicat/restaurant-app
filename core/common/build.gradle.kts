plugins {
    id("greentasty.android.library")
}

android {
    namespace = "com.example.greentasty.core.common"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.koin.android)
    implementation(libs.androidx.compose.runtime)
}
