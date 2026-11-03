---
requirement: REQ-003-travel-home-showcase.md
related_spec_chapter: "## 8. 쇼케이스 화면"
status: ACCEPTED
assignee: developer
---

# Implementation Plan: 여행 앱 홈 쇼케이스

## 1. 목표 및 범위

REQ-003에 따라 기존 Showcases 메뉴 그룹에 Material 3 스타일의 오프라인 여행 홈 화면을 추가한다. 검색과 유형 필터, 추천/인기 목적지, 즐겨찾기, 목적지 상세 하단 시트를 포함하며 기존 글로벌 소스 보기 아이콘으로 화면 파일을 열 수 있게 한다.

프로토타입 기능만 구현한다. 서버, 지도, 실예약, 사용자 로그인은 범위 밖이다.

## 2. 현행 상태 및 Gap

- `DrawerMenu.kt`에는 SamsungAlarm, CircularCarousel, FacebookLogin, SamsungSettings, GoogleMail, YoutubeMusic 등 Showcases 라우트가 정의되어 있다.
- `DrawerScreen.kt`의 `showcasesScreens`는 실제 노출 항목을 별도 목록으로 관리하며, `MainViewModel.kt`의 `_menuList`도 메뉴 선택 상태/제목을 위해 메뉴 항목을 별도로 관리한다.
- `MainScreen.kt`에서 각 메뉴 route를 Composable로 연결한다. 글로벌 소스 코드 액션은 현재 route를 `SourceCodeScreen`에 전달하고, 각 쇼케이스 소스 URI는 해당 `when`에 개별 등록되어 있다.
- 현재 쇼케이스 디렉터리는 `ui/screen/showcases/`이며 새 화면 파일을 둘 하위 디렉터리가 필요하다.
- 로컬 리소스 `R.drawable.sea`와 `R.drawable.mountain`이 이미 있고 기존 `CarouselScreen`에서도 `painterResource`로 사용한다. `app/build.gradle`은 Compose Material 3 및 Coil을 포함하지만 이번 구현은 로컬 이미지 사용으로 네트워크/의존성 변경 없이 가능하다.

## 3. 설계 및 데이터 흐름

### 화면 구성

- 새 화면 `ui/screen/showcases/travel/TravelHomeScreen.kt`를 만들고 기존 테마의 `MaterialTheme` 색상, typography, shape를 사용한다.
- 세로 스크롤 화면을 상단 탐색 헤더, 검색 입력, `All`/`Beach`/`Mountain` 필터 칩, 추천 목적지 대형 카드, 인기 목적지 카드 영역 순으로 구성한다.
- 정적 목적지 데이터는 id, 이름, 지역/짧은 설명, 유형, 평점, 이미지 리소스와 표시할 가격/기간 등의 프로토타입 정보를 담는다. 기존 바다/산 이미지 리소스를 목적지에 연결하며 이미지를 원격에서 로드하지 않는다.
- 추천 카드와 인기 카드 모두 동일 데이터 모델을 사용해 필터 상태가 일관되게 적용되도록 한다.

### 상호작용 및 상태

- 화면 로컬 Compose 상태로 검색어, 선택 필터, 즐겨찾기 id 집합, 선택된 상세 목적지를 관리한다.
- 검색은 대소문자 구분 없이 목적지 이름 및 지역에 매칭하고, 필터 선택은 데이터의 유형으로 결과를 좁힌다. 검색과 유형 선택은 동시에 적용된다.
- 카드 즐겨찾기 버튼은 카드 클릭과 분리해 상태만 토글하며, 카드 클릭은 해당 목적지 정보를 표시하는 `ModalBottomSheet`를 연다.
- 상세 시트 CTA는 실제 예약을 시작하지 않고 Snackbar 등 화면 내 피드백을 표시한다. 닫기/바깥 영역/뒤로 가기로 시트를 닫을 수 있게 한다.
- 결과가 없으면 검색 초기화 또는 전체 필터 복구가 가능한 빈 상태를 표시한다.

### Showcases 등록 및 소스 보기

- `DrawerMenu.TravelHome` 메뉴 상수와 고유 route를 추가한다.
- `DrawerScreen.showcasesScreens` 및 `MainViewModel._menuList`에 항목을 등록한다.
- `MainScreen`에 import와 composable route를 등록하고, 글로벌 소스 보기 표시 조건 및 `SourceCodeScreen` URI 매핑에 새 route를 추가한다.
- 소스 URI는 `ui/screen/showcases/travel/TravelHomeScreen.kt`를 가리킨다.

## 4. 영향 파일

- [NEW] `.doc/requirement/REQ-003-travel-home-showcase.md`
- [MODIFY] `.doc/requirement/README.md`
- [MODIFY] `.doc/spec/system_spec.md`
- [NEW] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/showcases/travel/TravelHomeScreen.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/drawer/DrawerMenu.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/drawer/DrawerScreen.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/MainViewModel.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/MainScreen.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/core/Links.kt` (신규 화면의 Github 소스 링크 상수)

## 5. 수용 기준

1. `TravelHome` 항목이 drawer의 Showcases 그룹에 표시되며 선택 시 정확한 새 화면으로 이동한다.
2. 새 화면은 검색 필드, 3개 유형 필터(`All`, `Beach`, `Mountain`), 추천 카드와 인기 목적지 카드, 로컬 이미지를 포함한다.
3. 화면에 입력한 검색어와 선택한 필터가 동시에 적용되어 관련 목적지만 남고, 일치 결과가 없으면 빈 상태가 보인다. 초기화/전체 선택으로 전체 목록에 돌아올 수 있다.
4. 목적지별 즐겨찾기 토글은 각각 독립적으로 동작하고 화면 재구성 중 상태가 유지된다.
5. 목적지 선택 시 올바른 정보가 담긴 하단 상세 시트가 열린다. 시트를 닫을 수 있으며 CTA는 예약을 하지 않고 확인 가능한 로컬 피드백을 제공한다.
6. 전역 소스 보기 아이콘이 표시되며 선택하면 새 화면의 Github 파일 링크를 연다.
7. 해당 화면 조작은 네트워크 없이 이미지와 기본 콘텐츠를 표시하며 앱을 종료시키지 않는다.

## 6. 작업 분해

1. Showcases 메뉴 상수, 그룹 목록, ViewModel 메뉴 목록과 NavHost route를 연결한다.
2. 정적 목적지 모델과 검색/유형 필터/빈 상태가 있는 스크롤 여행 홈 UI를 구현한다.
3. 추천/인기 목적지 카드, 로컬 이미지, 개별 즐겨찾기, 상세 ModalBottomSheet 및 로컬 CTA 피드백을 구현한다.
4. 글로벌 소스 보기 버튼을 새 route에서 표시하고 Github 링크 매핑을 추가한다.
5. 메뉴 등록/상태 필터, UI 상태 동작을 검토하고 빌드 및 가능한 상호작용 검증을 수행한다.

## 7. 경계 사례 및 위험

- 검색어 공백/대소문자를 정규화해 예상 가능한 필터 결과를 제공한다.
- 카테고리 필터 결과가 비어도 검색이나 필터를 초기화할 방법이 표시되어야 한다.
- 즐겨찾기 버튼의 클릭이 목적지 카드 선택으로 버블링되지 않도록 입력 영역을 분리한다.
- 하단 시트가 열린 상태에서 선택된 목적지가 사라지지 않도록 목적지 모델을 선택 상태로 유지한다.
- `MainScreen`은 기존 사용자 변경이 있는 파일이다. 새 route/import/소스 등록만 필요한 부분에 추가하고 주변의 기존 수정은 보존한다.
- 기존 이미지 사용 권리는 저장소에 포함된 현재 리소스 가정에 따른다. 새 이미지나 외부 네트워크 자산은 추가하지 않는다.

## 8. 검증 계획

- 정적 리뷰: 새 메뉴 상수가 drawer 그룹, 메뉴 목록, NavHost route, 글로벌 source availability 및 Github source URI에 모두 연결되었는지 확인한다.
- 빌드: Windows 저장소 루트에서 `./gradlew.bat :app:assembleDebug` 실행.
- 단위 테스트: 새 테스트 클래스를 만들거나 변경한 경우 해당 테스트 클래스만 필터 실행. 정적 UI-only 구현으로 테스트 클래스가 없다면 생략 사실을 기록한다.
- 상호작용 검증: 가능한 Android 디바이스/에뮬레이터에서 Showcases 메뉴 진입, 검색어/유형 조합, 빈 결과 복구, 독립 즐겨찾기 토글, 카드 상세 시트 닫기/CTA, 소스 URI 연결을 확인한다. 디바이스를 사용할 수 없으면 실행 여부를 구분해 기록한다.
