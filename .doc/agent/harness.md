# MaterialYouCatalog Agent Harness

This document is the shared workflow contract for Codex and Gemini CLI. Their native entry points are `AGENTS.md` / `.codex/agents/` and `GEMINI.md` / `.gemini/agents/`, respectively. Keep platform files concise and aligned with this lifecycle.

## Architecture

```text
User request → Hub/orchestrator → Designer → hub review → Developer → Tester
                                         ↑                    │       │
                                         └── design decision ─┘       └─ defect → Developer → re-test
                  Hub evaluates harness run, proposes improvements, then reports to user
```

The hub owns user communication, scope, sequencing, acceptance criteria, integration, and final completion status. Designer, Developer, and Tester are specialists with narrow contracts. The normal pipeline is sequential because each phase depends on the prior artifact. Parallel work is appropriate only for independent, non-overlapping investigation.

## Lifecycle

1. **Intake** — Hub summarizes the request, scope, constraints, and completion criteria. Preserve all pre-existing worktree and index changes.
2. **Design** — Designer analyzes the relevant requirement and current code. Update relevant `.doc/spec/` material (e.g. `system_spec.md`). For a source change, write `.doc/plan/PLAN-{REQ_NO}-{slug}.md` with testable acceptance criteria, dependencies, edge cases, risks, and small verifiable tasks. Do not include full code dumps.
3. **Design gate** — Hub checks the plan for completeness, consistency, feasibility, and unresolved decisions. Return gaps to Designer before implementation. For documentation-only and genuinely trivial resource-only work, skip implementation and testing.
4. **Implementation** — Developer reads the accepted plan and implements its scope. If it discovers a material plan conflict, it pauses the affected work and asks the hub to route a design decision.
5. **Independent verification** — Tester checks each acceptance criterion against the changes and evidence. It may add or adjust tests relevant to the feature and run appropriate Gradle tasks. It reports failures and reproduction details; it does not silently implement product fixes.
6. **Repair loop** — Hub sends concrete findings to Developer, then asks Tester to re-check. Stop after three fix/re-check cycles and report any remaining issues with evidence.
7. **Harness retrospective** — After Tester completes and any repair/re-check cycles end, the hub evaluates how the harness performed in this run. Base findings on actual plans, handoffs, reports, verification evidence, and observed friction. Report evidence-backed strengths and concrete improvement opportunities, distinguish facts from hypotheses, and identify the specific instruction/file to change plus expected benefit. Skip this review when verification was intentionally skipped for documentation-only or genuinely trivial resource-only work; state that the full pipeline was not exercised. Do not manufacture improvements when there is no useful finding.
8. **Integration and report** — Hub reviews phase reports and the final diff, confirms feature status against acceptance criteria, and reports the feature outcome together with the retrospective to the user. Keep the retrospective separate from product acceptance; it must not change test results or reopen implementation.

## Applying harness improvements

- The retrospective produces proposals; it does not authorize edits to the harness.
- Ask the user whether to apply each proposal or a clearly grouped set of proposals.
- Only after acceptance, update the narrowest relevant guidance among `AGENTS.md`, `GEMINI.md`, `.doc/agent/`, and the platform agent definitions. Keep the two platform entry points aligned with the shared lifecycle.
- Describe the observation, proposed wording/change, and expected benefit so the user can make an informed choice. Avoid broad prompt rewrites based on an isolated low-impact incident.

## Handoff template

Each assignment states task ID/request, role, relevant paths, plan path and version, bounded scope, expected artifact, and acceptance criteria. Each response follows this compact record:

```text
Task:
Input/plan version:
Work completed:
Files changed or inspected:
Acceptance criteria and evidence:
Unresolved questions, failures, or blockers:
Next handoff:
```

Pass concise summaries and artifact paths rather than duplicating the entire conversation. A plan is the shared contract: Developer implements it and Tester verifies against it. The hub arbitrates disagreement or scope change.

## Plan format

Use YAML frontmatter consistent with existing project plans, for example:

```yaml
---
requirement: REQ-001-material3-component-audit.md
related_spec_chapter: "## 7. Material 3 컴포넌트 구현 현황"
status: DRAFT
assignee: designer
---
```

Then include goal/scope, current-state gap analysis, proposed design and data flow, affected components/files, acceptance criteria, task breakdown, edge cases, risks, and verification approach. Use an existing `REQ-*` identifier when available; do not invent a requirement number if none exists.

## Reliability rules

- Keep specialist roles and tool scopes narrow. Do not split roles further without a demonstrated recurring need.
- Protect the shared workspace: avoid concurrent edits to the same files and preserve unrelated staged/unstaged changes.
- Tester reports exact commands, outcomes, and relevant logs or reproducible steps. Distinguish passed, failed, skipped, and not-run checks.
- Neither a plan nor an agent's unsupported claim is evidence that behavior is correct.
- Only the hub declares the whole task complete and communicates the final result.

## Project context

MaterialYouCatalog is an Android showcase app for Material 3 and Material You components using Kotlin, Jetpack Compose, Material 3, Hilt, and Coroutines/Flow. Run Gradle from the repository root with `./gradlew.bat` on Windows. Requirements, specs, and plans live under `.doc/requirement/`, `.doc/spec/`, and `.doc/plan/` when present.
