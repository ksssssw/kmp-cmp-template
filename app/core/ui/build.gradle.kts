plugins {
    alias(libs.plugins.templateKmpCore)
    alias(libs.plugins.templateKmpCompose)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.core.ui"
    }
    sourceSets.commonMain.dependencies {
        implementation(projects.core.model)
        // 이미지 로딩이 필요하면 libs.bundles.coil 추가 (Kotlin 버전과 ABI 호환되는 coil 버전 사용).
    }
}
