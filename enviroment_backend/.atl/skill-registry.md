# Skill Registry — Gestiòn de Ambientes y Horarios/Backend

_Last updated: 2026-04-06 12:00 UTC_

## Skill Sources
- User-level directories scanned: `~/.config/opencode/skills` (canonical) and `~/.gemini/skills` (mirror). `.claude/skills`, `.cursor/skills`, and `.copilot/skills` are not present on this workstation.
- No project-level skill folders exist yet (`.claude/skills`, `.gemini/skills`, `.agent/skills`, `skills/`), so user-level copies are authoritative.
- Deduplicated by skill name with preference for the `~/.config/opencode/skills` copy.

## User Skills
| Skill | Trigger Summary | Source |
|-------|-----------------|--------|
| `branch-pr` | When creating/preparing pull requests for Agent Teams Lite | `~/.config/opencode/skills/branch-pr/SKILL.md` |
| `issue-creation` | When filing GitHub issues (bug or feature) under the issue-first workflow | `~/.config/opencode/skills/issue-creation/SKILL.md` |
| `skill-creator` | When the user asks to create a new AI agent skill or document a reusable workflow | `~/.config/opencode/skills/skill-creator/SKILL.md` |
| `go-testing` | When writing or updating Go tests (unit, integration, Bubbletea UI) | `~/.config/opencode/skills/go-testing/SKILL.md` |
| `judgment-day` | When the user explicitly requests the dual-review "judgment day" protocol | `~/.config/opencode/skills/judgment-day/SKILL.md` |

## Project Conventions & References
- `MICROSERVICES-ARCHITECTURE.md` — Source of truth for service topology, ports, Eureka/Gateway wiring, startup order, and shared Spring Cloud configuration.
- `run-auto.sh` — Auto-installer + runner that provisions Java 17, starts PostgreSQL via Docker (or local), loads `gestion-ambientes/sql/monolith_schema.sql`, and boots the monolith with the `monolith-static` profile while persisting the PID for safe stops.
- `run-monolith.sh` — Slim helper that exports the monolith env vars and executes `mvn spring-boot:run -pl gestion-ambientes -Dspring-boot.run.profiles=monolith-static` once the database already exists.
- _Legacy reference_ `run-all.sh` — Mentioned in older docs but no longer present; plan any new automation work around `run-auto.sh` instead.
- `README_CASOS_DE_PRUEBA_BACKEND.md` — Catalog of 50 backend test cases grouped by microservice/endpoints to drive regression coverage.
- `TABLA_PRIORIDAD_CASOS_BACKEND.md` — Priority table that ranks each backend test case (crítica/alta/media) and documents the rationale.
- `Microservices-Schedule.postman_collection.json` — Gateway-scoped Postman collection (auth variables baked in) for manual API verification end to end.
- _No AGENTS.md/CLAUDE.md/.cursorrules were found inside the repository; default to global agent instructions from `~/.config/opencode/AGENTS.md` until project-level directives are added._

## Compact Rules

### branch-pr
- Every pull request MUST link an approved GitHub issue and include exactly one `type:*` label; blank or unlabeled PRs are blocked by CI.
- Branch names follow `type/description` (regex `^(feat|fix|chore|docs|style|refactor|perf|test|build|ci|revert)/[a-z0-9._-]+$`).
- Use the PR template sections verbatim: linked issue line, PR type checkbox, 1-3 bullet summary, change table, and the provided test-plan checklist.
- Run `shellcheck` on any modified scripts before submission; conventional commits map to the PR type labels (e.g., `feat` -> `type:feature`).

### issue-creation
- Contributors MUST use the official bug or feature templates; blank issues are disabled and questions belong in Discussions.
- Every new issue auto-gets `status:needs-review`; maintainers add `status:approved` before any PR work starts.
- Fill all required fields (pre-flight checks, repro steps, expected/actual behavior, affected area) to keep approval fast and deterministic.
- Templates auto-label issues (`bug` or `enhancement`) and maintainers layer on priority labels as needed.

### skill-creator
- Follow the canonical skill folder layout (`skills/{name}/SKILL.md` with optional `assets/` + `references/`).
- Frontmatter must include name, trigger description, Apache-2.0 license, author, version; triggers live inside the description block.
- Document critical patterns, decision trees, concise examples, and a Commands section; reference local docs via `references/`, not web URLs.
- Apply the naming conventions (`technology`, `project-component`, `action-target`) and add each new skill to `AGENTS.md` after creation.

### go-testing
- Default to table-driven tests with `t.Run` for permutations; keep inputs/expectations explicit per case.
- For Bubbletea TUIs, test `Model.Update` transitions directly and simulate key messages; use `teatest.NewTestModel` for interactive flows.
- Golden-file tests capture rendered UI output; refresh via `-update` flag and compare against `testdata/*.golden`.
- Mock side effects / file IO with interfaces + `t.TempDir()`, and gate heavier tests with `testing.Short()` when needed.

### judgment-day
- Triggered only when the user says "judgment day" (or synonyms) — run the skill resolver first to inject Compact Rules into judges/fix agent.
- Launch two blind judges in parallel via `delegate`; neither can see the other's output or existence.
- Synthesize verdicts into confirmed vs suspect findings; confirmed issues require a fix agent and another judge round.
- After two fix iterations with remaining issues, pause and ask the user whether to continue; judges/fix agent must report their skill-resolution status.
