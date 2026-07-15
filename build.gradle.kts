plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.gms.google.service) apply false
    alias(libs.plugins.firebase.app.distribution) apply false
}

tasks.register<Exec>("generateChangelog") {
    group = "versioning"
    description = "Generates a new version section in CHANGELOG.md from git commits."
    
    commandLine("bash", "./scripts/generate-changelog.sh")
}
