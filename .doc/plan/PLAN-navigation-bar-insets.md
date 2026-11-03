---
requirement: user-requested navigation bar overlap fix (no REQ file exists)
related_spec_chapter: "## 9. 시스템 바와 콘텐츠 영역"
status: ACCEPTED
assignee: designer
---

# Implementation Plan: 시스템 navigation bar와 화면 콘텐츠 겹침 수정

## 1. 목표 및 범위

화면의 하단 콘텐츠와 조작 요소가 Android 시스템 navigation bar와 겹치거나 가려지지 않도록 공통 Compose 레이아웃의 inset 처리를 바로잡는다. 원인은 앱 공통 화면 구조에서 확인하고, 필요한 최소 범위의 화면별 스크롤 inset 처리를 포함한다. 화면 디자인이나 앱의 navigation 구조는 변경하지 않는다.

## 2. 현행 상태 및 Gap

- `MainActivity.onCreate`에서 `WindowCompat.setDecorFitsSystemWindows(window, true)`를 설정하고 `ProvideWindowInsets(consumeWindowInsets = false)`로 Accompanist inset 제공자를 사용한다.
- `MainScreen.kt`의 `MainContent`는 Material 3 `Scaffold`의 콘텐츠 람다에서 받은 padding 중 `calculateTopPadding()`만 적용한다. 하단 padding은 적용하지 않으며, inset 소비 여부도 명시하지 않는다.
- 따라서 공통 화면 콘텐츠가 Scaffold가 계산한 하단 시스템 영역까지 배치될 가능성이 있다. 다만 decor-fits 설정과 Scaffold의 기본 `contentWindowInsets`가 실제 기기/라이브러리 버전에서 어떤 inset을 제공하는지 확인해 이중 padding 없이 하나의 적용 경로로 고쳐야 한다.
- 화면별 스크롤 및 하단 정렬 UI도 확인하여 공통 수정만으로 부족한 사례가 있는지 검증한다.

## 3. 제안 설계 및 데이터 흐름

- `MainContent`의 Scaffold 콘텐츠에 전달된 `PaddingValues`를 전체 콘텐츠가 받도록 적용하고, 필요한 경우 `consumeWindowInsets`를 함께 사용한다. Scaffold 기본 inset과 상위 decor-fits/Accompanist 동작을 확인한 뒤 한 방식만 유지한다.
- LazyColumn/LazyGrid 등 스크롤 요소는 끝 항목이 접근 가능하도록 scaffold/system inset을 `contentPadding`에 전달하고, 부모 padding과 목록 padding이 중복되지 않게 한다.
- 고정 하단 액션/FAB가 있는 화면은 이미 Scaffold가 처리하는지 확인하고, 필요하면 해당 컴포넌트의 safe drawing inset 처리를 추가한다.
- 사용자 설정 및 화면 구조를 바꾸지 않고 Android gesture navigation과 3-button navigation에서 모두 하단 시스템 영역과 분리되도록 한다.

## 4. 영향 범위

- `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/MainScreen.kt` — 공통 Scaffold와 NavHost 컨테이너의 inset/padding 전달
- `app/src/main/java/wonky/product/materialyoucatalog/MainActivity.kt` — 필요한 경우에만 decor-fits/inset provider 조정
- 코드 점검 결과 필요한 경우, 하단 스크롤/액션 배치가 자체 처리되는 `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/**`의 관련 화면
- `.doc/spec/system_spec.md` — 공통 시스템 bar 안전 영역 요구사항

## 5. 수용 기준

1. gesture navigation 모드에서 주요 화면 콘텐츠의 마지막 항목 및 하단 조작 요소가 시스템 navigation bar 뒤에 숨지 않고 조작 가능하다.
2. 3-button navigation 모드에서도 하단 시스템 영역과 화면 콘텐츠가 겹치지 않는다.
3. 공통 Scaffold padding과 화면별 inset/padding을 중복 적용하지 않아 불필요한 하단 공백이 생기지 않는다.
4. 상단 앱 바/status bar 배치와 스크롤 가능한 화면의 전체 사용성은 수정 전보다 나빠지지 않는다.
5. keyboard 입력 화면에 영향이 있을 경우 IME 표시 시 입력 필드가 가려지지 않는지 확인한다.

## 6. 작업 분해

1. MainActivity의 decor-fits, Accompanist insets, MainContent Scaffold의 실제 inset 공급/소비 관계를 확인한다.
2. Scaffold `PaddingValues`를 NavHost 영역에 일관되게 적용하고 inset을 단 한 번 소비하도록 수정한다.
3. 스크롤 화면 및 하단 고정 요소를 점검하고, 공통 처리로 해결되지 않는 경우에만 영향 화면을 수정한다.
4. gesture 및 3-button navigation에서 대표적인 긴 스크롤 화면과 하단 액션 화면을 확인한다.
5. 변경된 앱을 빌드하고 결과를 기록한다.

## 7. 경계 사례 및 위험

- Material 3 Scaffold는 기본 content window insets를 적용한다. Framework decor fitting과 함께 적용될 때 inset이 0이거나 이미 처리될 수 있으므로 기계적으로 `safeDrawingPadding()`을 추가하지 않는다.
- 화면 내부에 이미 navigation bar padding을 적용한 코드가 있으면 중복을 제거하거나 공통 padding과 조정한다.
- 키보드가 있는 TextField 화면은 navigation bar 문제의 공통 수정으로 IME padding까지 중복될 수 있어 별도로 확인한다.
- 이 앱은 Accompanist insets를 사용하므로 Compose/Material3 의존성의 구체 동작을 확인하고, 불필요한 전면 edge-to-edge 마이그레이션은 포함하지 않는다.

## 8. 검증 방법

- 변경 전후 MainActivity/Scaffold inset 경로를 코드로 확인한다.
- 에뮬레이터 또는 기기에서 gesture navigation과 3-button navigation을 각각 선택하고, 긴 콘텐츠 및 하단 액션이 있는 대표 화면에서 마지막 콘텐츠의 가시성/터치 가능성과 하단 공백을 확인한다.
- TextField 화면에서 키보드를 표시해 입력 필드가 가려지지 않는지 확인한다.
- Windows 저장소 지침에 따라 `./gradlew.bat :app:assembleDebug`를 실행하고 실제 결과를 기록한다.

