# REQ-004: 서로 다른 디자인의 쇼케이스 3종 추가

## 목적 (Purpose)

Showcases 메뉴에 여행 홈과 구별되는 주제 및 시각 구성을 가진 복합 UI 예시 세 개를 추가해 Material 3 기반 제품 화면의 다양한 구성을 보여준다.

## 요구사항 (Requirements)

### 1. 쇼케이스 화면 및 메뉴 등록

- 금융 대시보드, 웰니스 루틴, 우주 탐험의 세 화면을 새 Showcases로 추가한다.
- 각 화면은 고유한 메뉴 항목과 route를 사용하고 Showcases 메뉴 그룹에서 직접 열 수 있어야 한다.
- 기존 앱의 navigation 및 전역 소스 보기 동작에 연결한다.

### 2. 서로 구별되는 시각적 구성

- **Finance Dashboard**: 계좌 요약, 수입/지출 요약, 간단한 기간별 추세, 최근 거래를 묶은 데이터 중심 금융 홈을 제공한다.
- **Wellness Routine**: 오늘의 습관 목록, 진행률, 연속 실천 또는 주간 상태를 포함하는 차분한 웰니스 화면을 제공한다.
- **Space Explorer**: 우주 이미지와 천체/탐사 정보를 강조하는 몰입형 탐험 화면을 제공한다.
- 화면마다 정보 위계, 카드 배치, 강조색, 공간 사용이 달라야 하며 Material 3 테마 색상·타이포그래피·shape 역할을 따른다.
- Finance와 Wellness는 Compose 도형 및 기존 Material 3 요소로 시각 요소를 구성한다. Space Explorer는 기존 `universe.jpg` 리소스를 사용한다.

### 3. 상호작용 및 오프라인 동작

- 각 화면은 대표 콘텐츠를 조작할 수 있는 국소 상호작용을 제공한다. 예: 금융 기간 선택 및 거래 필터, 습관 완료 상태 토글, 탐사 대상 선택 및 세부 정보 보기.
- 조작 결과는 화면의 상태 변경 또는 Snackbar 등 사용자에게 확인 가능한 로컬 피드백으로 나타난다.
- 실제 금융 거래, 건강 데이터 수집, 예약, 서버 연결, 계정 연동은 범위에 포함하지 않는다.
- 화면과 이미지가 네트워크 없이 표시되어야 하며 새 외부 이미지나 런타임 의존성을 추가하지 않는다.

### 4. 소스 보기

- 새 route에서 기존 Showcases 화면과 같은 전역 소스 보기 아이콘을 제공한다.
- 아이콘 선택은 해당 화면 Kotlin 파일의 소스 링크를 연다.

## 수용 기준 (Acceptance Criteria)

1. Finance Dashboard, Wellness Routine, Space Explorer가 각각 Showcases 메뉴에서 열리고 서로 다른 route를 사용한다.
2. 세 화면이 명시된 주제 및 서로 구분되는 시각 구성을 구현하고 앱의 Material 3 테마를 사용한다.
3. 각 화면의 대표 상호작용이 사용자 입력에 반응하고 로컬에서 결과를 확인할 수 있다.
4. Space Explorer는 기존 로컬 우주 이미지를 표시하고, 모든 화면의 기본 콘텐츠는 오프라인에서 표시된다.
5. 전역 소스 보기 아이콘이 각 화면의 소스 링크를 연다.
6. 구현 범위에 실제 거래·건강 데이터·서버 기능이 추가되지 않고, 앱이 화면 진입 및 대표 상호작용으로 종료되지 않는다.

## 참고사항 (Notes)

- 현재 Showcases에는 SamsungAlarm, CircularCarousel, FacebookLogin, GoogleMail, TravelHome 등이 있다. 금융·웰니스·우주 주제는 이들과 다른 도메인이다.
- 사용 가능한 기존 로컬 리소스: `app/src/main/res/drawable/universe.jpg`.
- 외부 이미지/네트워크 로딩을 피하고 새 라이브러리를 추가하지 않는다.
- 구현 경로, 메뉴/route/source link 등록 세부는 `.doc/plan/PLAN-004-three-distinct-showcases.md`를 따른다.
