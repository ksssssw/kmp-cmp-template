# KMP/CMP Boilerplate — CLAUDE.md

Kotlin Multiplatform + Compose Multiplatform 기반 Android / iOS 공용 앱 템플릿.
플레이스홀더 패키지는 `com.example.kmptemplate`, 컨벤션 플러그인 prefix 는 `template.*` 이며,
`./init.sh` 로 새 프로젝트에 맞게 일괄 치환한다.

---

## Gradle 루트

**`app/` 디렉토리가 Gradle 루트.** 모든 Gradle 명령은 `app/` 에서 실행한다.

```bash
cd app
./gradlew :androidApp:assembleDebug   # Android 앱 빌드
./gradlew :shared:assembleXCFramework # iOS 프레임워크 빌드
./gradlew :core:data:build            # 특정 모듈 빌드
./gradlew projects                    # 전체 모듈 목록
```

> iOS 링크/테스트 태스크는 전체 Xcode 필요. CLT 만 선택돼 있으면
> `DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer ./gradlew ...`.

---

## 모듈 구조

```
app/
├── build-logic/         # Convention plugin (template.kmp.*)
├── androidApp/          # :androidApp — Android 진입점 (AppApplication, MainActivity)
├── shared/              # :shared — iOS 브릿지(Shared.framework) + 네비게이션 조립(AppRoot)
├── core/
│   ├── common/          # :core:common — Koin DI, DataStore, dispatchers, TimeProvider, IdGenerator
│   ├── model/           # :core:model — 도메인 모델 (샘플: Item)
│   ├── database/        # :core:database — Room 엔티티/DAO (Room + KSP) (샘플: ItemEntity/ItemDao)
│   ├── network/         # :core:network — Ktor 클라이언트 (샘플: SampleApi)
│   ├── data/            # :core:data — Repository 구현체, offline-first 캐시 전략
│   ├── ui/              # :core:ui — 공통 CMP 테마(AppTheme) 및 컴포넌트
│   └── navigation/      # :core:navigation — NavigationState, Navigator, TopLevelSceneStrategy
└── feature/
    ├── home/{api,impl}      # 탭
    ├── list/{api,impl}      # 탭 — ViewModel + Koin + Repository 동작 예시
    ├── detail/{api,impl}    # push 상세 — 라우트 인자(itemId) 전달 예시
    └── settings/{api,impl}  # 탭
```

### feature:api vs feature:impl 분리 이유

`feature:api`에 라우트 계약만 정의해 모듈 간 순환 의존을 차단한다.

- **`feature:X:api`** — `@Serializable data object/class XRoute : NavKey` 등 계약만. Composable/ViewModel 없음. **commonMain**.
- **`feature:X:impl`** — Composable UI, ViewModel, Koin 모듈 구현.

`:shared`가 모든 `feature:*:api`, `feature:*:impl`에 의존해 `AppRoot`에서 화면을 등록한다.
다른 feature로 이동할 때는 `feature:Y:api`만 의존한다.

---

## Convention Plugin

`build-logic/` included build 에서 제공. `alias(libs.plugins.template*)` 로 사용.

| Plugin ID | 사용 모듈 | 역할 |
|-----------|---------|------|
| `template.kmp.library` | 모든 KMP 라이브러리의 기반 | `kotlin.multiplatform` + `com.android.kotlin.multiplatform.library` + iOS 타겟 |
| `template.kmp.compose` | CMP 모듈 | `org.jetbrains.compose` + Compose 의존성 |
| `template.kmp.feature.api` | `feature:*/api` | library + coroutines-core + serialization-core + kotlinSerialization |
| `template.kmp.feature.impl` | `feature:*/impl` | library + compose + Koin compose |
| `template.kmp.core` | `core:*` (common 제외) | library + coroutines-core |
| `template.kmp.database` | `core:database` | core + KSP + Room + SQLite bundled |
| `template.android.application` | `androidApp/` | `com.android.application` + Compose |

### compileSdk / minSdk

각 KMP 라이브러리 모듈의 `build.gradle.kts`에서 명시한다.

```kotlin
kotlin {
    androidLibrary {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        namespace = "com.example.kmptemplate.<module_path>"
    }
}
```

---

## 의존성 규칙

```
:androidApp       → :shared
:shared           → :feature:*:api, :feature:*:impl (네비게이션 조립)
:feature:*:impl   → :feature:*:api (자신), :feature:Y:api (이동 대상), :core:data, :core:ui, :core:common
:feature:*:api    → :core:navigation (라우트/Navigator 확장)
:core:data        → :core:database, :core:network, :core:model, :core:common
:core:ui          → :core:model
:core:*           → :core:common (common 자신 제외)
```

**금지**: `feature:A:impl → feature:B:impl` (직접 impl 참조 금지, 순환 위험).

> **Android KMP 주의**: `implementation` 의존성은 Android 컴파일 시 transitive 비노출.
> `:shared`가 각 `feature:*:api`를 명시 선언하는 이유다 (iOS Kotlin/Native는 규칙이 다름).

---

## 패키지 네이밍

`com.example.kmptemplate.<module_path>` — 예: `com.example.kmptemplate.feature.list.impl`.

---

## Navigation

**Navigation3** 사용 — `navigation3-ui` + `navigation3-runtime` (KMP, iosArm64 지원). Android/iOS 공통으로 `shared/commonMain` 구현.

- `core:navigation` — `NavigationState`, `Navigator`, `TopLevelSceneStrategy` (탭 전환 시 각 탭 상태 보존), `NavTransitions`
- `shared/.../AppRoot.kt`: `NavDisplay` + `entryProvider { xEntryBuilder(navigator) }` 진입점
- `shared/.../navigation/TopLevelDestination.kt`: 바텀탭 enum (icon, label, route)
- `shared/.../navigation/AppNavConfig.kt`: `SavedStateConfiguration` + 각 Route polymorphic serializer 등록
- Route: 각 `feature:api/commonMain` 에 `@Serializable data object/class XRoute : NavKey`
- 각 `feature:impl` 에 `xEntryBuilder(navigator)` → `entryProvider` 블록에서 호출
- 진입점: Android `MainActivity` / iOS `MainViewController` → `AppRoot()`

---

## 새 feature 추가 체크리스트

1. `feature/<name>/api/` + `build.gradle.kts` (`templateKmpFeatureApi`)
2. `feature/<name>/impl/` + `build.gradle.kts` (`templateKmpFeatureImpl`)
3. `settings.gradle.kts`에 `include(":feature:<name>:api", ":feature:<name>:impl")`
4. `feature/<name>/api/src/commonMain/`에 `@Serializable data object XRoute : NavKey`
5. `feature/<name>/impl/src/commonMain/`에 Screen + `xEntryBuilder(navigator)`
6. `shared/build.gradle.kts`의 `commonMain.dependencies`에 api, impl 추가
7. `shared/.../AppRoot.kt`의 `entryProvider { }`에 `xEntryBuilder(navigator)` 호출
8. `shared/.../navigation/AppNavConfig.kt`의 `SerializersModule`에 polymorphic subclass 추가
9. 탭이라면 `shared/.../navigation/TopLevelDestination.kt` enum에도 추가

---

## Koin DI

공통 진입점은 `shared/commonMain/.../di/InitKoin.kt`의 `initKoin(config)`.
core 등록(`appCoreModules()`: commonModule + databaseModule + networkModule + dataModule) +
feature 등록(`featureModules()`) + 앱 시작 시 백그라운드 동기화(`DataSyncInitializer`)를 담당한다.

- **Android**: `AppApplication.onCreate()` → `initKoin { androidContext(...) }`
- **iOS**: `iOSApp.swift` `init()` → `MainViewControllerKt.doInitKoin()` → 공통 `initKoin(config = null)`
- Context 의존 객체(DataStore 경로, Room Builder)는 각 core 모듈의 `expect val xxxPlatformModule: Module`로 분리

새 feature ViewModel 추가 시:
1. `feature:X:impl`에 `val xModule = module { viewModel { XViewModel(get()) } }` (`org.koin.core.module.dsl.viewModel`)
2. `InitKoin.kt`의 `featureModules()` 목록에 추가
3. 화면에서 `koinViewModel()`(`org.koin.compose.viewmodel`)로 주입 — 예시: `feature/list/impl`의 `ListViewModel`/`ListScreen`

---

## 데이터 계층 (offline-first 샘플)

`core:data`의 `DefaultItemRepository`가 패턴을 보여준다:

- `observeItems()` — 항상 로컬 Room(`ItemDao`)을 단일 진실 공급원으로 관찰
- `syncIfStale()` — `SyncMetadataDao`로 TTL을 확인, 만료 시에만 `SampleApi`(Ktor) 호출 후 DB 교체
- 실패 시 캐시 유무에 따라 `SyncResult`(SYNCED / SKIPPED_FRESH / FAILED_WITH_CACHE / FAILED_NO_CACHE)
- 앱 시작 시 `DataSyncInitializer`가 fire-and-forget 으로 동기화 트리거

실제 도메인으로 교체 시 `Item`(model) / `ItemEntity`+`ItemDao`(database) / `SampleApi`(network) /
`DefaultItemRepository`(data) 를 대체하면 된다.

---

## iOS 빌드 구조

`iosApp/` Xcode 프로젝트가 `Shared.framework`를 임포트한다.
`shared/` 모듈이 iOS 브릿지이자 네비게이션 조립 역할을 담당한다.
`shared/commonMain/AppRoot.kt` → `NavDisplay` + `entryProvider` → feature 화면들이 iOS/Android 동일하게 동작한다.
서명/번들 ID 는 `app/iosApp/Configuration/Config.xcconfig`.
