plugins {
    id("greentasty.android.library")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.greentasty.core.database"
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":uikit:foundation"))
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
    implementation(libs.koin.android)

    implementation(libs.androidx.security.crypto)
    implementation(libs.androidx.datastore.preferences)


    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    ksp(libs.koin.ksp.compiler)

}
