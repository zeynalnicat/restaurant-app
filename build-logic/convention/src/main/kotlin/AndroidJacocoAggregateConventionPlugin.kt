import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.withType
import org.gradle.testing.jacoco.tasks.JacocoReport
import java.io.File

class AndroidJacocoAggregateConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("jacoco")

            tasks.register<JacocoReport>("jacocoFullReport") {
                group = "Reporting"
                description = "Generate an aggregate Jacoco coverage report for all modules"

                // Collect only feature modules that have unit tests
                val jacocoSubprojects = subprojects.filter { sub ->
                    val isFeature = sub.path.startsWith(":feature")
                    
                    val hasPlugin = sub.pluginManager.hasPlugin("com.android.application") ||
                            sub.pluginManager.hasPlugin("com.android.library") ||
                            sub.pluginManager.hasPlugin("kotlin") ||
                            sub.pluginManager.hasPlugin("java")

                    val hasTests = File(sub.projectDir, "src/test").exists()

                    isFeature && hasPlugin && hasTests
                }

                dependsOn(jacocoSubprojects.flatMap { it.tasks.withType<Test>() })

                reports {
                    xml.required.set(true)
                    html.required.set(true)
                }

                val fileFilter = listOf(
                    "**/R.class", "**/R$*.class", "**/BuildConfig.*", "**/Manifest*.*",
                    "**/*Test*.*", "android/**/*.*", "**/org/koin/**/*.*", "**/*_MembersInjector.class",
                    "**/Dagger*Component.class", "**/Dagger*Component${"$"}.class",
                    "**/Dagger*Component${"$"}.Builder.class", "**/*_Factory.class",
                    "**/*_Factory$*.class",
                    "**/*_Provides*Factory.class", "**/*_ViewBinding*.*", "**/KoinMeta*", "**/*ModuleGen*",
                    "**/*Entity.class", "**/*Dto.class", "**/injection/**/*.*", "**/model/**/*.*",
                    "**/*Contract*.*", "**/*Screen*.*", "**/*Preview*.*", "**/*Composable*.*"
                )

                val classDirs = jacocoSubprojects.map { sub ->
                    val buildDir = sub.layout.buildDirectory.get().asFile
                    sub.files(
                        sub.fileTree("$buildDir/intermediates/javac/debug/classes") { exclude(fileFilter) },
                        sub.fileTree("$buildDir/tmp/kotlin-classes/debug") { exclude(fileFilter) },
                        sub.fileTree("$buildDir/intermediates/runtime_library_classes_dir/debug") { exclude(fileFilter) },
                        sub.fileTree("$buildDir/intermediates/built_in_kotlinc/debug/compileDebugKotlin/classes") { exclude(fileFilter) },
                        sub.fileTree("$buildDir/classes/kotlin/main") { exclude(fileFilter) } // For non-android modules
                    )
                }

                val sourceDirs = jacocoSubprojects.map { sub ->
                    sub.files(
                        "${sub.projectDir}/src/main/java",
                        "${sub.projectDir}/src/main/kotlin"
                    )
                }

                val executionDataFiles = jacocoSubprojects.map { sub ->
                    val buildDir = sub.layout.buildDirectory.get().asFile
                    sub.fileTree(buildDir) {
                        include("outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec")
                        include("jacoco/testDebugUnitTest.exec")
                        include("outputs/unit_test_code_coverage/debug/testDebugUnitTest.exec")
                    }
                }

                classDirectories.setFrom(files(classDirs))
                sourceDirectories.setFrom(files(sourceDirs))
                executionData.setFrom(files(executionDataFiles))
            }
        }
    }
}
