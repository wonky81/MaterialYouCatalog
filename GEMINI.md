# MaterialYouCatalog Agent Harness

Use the same hub-and-spoke workflow as `AGENTS.md`. Gemini CLI is the workflow hub: it owns the user conversation, scope, sequencing, integration, and final report. Project specialists are defined in `.gemini/agents/` and detailed role contracts live in `.doc/agent/`.

## Workflow

For a source or behavior change, delegate sequentially:

1. **Designer** inspects the request, codebase, and docs; updates relevant `.doc/spec/` (e.g. `system_spec.md`); and creates an actionable `.doc/plan/` plan with testable acceptance criteria.
2. **Hub review** checks scope, feasibility, acceptance criteria, and unresolved decisions before implementation.
3. **Developer** implements only the accepted plan and reports changed paths and checks actually performed.
4. **Tester** independently verifies the change against the same plan and acceptance criteria, runs relevant checks, and reports evidence and defects. Tester reports fixes; Developer implements them.
5. **Post-test retrospective** runs after Tester and any repair/re-check cycles finish. Evaluate the actual run against the harness criteria in `.doc/agent/harness.md`; report evidence-backed strengths and concrete improvement proposals. Ask whether the user wants the proposals applied. Do not change harness files without acceptance.
6. **Hub integration** reviews all reports and the final diff, owns completion status, and responds to the user with the feature outcome and retrospective.

Skip downstream phases for documentation-only or genuinely trivial resource-only work. The hub may handle small tasks directly. When a specialist agent fails or is blocked (e.g. quota limit, RESOURCE_EXHAUSTED 429), the hub may directly take over and execute the phase without stopping the pipeline. Keep dependent phases sequential; parallelize only independent investigations that do not edit overlapping files. Limit defect-fix/recheck cycles to three, then report remaining issues and evidence.

## Handoff contract

Pass the task summary, relevant paths, accepted plan path/version, scope, and expected output. Require each specialist to return:

```text
Task:
Input/plan version:
Work completed:
Files changed or inspected:
Acceptance criteria and evidence:
Unresolved questions, failures, or blockers:
Next handoff:
```

Plans are handoff contracts. If the implementation requires a design change, return it to the hub for a decision. Preserve pre-existing user changes and never claim a check passed without evidence. See `.doc/agent/harness.md` for the full lifecycle and `.doc/agent/` for role contracts.

Skip the retrospective when verification was intentionally skipped for documentation-only or genuinely trivial resource-only work; note that the full pipeline was not exercised. Base findings on observed plans, handoffs, test evidence, and friction. Report what worked, what could improve, the specific instruction/file to change, and the expected benefit. Keep this separate from product acceptance and do not manufacture a change when none is justified.

## Project context

- Android showcase app for Material 3 and Material You components using Kotlin, Jetpack Compose, Material 3, Hilt, and Coroutines/Flow.
- Package: `wonky.product.materialyoucatalog`
- On Windows, use `./gradlew.bat` from the repository root. Ensure `JAVA_HOME` is configured in PowerShell (e.g. `$env:JAVA_HOME = "C:\Users\<user>\AppData\Local\Programs\IntelliJ IDEA\jbr"` or Android Studio JBR) before running Gradle commands.
- Use `.doc/requirement/`, `.doc/spec/` (e.g. `system_spec.md`), and `.doc/plan/` as project sources of truth when present.
