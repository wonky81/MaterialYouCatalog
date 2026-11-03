# MaterialYouCatalog System Specification (`system_spec.md`)

> **Revision History**
>
> | 버전 | 날짜 | 작성자 | 내용 |
> |------|------|--------|------|
> | 1.0.0 | 2026-09-29 | Harness Init | 초기 사양서 작성 (현행 코드베이스 기준) |
> | 1.0.1 | 2026-10-31 | Designer | Snackbar를 미구현 항목으로 정정하고 실제 화면 요구사항 등록 |
> | 1.0.2 | 2026-11-02 | Codex | Swipe to Dismiss 복구 동작 및 전체 데모 소스 보기 요구사항 등록 |
> | 1.0.3 | 2026-11-02 | Designer | Travel Home 쇼케이스 요구사항 등록 |
> | 1.0.4 | 2026-11-02 | Designer | 금융·웰니스·우주 탐험 쇼케이스 세 종 요구사항 등록 |
> | 1.0.3 | 2026-11-02 | Designer | 여행 앱 홈 쇼케이스 요구사항 등록 |
> | 1.0.5 | 2026-11-03 | Designer | 시스템 navigation bar와 화면 콘텐츠의 inset 처리 요구사항 등록 |

---

## 1. 프로젝트 개요

**MaterialYouCatalog**는 Android Jetpack Compose Material 3(Material You) 컴포넌트를 카탈로그 형식으로 소개하고, 소스 코드 뷰어를 제공하는 학습용 앱입니다.

- **패키지명**: `wonky.product.materialyoucatalog`
- **Application ID**: `wonky.product.materialyoucatalog`
- **minSdk**: 21, **targetSdk**: 35, **compileSdk**: 35
- **언어**: Kotlin
- **UI 프레임워크**: Jetpack Compose + Material 3
- **DI**: Hilt (dagger.hilt.android)
- **OS**: Windows (Gradle 실행 시 `./gradlew.bat` 사용)

---

## 2. 아키텍처 개요

```
[MainActivity]
    └── [MainViewModel (Hilt)]
            └── Navigation Host (Compose NavController)
                    ├── UI Screens (Composable)
                    └── Components (Material You 컴포넌트 카탈로그)
```

- **패턴**: MVVM (ViewModel + Compose UI)
- **네비게이션**: Navigation Compose (`androidx.navigation:navigation-compose`)
- **상태 관리**: StateFlow / Compose State

---

## 3. 디렉터리 구조

```
app/src/main/java/wonky/product/materialyoucatalog/
├── MainActivity.kt                  # 앱 진입점, NavHost 설정
├── MainViewModel.kt                 # 메인 ViewModel
├── ad/
│   └── FullScreenAd.kt             # 광고(Admob) 관련
├── core/
│   ├── BaseApplication.kt           # Hilt Application 클래스
│   ├── Links.kt                     # 링크 상수
│   ├── PrefHelper.kt                # SharedPreferences 헬퍼
│   ├── SourceCodeAppender.kt        # 소스 코드 추가 유틸
│   └── sourcecode_viewer/
│       ├── CodeViewer.kt            # 코드 뷰어 컴포넌트
│       └── ElementsSourceCode.kt   # 컴포넌트별 소스 코드 데이터
├── playground/
│   └── RegexTest.kt                 # 개발 테스트용
└── ui/
    ├── components/                  # Material You 컴포넌트 카탈로그
    │   ├── actions/                 # Buttons
    │   ├── animation/              # AnimateAsState, AnimatedContent 등
    │   ├── communication/          # ProgressIndicator
    │   ├── containment/            # Cards
    │   ├── dialog/                 # Dialogs
    │   ├── navigation/             # BottomAppBar, NavigationBar, TopAppBar 등
    │   ├── selection/              # Chips, DropdownMenus, Slider
    │   ├── style/                  # 스타일 관련
    │   └── textinputs/             # 텍스트 입력
    ├── drawer/                      # 네비게이션 드로어
    ├── screen/                      # 메인 화면
    └── theme/                       # 앱 테마 (Color, Typography, Theme)
```

---

## 4. 주요 의존성

| 라이브러리 | 용도 |
|-----------|------|
| Jetpack Compose + Material 3 | UI 프레임워크 |
| Hilt (2.44) | 의존성 주입 |
| Navigation Compose | 화면 전환 |
| Material Icons Extended | 아이콘 |
| Accompanist (insets, systemuicontroller, webview) | Compose 유틸리티 |
| Coil Compose | 이미지 로딩 |
| AdMob | 광고 |
| JUnit 4 | 단위 테스트 |
| Espresso | UI 테스트 |
| Compose UI Test (ui-test-junit4) | Compose UI 테스트 |

---

## 5. 테스트 구조

```
app/src/test/java/wonky/product/materialyoucatalog/
└── (단위 테스트 - JUnit 4)

app/src/androidTest/java/wonky/product/materialyoucatalog/
└── ExampleInstrumentedTest.kt       # 기본 계측 테스트
```

---

## 6. 빌드 환경

- **OS**: Windows
- **Gradle 실행**: `./gradlew.bat` (프로젝트 루트 기준)
- **주요 태스크**:
  - 단위 테스트: `./gradlew.bat :app:testDebugUnitTest`
  - 전체 빌드: `./gradlew.bat :app:assembleDebug`
  - UI 테스트: `./gradlew.bat :app:connectedDebugAndroidTest`

## 7. Material 3 컴포넌트 구현 현황

공식 Material Design 3 사이트(https://m3.material.io/components) 기준 컴포넌트 목록과 현재 구현 현황입니다.

### 7.1 구현됨 (Implemented)

| 컴포넌트 명 | 공식 문서 링크 | 구현 위치 |
|-------------|----------------|-----------|
| App bars | [문서 링크](https://developer.android.com/develop/ui/compose/components/app-bars) | `AppBarScreen.kt` |
| Badges | [문서 링크](https://developer.android.com/develop/ui/compose/components/badge) | `BadgeScreen.kt` |
| Buttons | [문서 링크](https://developer.android.com/develop/ui/compose/components/button) | `ButtonScreen.kt` |
| Cards | [문서 링크](https://developer.android.com/develop/ui/compose/components/card) | `CardScreen.kt` |
| Carousel | [문서 링크](https://developer.android.com/develop/ui/compose/components/carousel) | `CarouselScreen.kt` |
| Chips | [문서 링크](https://developer.android.com/develop/ui/compose/components/chip) | `ChipScreen.kt` |
| Date pickers| [문서 링크](https://developer.android.com/develop/ui/compose/components/datepickers) | `DatePickerScreen.kt` |
| Dialogs | [문서 링크](https://developer.android.com/develop/ui/compose/components/dialog) | `DialogScreen.kt` |
| Menus | [문서 링크](https://developer.android.com/develop/ui/compose/components/menu) | `DropdownMenuScreen.kt` |
| Navigation bar| [문서 링크](https://developer.android.com/develop/ui/compose/components/navigation-bar)| `NavigationBarScreen.kt`|
| Navigation drawer|[문서 링크](https://developer.android.com/develop/ui/compose/components/navigation-drawer)| `NavigationDrawerScreen.kt`|
| Navigation rail| [문서 링크](https://developer.android.com/develop/ui/compose/components/navigation-rail)| `NavigationRailScreen.kt` |
| Progress indicators| [문서 링크](https://developer.android.com/develop/ui/compose/components/progress) | `ProgressIndicatorsScreen.kt`|
| Search | [문서 링크](https://developer.android.com/develop/ui/compose/components/search) | `SearchBarScreen.kt` |
| Sliders | [문서 링크](https://developer.android.com/develop/ui/compose/components/slider) | `SliderScreen.kt` |
| Tabs | [문서 링크](https://developer.android.com/develop/ui/compose/components/tab) | `TabScreen.kt` |
| Text fields | [문서 링크](https://developer.android.com/develop/ui/compose/components/textfield) | `TextFieldScreen.kt` |
| Tooltips | [문서 링크](https://developer.android.com/develop/ui/compose/components/tooltip) | `ToolTipScreen.kt` |

### 7.2 신규 미구현 (Not Implemented)

아래 컴포넌트는 Material 3 Compose에 Available 상태이나 현재 앱 화면(`ui/screen/`)에 존재하지 않습니다. 각 항목의 요구사항은 [REQ-001](../requirement/REQ-001-material3-component-audit.md)과 [구현 계획](../plan/PLAN-001-material3-component-audit.md)에 등록된 범위를 구체화한 것입니다.

#### 구현 요구사항

| 컴포넌트 명 | 공식 문서 링크 | 화면 및 필수 시연 항목 |
|-------------|----------------|-------------------------|
| Bottom sheets | [문서 링크](https://developer.android.com/develop/ui/compose/components/bottom-sheet) | `ui/screen/containment/BottomSheetScreen.kt`에서 `ModalBottomSheet` 표시 예제를 제공한다. |
| Checkbox | [문서 링크](https://developer.android.com/develop/ui/compose/components/checkbox) | `ui/screen/selection/CheckboxScreen.kt`에서 `Checkbox`와 `TriStateCheckbox` 예제를 제공한다. |
| Divider | [문서 링크](https://developer.android.com/develop/ui/compose/components/divider) | `ui/screen/layouts/DividerScreen.kt`에서 `HorizontalDivider`와 `VerticalDivider` 예제를 제공한다. |
| Lists | [문서 링크](https://developer.android.com/develop/ui/compose/components/list) | `ui/screen/containment/ListScreen.kt`에서 `ListItem`을 사용한 1행, 2행, 3행 목록 예제를 제공한다. |
| Radio button | [문서 링크](https://developer.android.com/develop/ui/compose/components/radio-button) | `ui/screen/selection/RadioButtonScreen.kt`에서 선택 상태를 공유하는 라디오 버튼 그룹 예제를 제공한다. |
| Snackbars | [문서 링크](https://developer.android.com/develop/ui/compose/components/snackbar) | `ui/screen/communication/SnackbarScreen.kt`에서 `SnackbarHost`와 `SnackbarHostState`를 사용해 사용자가 Snackbar를 표시하고 메시지 및 액션을 확인할 수 있는 예제를 제공한다. 기존 오기된 `SnakeBarScreen.kt` 파일은 이 실제 Snackbar 화면으로 대체한다. |
| Swipe to dismiss | [문서 링크](https://developer.android.com/develop/ui/compose/components/swipe-to-dismiss) | `ui/screen/actions/SwipeToDismissScreen.kt`에서 `SwipeToDismissBox`로 목록 항목을 스와이프해 삭제하는 예제를 제공한다. |
| Switch | [문서 링크](https://developer.android.com/develop/ui/compose/components/switch) | `ui/screen/selection/SwitchScreen.kt`에서 기본 Switch와 아이콘 포함 Switch 예제를 제공하며, 기존 `ui/components/selection/Switch.kt` 구현을 연동한다. |
| Time pickers | [문서 링크](https://developer.android.com/develop/ui/compose/components/timepickers) | `ui/screen/selection/TimePickerScreen.kt`에서 `TimePicker`와 `TimeInput`을 다이얼로그로 표시하는 예제를 제공한다. |

#### 공통 완료 기준

1. 각 신규 화면은 `Title`, `Description`, `Component Example`에 해당하는 제목, 설명, 컴포넌트 예제를 포함한다.
2. 각 화면은 앱의 `MainScreen` 네비게이션 및 메뉴에 등록되어 사용자가 직접 진입할 수 있다.
3. 예제는 해당 Material 3 Compose 컴포넌트를 실제로 사용하고, 화면에서 명시한 선택·표시·삭제 동작을 사용자가 조작해 확인할 수 있다.
4. 각 화면 진입과 예제 조작 중 앱이 비정상 종료되지 않아야 한다.

*(참고: Switch 컴포넌트는 `ui/components/selection/Switch.kt`에 정의되어 있으나 화면(Screen) 연동이 누락되어 있음)*

### 7.3 업데이트 필요 (Needs Update)

추가 개선 요구사항은 [REQ-002](../requirement/REQ-002-demo-recovery-and-source-viewer.md)에 등록되어 있습니다.

| 대상 | 요구사항 | 관련 화면 |
|------|----------|-----------|
| Swipe to Dismiss | 각 스와이프 항목을 서로 구분할 수 있도록 배경색을 달리하고, 삭제된 항목을 복구하는 버튼을 하단 사용자 액션 영역에 제공한다. | `ui/screen/actions/SwipeToDismissScreen.kt` |
| 데모 소스 보기 | `MaterialElementScreen`으로 구성된 각 데모 항목 중 아직 소스 보기 버튼이 없는 항목에 Elevated Button 예제와 같은 아이콘/펼침 UI를 제공하고, 해당 항목의 코드를 예제 아래에 표시한다. 기존 소스 보기 항목도 같은 위치 규칙을 적용한다. | REQ-002 구현 계획의 미지원 항목 목록 참조 |

Snackbar는 단순한 파일명 수정이 아니라 7.2절에 명시된 실제 컴포넌트 화면으로 구현합니다.

## 8. 쇼케이스 화면

쇼케이스 화면은 Material 3 컴포넌트 사용 예시를 실제 제품 흐름에 가까운 복합 UI로 보여준다.

| 쇼케이스 | 요구사항 | 메뉴 그룹 |
|----------|----------|-----------|
| Travel Home | 검색, 여행 유형 필터, 추천/인기 목적지, 즐겨찾기, 상세 하단 시트를 포함하는 오프라인 여행 앱 홈 화면 | `Showcases` |
| Finance Dashboard | 계좌 및 수입/지출 요약, 기간별 추세, 최근 거래를 포함하는 데이터 중심 금융 화면 | `Showcases` |
| Wellness Routine | 오늘의 습관, 진행률, 주간 상태를 포함하는 차분한 웰니스 화면 | `Showcases` |
| Space Explorer | 기존 우주 이미지와 천체/탐사 정보를 강조하는 몰입형 탐험 화면 | `Showcases` |

세부 여행 화면 구성과 조작 기준은 [REQ-003](../requirement/REQ-003-travel-home-showcase.md) 및 [구현 계획](../plan/PLAN-003-travel-home-showcase.md)을 따른다. 추가 세 화면 기준은 [REQ-004](../requirement/REQ-004-three-distinct-showcases.md)와 [구현 계획](../plan/PLAN-004-three-distinct-showcases.md)을 따른다.

## 9. 시스템 바와 콘텐츠 영역

- 화면의 주요 콘텐츠와 하단 조작 요소는 Android 시스템 navigation bar 영역에 가려지거나 겹치지 않아야 한다.
- 앱 공통 `Scaffold`는 전달하는 `PaddingValues`를 화면 콘텐츠에 적용해 top bar 및 시스템 bar inset을 반영한다. Inset은 한 계층에서 한 번만 적용해 이중 여백을 만들지 않는다.
- 화면 자체의 스크롤 콘텐츠는 마지막 항목과 하단 액션이 시스템 navigation bar 위로 스크롤되어 접근 가능해야 한다.
- edge-to-edge 또는 decor-fits 설정을 바꾸는 경우, 시스템 bar 색상과 아이콘 대비, 기존 status bar 배치 및 키보드 입력 화면도 함께 확인한다.
