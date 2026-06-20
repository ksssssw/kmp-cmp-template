plugins {
    alias(libs.plugins.templateKmpFeatureApi)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.feature.detail.api"
    }
    sourceSets {
        commonMain.dependencies {
            // @Serializable 라우트 객체 + Navigator 확장만 여기에 정의
            api(projects.core.navigation)
        }
    }
}
