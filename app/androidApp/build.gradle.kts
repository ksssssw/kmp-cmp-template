plugins {
    alias(libs.plugins.templateAndroidApp)
}

android {
    namespace = "com.example.kmptemplate"

    defaultConfig {
        applicationId = "com.example.kmptemplate"
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    // shared 모듈이 feature:*/impl과 navigation-compose를 포함
    implementation(projects.shared)

    implementation(libs.androidx.activity.compose)
    implementation(libs.koin.android)

    debugImplementation(libs.compose.uiTooling)
}
