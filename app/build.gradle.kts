plugins {
    alias(libs.plugins.greentasty.android.application.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    id("com.google.gms.google-services")
    id("com.google.firebase.appdistribution")
}

val versionMajor = (project.findProperty("VERSION_MAJOR") as String).toInt()
val versionMinor = (project.findProperty("VERSION_MINOR") as String).toInt()
val versionPatch = (project.findProperty("VERSION_PATCH") as String).toInt()

firebaseAppDistributionDefault {
    appId = "1:907194046158:android:30a3202f83b691caf9a29f"
    val serviceAccountJson = System.getenv("FIREBASE_SERVICE_ACCOUNT")

    if (serviceAccountJson != null) {
        val file = File(System.getProperty("java.io.tmpdir"), "firebase-key.json")
        file.writeText(serviceAccountJson)

        serviceCredentialsFile = file.absolutePath
    }
    artifactType = "APK"
    releaseNotes = System.getenv("CI_MERGE_REQUEST_TITLE") 
        ?: System.getenv("CI_COMMIT_MESSAGE") 
        ?: "Manual build from local machine"
    testers = "nicatt.zeynalli@gmail.com, akuabass11@gmail.com, aytan.mirzayeva.qa@gmail.com, tofig_aghazada@epam.com, turabeybaliyevv@gmail.com"
}

android {
    namespace = "com.example.greentasty"



    signingConfigs {
        create("release") {
            val ciProjectDir = System.getenv("CI_PROJECT_DIR")
            if (ciProjectDir != null) {
                storeFile = file("$ciProjectDir/keystore.jks")
                storePassword = System.getenv("KEY_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    defaultConfig {
        val baseVersionName = "$versionMajor.$versionMinor.$versionPatch"
        val branchSlug = System.getenv("CI_COMMIT_REF_SLUG")
            ?.replace(Regex("[^a-zA-Z0-9-]"), "-")

        val releaseBranches = setOf("main", "master", "develop")

        val ciVersionName = if (branchSlug != null && branchSlug !in releaseBranches) {
            "$baseVersionName-$branchSlug"
        } else {
            baseVersionName
        }

        val ciBuildNumber = System.getenv("CI_PIPELINE_IID")?.toIntOrNull() ?: 1
        val semverVersionCode = (versionMajor * 10_000_000) + (versionMinor * 100_000) + (versionPatch * 1_000)

        applicationId = "com.example.greentasty"
        versionCode = semverVersionCode + ciBuildNumber
        versionName = ciVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {


        debug {

        }

        release {
            signingConfigs.findByName("release")?.let { config ->
                if (config.storeFile?.exists() == true) {
                    signingConfig = config
                }
            }
            isMinifyEnabled = true          
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )




        }

        create("qa") {
            initWith(getByName("debug"))
            applicationIdSuffix = ".qa"
            versionNameSuffix = "-qa"
            isDebuggable = true
            matchingFallbacks += listOf("debug")



        }
    }
    sourceSets {
        getByName("qa").setRoot("src/main")
    }
}

dependencies {
    // Feature Modules
    implementation(project(":feature:auth"))
    implementation(project(":feature:auth:login"))
    implementation(project(":feature:dashboard"))
    implementation(project(":feature:dashboard:home"))
    implementation(project(":feature:dashboard:book_table"))
    implementation(project(":feature:dashboard:reservations"))
    implementation(project(":feature:dashboard:profile"))
    implementation(project(":feature:auth:register"))
    implementation(project(":feature:dashboard:cart"))
    implementation(project(":feature:dashboard:shared"))

    // UI Kit Modules
    implementation(project(":uikit:foundation"))
    implementation(project(":uikit:components"))

    // Core Modules
    implementation(project(":core:common"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))

    // Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)

    // Serialization
    implementation(libs.kotlinx.serialization.json)

    // Koin DI

    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.annotations)
    ksp(libs.koin.ksp.compiler)

    // AndroidX
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.core.splashscreen)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    //Firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.analytics)
}
