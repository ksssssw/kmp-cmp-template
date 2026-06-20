plugins {
    alias(libs.plugins.templateKmpLibrary)
    alias(libs.plugins.templateKmpCompose)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.core.navigation"
    }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.navigation3.runtime)
            implementation(libs.navigation3.ui)
        }
    }
}
