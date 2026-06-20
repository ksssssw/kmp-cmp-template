plugins {
    alias(libs.plugins.templateKmpFeatureImpl)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.feature.home.impl"
    }
    sourceSets.commonMain.dependencies {
        implementation(projects.feature.home.api)
        implementation(projects.feature.settings.api)
        implementation(projects.core.data)
        implementation(projects.core.ui)
        implementation(projects.core.common)
    }
}
