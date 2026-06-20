import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * feature:impl 모듈 컨벤션 플러그인.
 * Composable UI + ViewModel을 포함하는 실제 화면 구현 모듈.
 * kmp.library(KMP 타겟) + kmp.compose(CMP 의존성)를 조합한다.
 * 각 모듈의 build.gradle.kts에서 자신의 feature:api 의존성을 명시적으로 추가해야 한다.
 */
class KmpFeatureImplConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("template.kmp.library")
        pluginManager.apply("template.kmp.compose")

        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

        extensions.configure<KotlinMultiplatformExtension> {
            sourceSets.named("commonMain").configure {
                dependencies {
                    implementation(libs.findLibrary("koin-core").get())
                    implementation(libs.findLibrary("koin-compose").get())
                    implementation(libs.findLibrary("koin-compose-viewmodel").get())
                    implementation(libs.findLibrary("navigation3-ui").get())
                }
            }
            sourceSets.named("androidMain").configure {
                dependencies {
                    implementation(libs.findLibrary("koin-android").get())
                }
            }
        }
    }
}
