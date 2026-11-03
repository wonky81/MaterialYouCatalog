# MaterialYouCatalog Agent Harness

Codex is the workflow hub for repository tasks. It owns the user conversation, scope, phase order, integration, and final report. Use the project agents in `.codex/agents/` for bounded design, implementation, and verification work.

## Workflow

For a request that changes application behavior or source code, use these dependent phases in order:

1. **Design**: ask `designer` to inspect the request, relevant code, and project docs. It updates applicable `.doc/spec/` material (e.g. `system_spec.md`) and creates or updates a plan under `.doc/plan/` with testable acceptance criteria.
2. **Review the design**: the hub checks scope, feasibility, acceptance criteria, and unresolved decisions. Do not start implementation while the plan has material gaps.
3. **Implement**: ask `developer` to implement the accepted plan and report changed paths and checks actually performed.
4. **Verify independently**: ask `tester` to check the implementation against the plan and acceptance criteria, run the relevant project checks, and report evidence. The tester should not implement product fixes; report defects to the hub.
5. **Resolve failures**: send concrete findings to `developer`, then have `tester` re-check the correction. Limit retries to three cycles; after that, report remaining failures and evidence.
6. **Retrospective**: after Tester finishes and any repair/re-check loop ends, evaluate this run against the harness criteria below. Report observed strengths and concrete improvement opportunities to the user, and ask whether to apply any proposed harness changes. Do not modify harness guidance without the user's acceptance.
7. **Integrate**: inspect the final diff and phase reports. The hub alone decides completion and reports changed files, verification, retrospective findings, and limitations to the user.

Skip implementation and verification when the request only requires documentation/specification updates or a genuinely trivial resource-only change. The hub may handle small tasks directly without spawning agents. When a specialist agent fails or is blocked (e.g. quota limit, RESOURCE_EXHAUSTED 429), the hub may directly take over and execute the phase without stopping the pipeline. Delegate dependent phases sequentially; parallelize only independent investigations with non-overlapping files.

## Handoff contract

Every phase handoff includes the task ID or concise request, relevant paths, plan version/path, scope, and expected output. Each agent returns:

```text
Task:
Input/plan version:
Work completed:
Files changed or inspected:
Acceptance criteria and evidence:
Unresolved questions, failures, or blockers:
Next handoff:
```

Plans are contracts: Developer follows the accepted plan; Tester evaluates against the same plan and acceptance criteria. If implementation reveals a needed design change, return it to the hub for a design decision rather than silently changing scope. Never claim a check passed without its command/result or other concrete evidence.

## Post-test harness retrospective

Run this review only after Tester has completed verification and all requested repair/re-check cycles have ended. Skip it when verification was intentionally skipped for documentation-only or genuinely trivial resource-only work; state that the pipeline did not exercise the full harness. Base the review on this run's actual plans, handoffs, reports, commands, outcomes, and observed friction. Do not invent process issues or infer quality from a successful build alone.

Report:

- **잘된 점**: specific harness behaviors that helped, with a brief observation or artifact as evidence.
- **개선점**: concrete failure, ambiguity, repeated clarification, unnecessary handoff, missing evidence, rework, or other friction; distinguish observed facts from hypotheses.
- **제안**: for each actionable improvement, name the instruction/file to change, the proposed adjustment, and its expected benefit. Prefer a narrow change and avoid rewriting guidance based on a one-off event unless the risk is material.
- **User decision**: ask whether to apply each proposed change (or offer one concise accept/reject choice for a coherent set). Do not edit `AGENTS.md`, `GEMINI.md`, `.doc/agent/`, or agent definitions as part of the retrospective unless the user accepts the proposal.

Keep this retrospective separate from feature acceptance: it does not alter test results, reopen implementation, or delay reporting the feature outcome. If there is no actionable improvement, say so instead of manufacturing one.

## Shared rules

- Preserve existing user changes. Inspect Git status before edits and do not revert unrelated or pre-existing staged changes.
- Keep each agent's scope narrow. Do not let specialists change the user-facing scope or claim overall completion.
- Report tests/builds only when actually run. For source changes, verification is a workflow phase; choose checks appropriate to the change and note checks that could not run.
- Project: Android showcase app using Kotlin, Jetpack Compose, Material 3, Hilt, and Coroutines/Flow. On Windows, use `./gradlew.bat` from the repository root. Ensure `JAVA_HOME` is configured in PowerShell (e.g. `$env:JAVA_HOME = "C:\Users\<user>\AppData\Local\Programs\IntelliJ IDEA\jbr"` or Android Studio JBR) before running Gradle commands.
- Detailed role instructions and plan conventions: `.doc/agent/harness.md` and `.doc/agent/{designer,developer,tester}.md`.
