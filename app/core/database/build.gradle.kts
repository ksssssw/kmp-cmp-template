plugins {
    alias(libs.plugins.templateKmpDatabase)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.core.database"
    }
    sourceSets.commonMain.dependencies {
        implementation(projects.core.model)
        implementation(libs.kotlinx.serialization.json)
        implementation(libs.koin.core)
    }
}
