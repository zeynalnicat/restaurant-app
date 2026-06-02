plugins {
    id("greentasty.android.library")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.greentasty.core.database"
}

dependencies {
    implementation(project(":core:common"))
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
    implementation(libs.koin.android)
}
