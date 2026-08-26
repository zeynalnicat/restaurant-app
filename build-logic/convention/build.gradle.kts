plugins {
    `kotlin-dsl`
}

group = "com.example.greentasty.buildlogic"

dependencies {
    implementation(libs.android.gradlePlugin)
    implementation(libs.kotlin.gradlePlugin)
    implementation(libs.compose.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidLibrary") {
            id = "greentasty.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = "greentasty.android.library.compose"
            implementationClass = "AndroidLibraryComposeConventionPlugin"
        }
        register("androidApplication") {
            id = "greentasty.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidApplicationCompose") {
            id = "greentasty.android.application.compose"
            implementationClass = "AndroidApplicationComposeConventionPlugin"
        }
        register("androidJacoco") {
            id = "greentasty.android.jacoco"
            implementationClass = "AndroidJacocoConventionPlugin"
        }
        register("androidJacocoAggregate") {
            id = "greentasty.android.jacoco.aggregate"
            implementationClass = "AndroidJacocoAggregateConventionPlugin"
        }
    }
}
