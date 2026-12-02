---
name: firebase-review
description: Review Firebase Auth, Firestore rules, leaderboard, and presence flows for security and correctness.
---

# Firebase review checklist

- Identify all Firebase client initialization and data paths.
- Trace authentication state and account linking assumptions.
- Review Firestore rules against every relevant client read/write.
- Check leaderboard score manipulation, ownership checks, presence expiry, and public data exposure.
- Confirm no service-account JSON, private key, API secret, or token is tracked.
- Do not deploy rules or modify production Firebase configuration without explicit approval.
- Label findings as static analysis unless live tests were actually performed.
