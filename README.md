# KMP / CMP 보일러플레이트

Kotlin Multiplatform + Compose Multiplatform 기반의 **Android / iOS 공용 앱 스타터 템플릿**.
멀티모듈 아키텍처, Gradle 컨벤션 플러그인, Navigation3 기반 탭/상세 네비게이션, offline-first 데이터 계층이
미리 배선되어 있어 새 프로젝트의 초기 셋업 비용을 줄여준다.

---

## 새 프로젝트 시작하기

### 1) 템플릿에서 생성

- **GitHub**: 이 저장소의 **"Use this template" → Create a new repository** 로 새 저장소를 만든다.
- 또는 직접 clone:
  ```bash
  git clone <this-repo> my-app && cd my-app
  ```

### 2) 초기화 스크립트 실행

리포 루트에서 대화형 스크립트를 실행하면 패키지명·앱 이름·플러그인 prefix 가 일괄 치환되고
git 히스토리가 초기화된다. 스크립트는 실행 후 스스로 삭제된다.

```bash
./init.sh
# 패키지 (예: com.acme.myapp)
# 앱 표시 이름 (예: MyApp)
# Gradle 컨벤션 플러그인 prefix [myapp]
```

### 3) 빌드

```bash
cd app
./gradlew :androidApp:assembleDebug      # Android
./gradlew :shared:assembleXCFramework    # iOS 프레임워크
```
> iOS 링크/테스트 태스크는 전체 Xcode 가 필요하다. `xcode-select` 가 Command Line Tools 를 가리키면
> `DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer ./gradlew ...` 로 지정한다.

iOS 서명·번들 ID 는 `app/iosApp/Configuration/Config.xcconfig` 의 `TEAM_ID` 등에서 설정한다.

---

## 무엇이 들어 있나

| 영역 | 내용 |
|------|------|
| **Gradle** | `build-logic` 컨벤션 플러그인 7종 + 버전 카탈로그(`libs.versions.toml`) |
| **DI** | Koin — core/feature 모듈 자동 조립, `initKoin()` 공통 진입점 |
| **네비게이션** | Navigation3 — 탭 상태 보존, iOS 스타일 push/pop 전환, api/impl 라우트 분리 |
| **데이터** | offline-first 샘플(Ktor 원격 → Room 캐시 → Repository → ViewModel), TTL 동기화 |
| **플랫폼 추상화** | `expect/actual` 팩토리 (HttpClient, Room Builder, DataStore) |
| **샘플 화면** | 탭 3개(Home / List / Settings) + push 상세(Detail) — ViewModel·Koin·라우트 인자 전달 예시 |

플레이스홀더 상태(`com.example.kmptemplate` / `KmpTemplate`)로도 그대로 빌드·실행된다.

모듈 구조, 컨벤션 플러그인, 의존성 규칙, 새 feature 추가 절차는 [`CLAUDE.md`](./CLAUDE.md) 참조.

---

## 요구 사항

- JDK 17+
- Android SDK (`app/local.properties` 의 `sdk.dir` 또는 `ANDROID_HOME`)
- iOS 빌드 시 Xcode

## 라이선스

[MIT](./LICENSE)
