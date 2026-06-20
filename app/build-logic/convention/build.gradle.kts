plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.gradlePlugin.agp)
    compileOnly(libs.gradlePlugin.kotlin)
    compileOnly(libs.gradlePlugin.compose)
    compileOnly(libs.gradlePlugin.ksp)
    compileOnly(libs.gradlePlugin.room)
}

gradlePlugin {
    plugins {
        register("kmpLibrary") {
            id = "template.kmp.library"
            implementationClass = "KmpLibraryConventionPlugin"
        }
        register("kmpCompose") {
            id = "template.kmp.compose"
            implementationClass = "KmpComposeConventionPlugin"
        }
        register("kmpFeatureApi") {
            id = "template.kmp.feature.api"
            implementationClass = "KmpFeatureApiConventionPlugin"
        }
        register("kmpFeatureImpl") {
            id = "template.kmp.feature.impl"
            implementationClass = "KmpFeatureImplConventionPlugin"
        }
        register("kmpCore") {
            id = "template.kmp.core"
            implementationClass = "KmpCoreConventionPlugin"
        }
        register("kmpDatabase") {
            id = "template.kmp.database"
            implementationClass = "KmpDatabaseConventionPlugin"
        }
        register("androidApplication") {
            id = "template.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
    }
}
