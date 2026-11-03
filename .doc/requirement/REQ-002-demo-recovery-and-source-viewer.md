# REQ-002: 데모 항목 복구 및 소스 보기 개선

## 목적 (Purpose)

MaterialYouCatalog의 상호작용형 데모에서 항목 상태를 명확히 구분하고, 사용자가 데모 동작을 되돌리거나 구현 소스를 바로 확인할 수 있도록 한다.

## 요구사항 (Requirements)

### 1. Swipe to Dismiss 항목 구분 및 복구

- Swipe to Dismiss 화면의 각 목록 항목은 서로 구분되도록 항목별 배경색을 다르게 표시한다.
- 사용자가 swipe action으로 항목을 삭제한 뒤 복구할 수 있도록, 화면 하단의 사용자 액션 영역에 Recover 버튼을 제공한다.
- Recover 버튼을 누르면 swipe action으로 사라진 항목을 목록에 다시 표시한다.

### 2. 데모별 소스 보기

- 각 데모 항목 옆에 소스 보기 아이콘 버튼이 없는 경우 해당 버튼을 추가한다.
- 버튼 배치, 아이콘 표현, 소스 영역의 펼침 동작은 Elevated Button 데모에 있는 기존 소스 보기 버튼 동작을 따른다.
- 소스 보기 버튼을 누르면 대응하는 데모 항목의 소스가 화면 하단에 표시되도록 한다.
- 이미 소스 보기 버튼을 제공하는 데모는 기존 동작을 유지한다.

## 수용 기준 (Acceptance Criteria)

1. Swipe to Dismiss 목록의 각 항목 배경색이 서로 달라 시각적으로 구분된다.
2. 목록 항목을 swipe action으로 제거한 뒤 하단 Recover 버튼을 누르면 제거된 항목이 목록에 복구된다.
3. 원래 소스 보기 아이콘 버튼이 없던 각 데모 항목에서 버튼을 확인할 수 있다.
4. 해당 버튼을 누르면 선택한 데모 항목의 코드가 화면 하단에 보이며, 표시/숨김 동작은 Elevated Button 예제와 일관된다.
5. 기존 소스 보기 버튼이 제공되던 데모의 기능은 회귀하지 않는다.

## 참고사항 (Notes)

- Swipe to Dismiss 대상 화면: `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/actions/SwipeToDismissScreen.kt`
- 동작 참고 예시: Elevated Button 데모의 소스 보기 아이콘과 펼쳐지는 소스 영역
- 적용 범위의 데모 화면 목록과 구체적인 구현 방식은 구현 계획 수립 단계에서 현행 코드를 기준으로 확정한다.
