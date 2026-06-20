plugins {
    alias(libs.plugins.templateKmpFeatureImpl)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.feature.list.impl"
    }
    sourceSets.commonMain.dependencies {
        implementation(projects.feature.list.api)
        implementation(projects.feature.detail.api)
        implementation(projects.core.data)
        implementation(projects.core.ui)
        implementation(projects.core.common)
    }
}
