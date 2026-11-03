---
req: REQ-001-material3-component-audit.md
spec_chapters:
  - "## 7. Material 3 컴포넌트 구현 현황"
status: draft
owner: designer
created: 2026-09-29
updated: 2026-10-31
---

# Implementation Plan: Material 3 신규 컴포넌트 추가

## 1. 개요 및 목적 (Overview & Goals)
본 문서는 REQ-001 (Material 3 컴포넌트 감사) 결과 식별된 누락 컴포넌트 화면을 추가하고, 일부 명칭을 개선하는 개발 계획서입니다. Developer Agent가 이를 기반으로 실제 소스 코드를 구현해야 합니다.

구현 범위와 화면별 필수 시연 항목은 [system_spec.md 7.2절](../spec/system_spec.md#72-신규-미구현-not-implemented)을 기준으로 합니다. 계획과 사양이 어긋나면 구현 전에 허브에 설계 결정을 요청합니다.

## 2. 우선순위 및 구현 대상 (Target Components)

### 우선순위 1: Snackbar 화면 구현 및 연결
- **대상**: Snackbar
- **현황**: `SnakeBarScreen.kt`는 `MYLinearProgressIndicator`를 보여줄 뿐 Snackbar를 구현하지 않으며, 기존 메뉴·네비게이션에도 연결되어 있지 않습니다. 기존 파일을 올바른 이름으로 대체하면서 실제 Snackbar 예제를 구현합니다.
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/communication/SnakeBarScreen.kt` -> `SnackbarScreen.kt` (Composable 이름도 `SnackbarScreen`으로 변경하고 실제 Snackbar 예제 구현)
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/drawer/DrawerMenu.kt` (Communication/Snackbars 메뉴 엔트리 및 라우트 정의)
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/drawer/DrawerScreen.kt` (Communication 메뉴 그룹에 Snackbar 추가)
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/MainViewModel.kt` (메뉴 목록에 Snackbar 추가)
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/MainScreen.kt` (화면 import 및 라우트 등록)
- **동작 기준**: `SnackbarHost`와 `SnackbarHostState`를 화면에 배치하고, 사용자가 트리거를 눌러 메시지와 액션이 있는 Snackbar를 표시하게 합니다. 액션 선택 결과가 사용자에게 확인되어야 하며 Snackbar는 액션 선택 또는 지정된 시간 경과 후 사라져야 합니다.

### 우선순위 2: 기본 Selection & Layout 컴포넌트 (신규 생성)
- [NEW] **CheckboxScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/selection/CheckboxScreen.kt`)
  - Checkbox, TriStateCheckbox 예제를 제공하고 사용자가 상태 변경을 확인할 수 있도록 합니다.
- [NEW] **RadioButtonScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/selection/RadioButtonScreen.kt`)
  - RadioButton 그룹 예제를 제공하고 선택 시 그룹에서 하나의 항목만 선택되도록 합니다.
- [NEW] **SwitchScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/selection/SwitchScreen.kt`)
  - 기본 Switch와 아이콘 포함 Switch 예제를 제공하고 각 항목을 조작해 상태 변경을 확인할 수 있도록 합니다. 기존 `components/selection/Switch.kt` 구현을 연동합니다.
- [NEW] **DividerScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/layouts/DividerScreen.kt`)
  - HorizontalDivider와 VerticalDivider 예제를 모두 제공합니다.

### 우선순위 3: 복합/고급 컴포넌트 (신규 생성)
- [NEW] **BottomSheetScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/containment/BottomSheetScreen.kt`)
  - ModalBottomSheet를 표시하고 사용자가 열기 및 닫기 동작을 확인할 수 있는 예제를 제공합니다.
- [NEW] **ListScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/containment/ListScreen.kt`)
  - ListItem 컴포넌트를 사용한 1행, 2행, 3행 목록 예제를 제공합니다.
- [NEW] **SwipeToDismissScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/actions/SwipeToDismissScreen.kt`)
  - SwipeToDismissBox를 사용해 목록 항목을 스와이프하여 삭제할 수 있는 예제를 제공합니다.
- [NEW] **TimePickerScreen** (`app/src/main/java/wonky/product/materialyoucatalog/ui/screen/selection/TimePickerScreen.kt`)
  - TimePicker와 TimeInput을 각각 다이얼로그로 열어 시간 선택 및 닫기 동작을 확인할 수 있는 예제를 제공합니다.

## 3. 공통 작업 지침 (Developer Instructions)
1. 신규 컴포넌트 Screen은 기존 화면 템플릿(예: `Templete.kt` 또는 다른 Screen 파일)의 구조를 따릅니다.
2. 각 신규 Screen은 제목(`Title`), 설명(`Description`), 컴포넌트 예제(`Component Example`)를 포함합니다.
3. 모든 신규 Screen을 `MainScreen.kt` 네비게이션 라우트, `DrawerMenu.kt` 메뉴 정의, `DrawerScreen.kt`의 해당 카테고리, `MainViewModel.kt` 메뉴 목록에 등록하여 앱에서 직접 진입할 수 있게 합니다. Snackbar는 Communication 카테고리에 등록합니다.
4. 각 화면은 해당 Material 3 Compose 컴포넌트를 실제로 사용하며, 위 구현 대상에서 요구한 표시·선택·상태 변경·삭제 동작을 조작으로 확인할 수 있게 합니다.
5. 모든 신규 화면에 진입하고 각 예제 동작을 수행해도 앱이 비정상 종료되지 않아야 합니다.

## 4. 검증 계획 (Verification Plan)
- **화면 및 동작 확인**: Snackbar를 포함한 9개 화면 각각 앱 메뉴에서 진입 가능한지, 제목·설명·컴포넌트 예제가 보이는지, 해당 화면에 정의된 조작 동작이 확인되는지, 앱이 비정상 종료되지 않는지 확인합니다. Snackbar에서는 트리거, 메시지, 액션, 액션 선택 결과 및 자동 종료를 확인합니다.
- **UI 테스트**: 자동화된 UI 테스트 환경이 있으면 신규 화면 진입 및 대표 상호작용을 확인합니다. 환경이 없으면 수동 확인으로 대체하고 결과를 구분해 기록합니다.
- **단위 테스트**: 신규 상태/로직에 테스트 가능한 분리가 필요할 때 해당 로직을 검증합니다. 순수 UI 예제만으로 구성되어 불필요하면 생략 사유를 기록합니다.
- **빌드 확인**: `./gradlew.bat :app:assembleDebug` 및 `./gradlew.bat :app:testDebugUnitTest`를 실행해 빌드와 단위 테스트를 각각 확인합니다. 연결된 디바이스가 준비된 경우 `./gradlew.bat :app:connectedDebugAndroidTest`도 실행합니다.
