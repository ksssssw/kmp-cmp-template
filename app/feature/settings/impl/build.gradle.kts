plugins {
    alias(libs.plugins.templateKmpFeatureImpl)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.feature.settings.impl"
    }
    sourceSets.commonMain.dependencies {
        implementation(projects.feature.settings.api)
        implementation(projects.core.data)
        implementation(projects.core.ui)
        implementation(projects.core.common)
    }
}
