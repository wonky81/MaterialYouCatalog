---
requirement: REQ-004-three-distinct-showcases.md
related_spec_chapter: "## 8. 쇼케이스 화면"
status: ACCEPTED
assignee: developer
---

# Implementation Plan: 서로 다른 디자인의 쇼케이스 3종

## 1. 목표 및 범위

REQ-004의 Finance Dashboard, Wellness Routine, Space Explorer 세 화면을 구현하여 기존 여행 쇼케이스와 다른 도메인/화면 구성을 보여준다. 세 화면을 기존 Showcases drawer 그룹, ViewModel 메뉴 데이터, NavHost, 글로벌 소스 링크에 연결한다.

정적 샘플 데이터와 화면 로컬 상태만 사용한다. 금융 거래, 웨어러블/건강 데이터, 로그인, 원격 서비스, 외부 이미지/네트워크 로딩은 구현하지 않는다.

## 2. 현행 상태 및 Gap

- Showcases route는 `DrawerMenu.kt`에서 선언되고 `DrawerScreen.kt`의 `showcasesScreens`에서 메뉴에 표시된다.
- `MainViewModel.kt`는 drawer 선택/타이틀용 메뉴 목록을 별도로 보유한다. `MainScreen.kt`는 각 화면 route와 글로벌 소스 아이콘 가용성 및 `SourceCodeScreen` 링크를 별도로 등록한다.
- 기존 구현은 `ui/screen/showcases/` 하위 기능별 패키지를 사용한다. 현재 Showcases에는 여행 홈이 있으나 금융 대시보드, 습관 추적, 우주 탐험 주제의 화면은 없다.
- `app/src/main/res/drawable/universe.jpg`가 로컬 리소스로 존재한다. 외부 네트워크 또는 이미지 의존성은 필요하지 않다.

## 3. 제안 설계 및 상호작용

### Finance Dashboard — 데이터 중심 금융 홈

- 화면 경로: `ui/screen/showcases/finance/FinanceDashboardScreen.kt`
- 계좌 총액과 월간 수입/지출 요약을 상단에 두고, `Week`/`Month` 기간 선택과 Material 색상을 이용한 간결한 추세 차트/막대, 카테고리별 지출 및 최근 거래 목록을 구성한다.
- 기간 선택은 요약 수치/추세 표시를 화면 내 샘플 데이터에 맞게 바꾸고, 거래 카테고리 칩은 최근 거래 목록을 필터링한다.
- 빈 거래 결과에는 필터 초기화 액션을 제공한다. 송금/추가 액션이 있다면 실행 대신 Snackbar로 프로토타입 피드백만 표시한다.
- 금융 화면의 디자인 방향은 숫자/상태를 빠르게 훑는 데이터 밀도 높은 카드와 차트 구성이며, 실제 금융 데이터/API를 사용하지 않는다.

### Wellness Routine — 차분한 습관/진행 화면

- 화면 경로: `ui/screen/showcases/wellness/WellnessRoutineScreen.kt`
- 부드러운 secondary/tertiary container 색상과 넉넉한 여백으로 오늘의 인사, 일일 진행률, 습관 목록, 주간 연속 실천 요약을 구성한다.
- 습관 행의 완료 컨트롤을 토글하면 완료 개수와 진행률이 즉시 갱신된다. 주간 날짜 선택은 선택 상태 및 해당 날짜 요약을 바꾼다.
- 정적인 예시 건강/습관 정보만 사용하며 실제 건강 데이터나 백그라운드 추적은 하지 않는다.

### Space Explorer — 몰입형 우주 탐험

- 화면 경로: `ui/screen/showcases/space/SpaceExplorerScreen.kt`
- `R.drawable.universe`를 전체 폭의 주요 시각 요소로 사용하고, 어두운 surface/primary 강조와 큰 제목을 조합해 위 두 화면과 다른 몰입형 구성을 만든다.
- 천체/탐사 대상 카드를 선택하면 대상별 정보(거리/분류/설명)를 하단 시트로 표시한다. 대상 선택/하단 시트 닫기는 로컬 상태로 처리한다.
- 이미지 및 텍스트는 앱 내 리소스/샘플 데이터로 제공하고 네트워크 로딩을 추가하지 않는다.

### 메뉴와 소스 보기 연결

- `DrawerMenu`에 `FinanceDashboard`, `WellnessRoutine`, `SpaceExplorer` 고유 상수/route/icon을 등록한다.
- `DrawerScreen.showcasesScreens`, `MainViewModel._menuList`, `MainScreen` import/NavHost route에 세 항목을 등록한다.
- 새 route를 글로벌 소스 아이콘 가용성 조건에 포함하고, `SourceCodeScreen`에서 각각 해당 소스 파일의 Github URL 상수로 매핑한다. 링크 상수는 `core/Links.kt`에 추가한다.

## 4. 영향 파일

- [NEW] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/showcases/finance/FinanceDashboardScreen.kt`
- [NEW] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/showcases/wellness/WellnessRoutineScreen.kt`
- [NEW] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/showcases/space/SpaceExplorerScreen.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/drawer/DrawerMenu.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/drawer/DrawerScreen.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/MainViewModel.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/MainScreen.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/core/Links.kt`
- [NEW] `.doc/requirement/REQ-004-three-distinct-showcases.md`
- [MODIFY] `.doc/requirement/README.md`
- [MODIFY] `.doc/spec/system_spec.md`

## 5. 수용 기준

1. 세 개의 고유 route가 Showcases drawer 그룹에 표시되고 각각 올바른 화면을 연다.
2. Finance Dashboard는 요약/추세/거래 UI를 제공하며 기간 선택과 거래 카테고리 필터가 결과를 갱신한다.
3. Wellness Routine은 일일 진행률/습관 목록/주간 상태를 제공하며 습관 완료 토글이 진행률 및 완료 개수에 반영된다.
4. Space Explorer는 기존 로컬 universe 이미지를 오프라인으로 표시하고, 각 탐사 대상 선택 시 해당 세부 정보가 하단 시트에 나타나고 시트가 닫힌다.
5. 세 화면은 금융 데이터 대시보드, 차분한 루틴 추적, 몰입형 우주 탐험으로 구분되는 레이아웃과 위계를 가지며 `MaterialTheme` 색상·타이포그래피·shape를 사용한다.
6. 각 route에서 전역 소스 보기 아이콘이 표시되고 올바른 소스 파일 링크를 연다.
7. 모든 대표 조작은 로컬 상태/피드백을 사용하고, 새 네트워크/API/이미지 라이브러리 또는 실제 금융/건강 기능이 추가되지 않는다.
8. 세 화면 진입과 대표 조작으로 앱이 비정상 종료되지 않는다.

## 6. 작업 분해

1. 세 개의 화면 로컬 상태 및 정적 표시 데이터를 정의한다.
2. Finance Dashboard의 데이터 요약, 기간 선택, 거래 필터와 빈 결과 복구를 구현한다.
3. Wellness Routine의 습관 토글, 동적 진행률, 주간 날짜 선택을 구현한다.
4. Space Explorer의 로컬 이미지/탐사 카드 및 대상별 상세 하단 시트를 구현한다.
5. 세 route를 메뉴 목록, NavHost, 소스 availability/source URL에 등록한다.
6. route 및 소스 연결을 정적으로 점검하고 빌드 및 가능한 대표 UI 조작을 검증한다.

## 7. 경계 사례 및 위험

- Finance 필터 결과가 없을 때 필터 해제 액션을 제공해 목록을 복구할 수 있어야 한다.
- Wellness 습관을 여러 번 눌러도 진행률은 0~100% 범위를 유지하고 해당 행 상태와 일치해야 한다.
- Space 상세 시트는 현재 선택된 천체와 동일한 정보를 표시하고 닫은 후 다음 대상을 열 때 이전 상태를 잘못 재사용하지 않아야 한다.
- 사용자가 변경한 `DrawerMenu.kt`, `DrawerScreen.kt`, `MainViewModel.kt`, `MainScreen.kt`, `Links.kt` 파일에 등록만 추가하고 기존 미커밋 수정은 보존한다.
- 큰 이미지가 화면을 차지하므로 `ContentScale.Crop` 및 이미지 설명을 지정해 레이아웃과 접근성을 유지한다.

## 8. 검증 계획

- 정적 리뷰: 메뉴 그룹, ViewModel 메뉴, NavHost, 글로벌 소스 아이콘 조건 및 세 URL 매핑 확인.
- 빌드: Windows 저장소 루트에서 `./gradlew.bat :app:assembleDebug` 실행.
- UI 상호작용: 기간/거래 필터, 습관 토글 및 진행률, 우주 대상 선택 및 시트 종료, 각 source link를 기기/에뮬레이터에서 가능한 경우 확인한다. 기기가 없으면 정적 검증과 런타임 미수행을 구분해 기록한다.
- 단위 테스트: 테스트 파일을 추가/수정한 경우에만 해당 테스트 클래스를 필터 실행한다. 그렇지 않으면 해당 사실을 보고한다.
