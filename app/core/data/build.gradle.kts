plugins {
    alias(libs.plugins.templateKmpCore)
}

kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.core.data"
    }
    sourceSets {
        commonMain.dependencies {
            // feature가 도메인 모델·공통 모듈을 core:data를 통해 소비하므로 api 노출
            api(projects.core.model)
            api(projects.core.common)
            implementation(projects.core.database)
            implementation(projects.core.network)
            implementation(libs.koin.core)
        }
        commonTest.dependencies {
            implementation(libs.kotlinx.coroutines.test)
        }
    }
}
