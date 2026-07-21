pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Green&Tasty"
include(":app")

// Core modules
include(":core:common")
include(":core:network")
include(":core:database")
include(":core:validation")

// UI Kit modules
include(":uikit:foundation")
include(":uikit:components")

// Feature modules
include(":feature:auth")
include(":feature:auth:login")
include(":feature:auth:register")
include(":feature:dashboard")
include(":feature:dashboard:home")
include(":feature:dashboard:book_table")
include(":feature:dashboard:reservations")
include(":feature:dashboard:profile")
include(":feature:dashboard:shared")
include(":feature:dashboard:cart")
include(":feature:auth:reset_password")
