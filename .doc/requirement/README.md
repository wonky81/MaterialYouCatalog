# Requirements 폴더 안내

이 폴더는 **신규 기능 요구사항** 및 **개선사항**을 등록하는 공간입니다.

## 요구사항 등록 방법

1. 이 폴더에 새 마크다운 파일을 생성합니다.
   - 파일 명명 규칙: `REQ-{번호}-{기능명}.md` (예: `REQ-001-navigation-drawer.md`)
2. 요구사항 파일에는 다음 항목을 포함합니다:
   - **목적 (Purpose)**: 이 기능/변경이 필요한 이유
   - **요구사항 (Requirements)**: 구체적인 기능 요건
   - **참고사항 (Notes)**: 제약 조건, 디자인 가이드라인, 참고 링크 등

## 파이프라인 실행

요구사항 파일을 등록한 후 에이전트에게 다음과 같이 요청하면 하네스가 자동으로 실행됩니다:

```
".doc/requirement/ 하단의 요구사항을 읽고 Gap 분석을 수행한 뒤, 구현 계획을 작성하고 코드를 개발해줘."
```

## 현재 등록된 요구사항

| 파일 | 제목 | 상태 |
|------|------|------|
| [REQ-001-material3-component-audit.md](REQ-001-material3-component-audit.md) | Material Design 3 컴포넌트 감사 및 신규 컴포넌트 식별 | 등록됨 |
| [REQ-002-demo-recovery-and-source-viewer.md](REQ-002-demo-recovery-and-source-viewer.md) | 데모 항목 복구 및 소스 보기 개선 | 등록됨 |
| [REQ-003-travel-home-showcase.md](REQ-003-travel-home-showcase.md) | 여행 앱 홈 쇼케이스 | 등록됨 |
| [REQ-004-three-distinct-showcases.md](REQ-004-three-distinct-showcases.md) | 서로 다른 디자인의 쇼케이스 3종 추가 | 등록됨 |
