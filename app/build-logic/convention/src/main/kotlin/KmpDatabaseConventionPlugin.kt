import androidx.room.gradle.RoomExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KmpDatabaseConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("template.kmp.core")
        pluginManager.apply("com.google.devtools.ksp")
        pluginManager.apply("androidx.room")

        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

        extensions.configure<RoomExtension> {
            schemaDirectory("$projectDir/schemas")
        }

        extensions.configure<KotlinMultiplatformExtension> {
            sourceSets.commonMain.dependencies {
                implementation(libs.findLibrary("room-runtime").get())
                implementation(libs.findLibrary("sqlite-bundled").get())
            }
        }

        dependencies {
            add("kspAndroid", libs.findLibrary("room-compiler").get())
            add("kspIosArm64", libs.findLibrary("room-compiler").get())
            add("kspIosSimulatorArm64", libs.findLibrary("room-compiler").get())
        }
    }
}
