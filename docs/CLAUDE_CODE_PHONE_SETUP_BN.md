# ফোন থেকে Claude Code ব্যবহার — মেধার লড়াই

## সবচেয়ে সহজ পদ্ধতি: Claude Code Web
স্থানীয় কম্পিউটার, Node.js বা Android-এ terminal install করার প্রয়োজন নেই।

1. Android Chrome-এ `https://claude.ai/code` খুলুন।
2. Claude account-এ sign in করুন। Claude Code access-সহ subscription বা সমর্থিত Console access প্রয়োজন হতে পারে; ChatGPT subscription দিয়ে এটি স্বয়ংক্রিয়ভাবে পাওয়া যায় না।
3. প্রথমবার GitHub connect/authorize করতে বললে আপনার GitHub account দিয়ে অনুমতি দিন।
4. Repository হিসেবে `shahjalalpramanikbpl/medhar-lorai` নির্বাচন করুন।
5. Branch হিসেবে `main` নিন।
6. Session শুরু হলে Claude Code repository-র `CLAUDE.md`, `.claude/agents/` এবং `.claude/skills/` পড়বে।
7. কোনো কাজ দেওয়ার আগে Plan/Review চাইবেন; source edit, command, commit বা push-এর অনুমতি বুঝে দেবেন।

## প্রস্তুত Skills / Slash commands
- `/audit-app`
- `/audit-question-bank`
- `/validate-release`
- `/firebase-review`
- `/repo-check`

প্রথম পরীক্ষার prompt:
`প্রথমে শুধু /repo-check এবং /audit-app অনুযায়ী read-only audit করো। কোনো ফাইল পরিবর্তন, commit, Firebase action বা release build করবে না। ফলাফল বাংলায় দাও।`

## নিরাপত্তা
- GitHub login/password, PAT, signing key, Firebase service-account JSON বা API secret chat-এ দেবেন না।
- প্রথম পরীক্ষায় read-only audit-ই চালান।
- Question bank locked master পরিবর্তনের আগে আলাদা অনুমোদন আবশ্যক।
- Play Store publish, Firebase deploy, paid feature বা AdMob পরিবর্তন অনুমোদিত নয়।
- Project safety hook স্থানীয়/CLI session-এ Bash command আটকাতে পারে। Claude Code Web-এর multi-repository Project threads-এ repository `.claude/settings.json` hooks কার্যকর নাও হতে পারে; তাই web session-এও প্রতিটি command review করবেন।
- CI checks-কে বাধ্যতামূলক প্রমাণ হিসেবে ধরুন; ফোনে APK install test না করলে সেটিকে untested বলবেন।

## CLI / Codespaces বিকল্প
কোনো computer/cloud terminal ব্যবহার করলে official native installer:
`curl -fsSL https://claude.ai/install.sh | bash`
তারপর `claude --version`, `claude` এবং `/login`। Browser-based Claude Code Web ব্যবহার করলে এই install ধাপ প্রয়োজন নেই।
