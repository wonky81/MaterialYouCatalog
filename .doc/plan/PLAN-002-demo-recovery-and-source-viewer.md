---
requirement: REQ-002-demo-recovery-and-source-viewer.md
related_spec_chapter: "## 7. Material 3 컴포넌트 구현 현황"
status: ACCEPTED
assignee: developer
---

# Implementation Plan: 데모 항목 복구 및 소스 보기 개선

## 1. 목표 및 범위

REQ-002의 Swipe to Dismiss 복구/항목 구분 동작과 소스 보기 버튼이 없는 데모 예제의 소스 표시를 구현한다. Swipe 화면 변경과 기존 `MaterialElementScreen` 기반 데모의 소스 보기 보완을 포함한다. 기존에 소스 보기 버튼이 있는 예제의 동작 및 표현은 유지한다.

## 2. 현행 상태 및 Gap

- `SwipeToDismissScreen`은 세 항목을 `mutableStateListOf`로 표시하고 좌우 swipe 시 항목을 즉시 제거한다. 모든 항목 배경이 `errorContainer`로 같고 제거 항목 기록이나 복구 액션이 없다.
- 공통 `MaterialElementScreen`은 `hasSourceCode=true`일 때 제목 옆 Code 아이콘 토글을 표시하지만, 현재 토글된 소스 영역을 예제 위에 렌더링한다. REQ-002는 소스를 하단에 표시하라고 했으므로 source panel을 해당 데모 예제 아래에 배치하도록 공통 레이아웃 순서를 조정해야 한다. 기존 아이콘 토글은 유지한다.
- `ButtonScreen`의 Elevated Button 예제는 `hasSourceCode`와 `sourceCodeContent`를 사용해 소스 보기 동작을 제공한다.
- 화면별 조사 결과 `MaterialElementScreen` 호출은 있으나 `hasSourceCode=true`가 없는 대상은 다음과 같다. 여러 호출이 있는 화면은 모든 미지원 데모 예제에 대응 소스를 제공해야 한다.

| 화면 파일 | 미지원 데모 수 |
|-----------|---------------:|
| `ui/screen/actions/SwipeToDismissScreen.kt` | 1 |
| `ui/screen/animation/AnimateAsStateScreen.kt` | 3 |
| `ui/screen/animation/AnimatedContentScreen.kt` | 1 |
| `ui/screen/animation/AnimatedVisibilityScreen.kt` | 10 |
| `ui/screen/animation/UpdateTransitionScreen.kt` | 1 |
| `ui/screen/communication/SnackbarScreen.kt` | 1 |
| `ui/screen/containment/BottomSheetScreen.kt` | 1 |
| `ui/screen/containment/CardScreen.kt` | 3 |
| `ui/screen/containment/ListScreen.kt` | 1 |
| `ui/screen/layouts/BoxScreen.kt` | 2 |
| `ui/screen/layouts/ColumnAndRowScreen.kt` | 4 |
| `ui/screen/layouts/DividerScreen.kt` | 1 |
| `ui/screen/selection/CheckboxScreen.kt` | 1 |
| `ui/screen/selection/DatePickerScreen.kt` | 2 |
| `ui/screen/selection/RadioButtonScreen.kt` | 1 |
| `ui/screen/selection/SwitchScreen.kt` | 1 |
| `ui/screen/selection/TimePickerScreen.kt` | 1 |
| `ui/screen/textinputs/TextFieldScreen.kt` | 2 |

Count: 37 active demo examples across 18 screen files, including Swipe to Dismiss. `FontScreen.kt` contains only a commented-out `MaterialElementScreen` call and is excluded because it is not an active demo. This inventory is based on active `MaterialElementScreen` calls without a corresponding `hasSourceCode=true`; `Common.kt` defines the shared component and is not a demo screen.

## 3. 설계 및 데이터 흐름

### Swipe to Dismiss

- Give each list entry a stable identity and an individual background color so entries remain distinguishable as list positions change.
- On a confirmed dismiss, remove the entry from the visible list and retain its item and original index in recoverable state.
- Place a `Recover` action in `MaterialElementScreen.controlContent`, below the example. It restores the most recently dismissed item to its prior position and is disabled or otherwise unavailable when no item can be recovered.
- Repeated dismisses must be recoverable in reverse dismissal order without duplicate entries. Restoring an item must restore its original distinct background assignment.
- Add a `sourceCodeContent` for Swipe to Dismiss and enable its code icon along with the other screen changes.

### Missing demo source viewers

- Reuse `MaterialElementScreen`'s existing `hasSourceCode` and `sourceCodeContent` API and code icon toggle, following `ButtonScreen`'s Elevated Button example for icon presentation and syntax coloring conventions. Move the shared expanded source panel after the component example so the requested bottom placement applies consistently.
- For every demo listed in the inventory, provide a concise Kotlin source snippet that corresponds to that specific demo/example, rather than a generic screen wrapper or another demo's code.
- Keep each icon tied to its own example; toggling one example must not show source for a different example. Existing supported examples remain unchanged.
- Do not expand source buttons to unrelated UI outside `MaterialElementScreen`; the audited inventory is the concrete interpretation of “demo items” for this request.

## 4. Affected files

- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/actions/SwipeToDismissScreen.kt`
- [MODIFY] `app/src/main/java/wonky/product/materialyoucatalog/ui/screen/Common.kt` (render expanded source panel after the component example)
- [MODIFY] Screen files in the inventory above, adding `hasSourceCode` and matching `sourceCodeContent` for every listed unsupported demo.
- [REFERENCE, no expected change] `ui/screen/actions/ButtonScreen.kt` and source-color utilities under `core/sourcecode_viewer/`.

## 5. 수용 기준

1. Swipe list entries have visually distinct colors that stay associated with the same entries after removal and recovery.
2. Swiping an entry either direction removes it from the visible list; a Recover control appears below the example and restores the most recently removed entry at its original position.
3. Multiple removed entries can be recovered in reverse removal order, each once; Recover is unavailable when there is no dismissed item.
4. Each of the 37 listed active demo examples displays the Code icon by its title and, when toggled, displays its own relevant source snippet beneath its example in the same visual style as the existing Elevated Button source viewer.
5. Toggling source for one example does not display another example's code; existing source-enabled examples retain their current behavior.
6. Swipe action and source-view interactions complete without a crash.

## 6. 작업 분해

1. Swipe list item model, stable per-item colors, dismissed-item history, and recover action implement.
2. Update the shared source viewer placement while preserving its icon toggle and visual treatment.
3. Add source code snippets and enable the code viewer for all 37 inventoried active examples across the 18 listed screen files.
4. Review source snippets for example correspondence, verify the list/count inventory and shared viewer behavior, then run project compilation/build checks.

## 7. 경계 사례 및 위험

- Recover after several dismisses: restore in LIFO order at each saved original index; clamp or adjust the index against the current list size to avoid insertion errors.
- Empty visible list: keep the recover action reachable below the example so users can restore an item.
- Repeated recover: prevent duplicate restoration and disable the action once history is empty.
- Swipe animation/state can complete after item removal; key each row by stable identity so Compose state is not reused for another row.
- Source snippets across 37 active examples are a broad edit surface; compare every source viewer with its adjacent demo and ensure callbacks/state names in snippets are illustrative and valid Kotlin.
- Do not alter pre-existing unrelated workspace changes.

## 8. 검증 계획

- Static review: audit each listed active `MaterialElementScreen` call to confirm `hasSourceCode=true` and a demo-specific `sourceCodeContent`; confirm pre-existing source-enabled examples were not changed.
- Verify existing source-enabled screens still toggle the same matching source, now below their examples.
- Behavioral UI verification: exercise left/right swipe, item color identity, one and multiple dismiss/recover cycles, empty-list recovery, and open/close source toggles on representative one-example and multi-example screens. If an Android device/emulator is available, verify screen interaction manually or through existing UI test infrastructure.
- Build: from repository root on Windows, run `./gradlew.bat :app:assembleDebug` with configured `JAVA_HOME`.
- Focused unit tests: only run if implementation adds/modifies a test class; otherwise report that no focused unit-test class was available. Record exact commands, elapsed time, and Gradle task/cache outcomes.
