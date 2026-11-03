# REQ-001: Material Design 3 컴포넌트 감사 및 신규 컴포넌트 식별

## 목적 (Purpose)

Google Material Design 3 공식 사이트(https://m3.material.io/components)에 등록된 컴포넌트 목록을 기준으로,
현재 MaterialYouCatalog 앱의 Jetpack Compose 구현 현황을 비교·감사(Audit)한다.

- 이미 구현된 컴포넌트 중 **API 변경·업데이트가 필요한 항목**을 식별한다.
- 현재 소스코드에 **없는 신규 컴포넌트**를 식별하여 Implementation Plan에 목록화한다.

---

## 요구사항 (Requirements)

### 1. 컴포넌트 감사 범위
- 기준 URL: https://m3.material.io/components
- 대상: Jetpack Compose Status가 **Available**인 컴포넌트만 포함
- 각 컴포넌트의 Compose 구현 문서는 해당 컴포넌트 페이지의 `Implementation > Jetpack Compose` 섹션에서 확인한다.
  - 예시 (App bars): https://m3.material.io/components/app-bars/overview
    → Implementation / Jetpack Compose 탭 → Android 개발자 문서 링크

### 2. Gap 분석 항목
- **현재 구현된 컴포넌트**: `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/` 하위 화면 기준
- **비교 기준**: m3.material.io 공식 컴포넌트 목록

### 3. 산출물
- `.doc/spec/system_spec.md`에 컴포넌트 구현 현황 테이블(구현됨 / 미구현 / 업데이트 필요) 추가
- `.doc/plan/implementation_plan.md`에 신규 구현 대상 컴포넌트 목록 및 우선순위 작성

---

## 참고사항 (Notes)

- Compose Status가 "Available"이 아닌 컴포넌트(예: Planned, In progress)는 제외한다.
- 각 컴포넌트의 공식 Compose 구현 문서 링크를 함께 기록한다.
- 컴포넌트별 Android Developers 문서 URL 패턴 예시:
  - App bars: https://developer.android.com/develop/ui/compose/components/app-bars
  - Buttons: https://developer.android.com/develop/ui/compose/components/button
  - Cards: https://developer.android.com/develop/ui/compose/components/card
