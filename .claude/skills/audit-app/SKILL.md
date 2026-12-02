---
name: audit-app
description: Perform a safe, evidence-based audit of the মেধার লড়াই Android app before changing code.
---

# App audit workflow

1. Read root `CLAUDE.md`; inspect `git status --short`, current branch and latest commit.
2. Map app modules, Gradle files, AndroidManifest, WebView assets, scripts, and workflows relevant to the request.
3. Identify the exact feature path and existing tests/validators before suggesting changes.
4. Run available static validators and syntax checks. Do not invent commands; inspect package/workflow files first.
5. Separate findings into Critical / High / Medium / Low and cite file paths and line numbers.
6. Do not change source files during an audit-only request.
7. Never modify locked question-bank masters, Firebase production configuration, signing material, app identity, or monetization settings without explicit approval.
8. End with concise Bengali evidence: সম্পন্ন, বাকি, যাচাই.
