plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.gms.google.service) apply false
    alias(libs.plugins.firebase.app.distribution) apply false
    id("greentasty.android.jacoco.aggregate")
}
