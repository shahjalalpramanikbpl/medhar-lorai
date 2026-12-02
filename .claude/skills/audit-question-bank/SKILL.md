---
name: audit-question-bank
description: Audit question-bank data for correctness, exact duplicates, malformed records, and locked-master consistency.
---

# Question-bank audit rules

- First inspect existing audit ledgers, master files, validators, and batch boundaries.
- Use 10-batch checkpoints only when starting a new authorized batch audit.
- Compare each new 10-batch group against the already consolidated master before locking.
- Exact duplicates only are removed. Preserve distinct examples and different option sets.
- Verify question, all options, correct answer, explanation, and source/currentness where applicable.
- Keep correction counts, duplicate counts, rejected items, pending verification, and final kept counts separate.
- Never reopen Bengali (406) or English (463) locked banks without explicit approval.
- Never change the consolidated 2,542-question Job Preparation master without authorization.
- Commit audit records only after the full checkpoint is complete and checks pass.
