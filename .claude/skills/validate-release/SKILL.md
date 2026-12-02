---
name: validate-release
description: Check signed Release APK readiness and CI evidence for মেধার লড়াই without publishing.
---

# Release validation

1. Inspect current commit, release workflow, Gradle configuration, version generator and validators.
2. Confirm required signing values are referenced securely; never print their values or copy them into files.
3. Run project validators and Gradle release tasks only in an environment with the required SDK and secrets.
4. Verify CI result, run ID, commit SHA, APK artifact name, size and SHA-256 when available.
5. Report separately: CI build success, artifact availability, APK integrity, installation test, device test.
6. Do not publish to Play Store, change version, alter signing setup, or distribute an APK without explicit approval.
