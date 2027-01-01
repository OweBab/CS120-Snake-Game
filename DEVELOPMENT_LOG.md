# Development Log – CS120 Snake Game

This log records actual development progress for the CS120 Snake Game project.

## 2026-12-31 (Stage 1 – Baseline verification & design documentation)

**OpenCode automation involvement:** This entry was produced during a scheduled OpenCode automation session (Stage 1) targeting the project's existing OpenCode session, working in `C:\Users\owenb\source\CS120-Snake-Game`.

### What was inspected (actual state)
- Repository inspected (clean `master` branch, up to date with `origin/master`).
- Files present at inspection: `.gitignore`, `README.md`, `src/SnakeGame.java`, `src/GamePanel.java`, `bin/` (compiled classes present locally), `.git/`.
- No `DEVELOPMENT_LOG.md`, `PROJECT_PROPOSAL.md`, or `DESIGN.md` existed before this session.
- Code review summary (baseline): `SnakeGame.java` creates the JFrame and launches `GamePanel`. `GamePanel.java` implements a 20x20 grid, a 3-segment snake starting near center, arrow-key movement with direct-reversal prevention, a Swing Timer (150 ms) for movement, and edge wrap-around (no food, no growth, no collision/game-over, no score, no restart).

### Changes made
- Created `PROJECT_PROPOSAL.md` (goal, scope, current baseline, planned milestones, compile/run, controls).
- Created `DESIGN.md` (class responsibilities, current state/methods, planned milestone extensions).
- Created `DEVELOPMENT_LOG.md` (this log) to track actual progress.
- No gameplay code changes were required; baseline compiled and launched as-is.

### Verification / test results (actual)
- Compile: `javac -d bin src/SnakeGame.java src/GamePanel.java` → exit code 0 (success), no compiler errors.
- Smoke run: launched with `java -cp bin SnakeGame` using a background process; process remained running for ~2 seconds (window launched, no immediate crash), then was stopped manually for the check. No interactive gameplay test automation was performed beyond this launch smoke test.

### Follow-up (same day, small readability pass)
- Made small comment/wording tweaks in `SnakeGame.java` and `GamePanel.java` to make the baseline code read more naturally (no behavior changes).
- Verification after tweak: `javac -d bin src/SnakeGame.java src/GamePanel.java` → exit code 0; smoke run launched and stayed running ~2 seconds, then was stopped manually.

### Notes / next planned work
- Stage 2 (next): implement food spawning/collection and snake growth, then update log and commit/push tested work.
