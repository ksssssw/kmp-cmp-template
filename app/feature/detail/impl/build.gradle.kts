plugins {
    alias(libs.plugins.templateKmpFeatureImpl)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.feature.detail.impl"
    }
    sourceSets.commonMain.dependencies {
        implementation(projects.feature.detail.api)
        implementation(projects.core.ui)
    }
}
