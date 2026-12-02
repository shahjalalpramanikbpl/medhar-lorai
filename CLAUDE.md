# মেধার লড়াই — Claude Code Project Guide

## Project identity
- Android app: Battle of Brains / মেধার লড়াই
- Package: `com.medhar.lorai`
- Repository: `shahjalalpramanikbpl/medhar-lorai`
- Main branch: `main`
- Android project uses Kotlin/Gradle with a WebView-based app experience and JavaScript assets.

## Non-negotiable working rules
1. Inspect the current branch, working tree, latest commit, project structure, and relevant tests before changing anything.
2. Never claim a test, build, device installation, Firebase operation, or release succeeded unless its output proves it.
3. Never edit protected/locked question-bank masters or brand assets unless the task explicitly authorizes it.
4. Preserve the locked question-bank counts and audit decisions. Current reference master: 2,542 Job Preparation questions:
   - বাংলা ভাষা ও সাহিত্য 406
   - English 463
   - বাংলাদেশ ও আন্তর্জাতিক সাধারণ জ্ঞান 231
   - সাধারণ বিজ্ঞান 248
   - কম্পিউটার ও ICT 189
   - মানসিক দক্ষতা ও IQ 155
   - পরিমাণগত দক্ষতা অনুশীলন 188
   - English Literature 285
   - যুক্তি ও বিশ্লেষণ 252
   - সাম্প্রতিক ঘটনা ও সমসাময়িক জ্ঞান 125
5. Bengali and English banks are locked at 406 and 463 respectively. Do not reopen them without explicit approval.
6. Duplicate rule: remove only extra exact copies; preserve distinct examples and distinct option sets.
7. Quiz rules: 10 questions per level; +1 correct, -0.25 wrong; answer selection requires explicit confirmation; question labels use Bengali numerals.
8. Do not introduce paid features, AdMob, Play Store publishing, or production Firebase changes without explicit approval.
9. Do not expose, print, commit, or request secrets. Never place signing keys, Firebase service credentials, API tokens, or user data in Git.
10. Prefer small, reviewable changes. Run the narrowest relevant checks, then the full repository validators where practical.
11. Before a commit, summarize changed paths and test evidence. Do not force-push or rewrite history.
12. Release APK means signed Release build only; never substitute a debug APK.

## Repository validation
Inspect package scripts, Gradle tasks, and GitHub Actions before choosing commands. Existing project validators include scripts under `scripts/`; do not assume a script name without checking it. If the environment lacks Android SDK, signing secrets, or Firebase access, report the limitation rather than simulating a successful build.

## Release safety
- Do not change versionCode/versionName or signing configuration unless requested.
- Do not trigger a production release or publish to Play Store.
- Verify artifact name, run ID, commit SHA, file size, and checksum when an artifact is produced.
- Device installation and real-device behavior must be reported as untested unless actually tested.

## User communication
The project owner prefers concise Bengali progress reports: সম্পন্ন / বাকি / যাচাই. Report exact evidence and one next action. Avoid repeated audits of already locked work.
