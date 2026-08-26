import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.withType
import org.gradle.testing.jacoco.plugins.JacocoPluginExtension
import org.gradle.testing.jacoco.tasks.JacocoReport

class AndroidJacocoConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("jacoco")
            }

            extensions.configure<JacocoPluginExtension> {
                toolVersion = "0.8.12"
            }

            val extension = extensions.getByType(CommonExtension::class.java)
            extension.buildTypes.configureEach {
                if (name == "debug") {
                    enableUnitTestCoverage = true
                }
            }

            tasks.withType<Test>().configureEach {
                configure<org.gradle.testing.jacoco.plugins.JacocoTaskExtension> {
                    isIncludeNoLocationClasses = true
                    excludes = listOf("jdk.internal.*")
                }
            }

            tasks.register<JacocoReport>("jacocoTestReport") {
                dependsOn("testDebugUnitTest")
                group = "Reporting"
                description = "Generate Jacoco coverage reports"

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
                    "**/*_Provides*Factory.class", "**/*_ViewBinding*.*", "**/KoinMeta*", "**/*ModuleGen*"
                )
                
                val debugTree = fileTree("${project.layout.buildDirectory.get()}/intermediates/javac/debug/classes") {
                    exclude(fileFilter)
                }
                val kotlinDebugTree = fileTree("${project.layout.buildDirectory.get()}/tmp/kotlin-classes/debug") {
                    exclude(fileFilter)
                }
                val libraryTree = fileTree("${project.layout.buildDirectory.get()}/intermediates/runtime_library_classes_dir/debug") {
                    exclude(fileFilter)
                }
                // Specifically for app module classes
                val appKotlinTree = fileTree("${project.layout.buildDirectory.get()}/intermediates/built_in_kotlinc/debug/compileDebugKotlin/classes") {
                    exclude(fileFilter)
                }
                
                val mainSrc = "${project.projectDir}/src/main/java"
                val mainSrcKotlin = "${project.projectDir}/src/main/kotlin"

                sourceDirectories.setFrom(files(mainSrc, mainSrcKotlin))
                classDirectories.setFrom(files(debugTree, kotlinDebugTree, libraryTree, appKotlinTree))
                executionData.setFrom(fileTree(project.layout.buildDirectory.get()) {
                    include("outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec")
                })
            }
        }
    }
}
