---
name: repo-check
description: Run a disciplined pre-change and post-change repository check with evidence and a concise Bengali report.
---

# Repository check

1. Record branch, HEAD SHA, and clean/dirty working-tree state.
2. Inspect the relevant code and existing CI validators.
3. Before edits, state intended files and regression risks.
4. After edits, run syntax checks and targeted validators, then relevant full CI checks where feasible.
5. Review the diff for unrelated changes, secrets, accidental generated files, and lockfile churn.
6. Never claim remote CI or device testing unless the run/result is available.
7. Report exact files changed, checks passed/failed/not run, commit SHA if committed, and one next action.
