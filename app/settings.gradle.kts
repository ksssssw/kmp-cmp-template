rootProject.name = "KmpTemplate"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev") {
            mavenContent {
                includeGroupAndSubgroups("org.jetbrains.androidx")
            }
        }
    }
}

// App entry point
include(":androidApp")
// iOS KMP bridge (기존 :shared 유지 - iosApp Xcode 프로젝트가 Shared.framework를 소비)
include(":shared")

// Core modules
include(":core:model")
include(":core:database")
include(":core:network")
include(":core:data")
include(":core:ui")
include(":core:common")
include(":core:navigation")

// Feature modules (api: NavKey/contract, impl: UI/ViewModel)
include(":feature:home:api")
include(":feature:home:impl")
include(":feature:list:api")
include(":feature:list:impl")
include(":feature:detail:api")
include(":feature:detail:impl")
include(":feature:settings:api")
include(":feature:settings:impl")
