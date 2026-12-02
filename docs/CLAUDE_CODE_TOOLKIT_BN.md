# মেধার লড়াই — Claude Code Toolkit (বাংলা নির্দেশিকা)

## কী যোগ করা হয়েছে
এই রিপোজিটরিতে প্রকল্প-নির্দিষ্ট Claude Code নির্দেশনা, ৪টি specialist agent এবং ৫টি reusable skill যোগ করা হয়েছে। Skill-এর নাম থেকেই slash command পাওয়া যায়:
- `/audit-app`
- `/audit-question-bank`
- `/validate-release`
- `/firebase-review`
- `/repo-check`

Agents:
- `android-app-reviewer`
- `question-bank-auditor`
- `firebase-security-auditor`
- `release-validator`

## ব্যবহার
1. এই repository-র সর্বশেষ `main` branch Claude Code-এ খুলুন।
2. Claude Code project trust prompt দেখালে ফাইলগুলো পর্যালোচনা করে তবেই trust দিন।
3. নতুন session শুরু করুন।
4. প্রয়োজনমতো উপরের slash command লিখুন, অথবা agent-কে নির্দিষ্ট review task দিন।

## গুরুত্বপূর্ণ সীমাবদ্ধতা
- এই ফাইলগুলো project-scoped configuration; এগুলো GitHub-এ commit হলেই আপনার ফোন/কম্পিউটারে Claude Code ইনস্টল হয় না।
- Claude Code CLI এবং Node.js চালানোর উপযোগী computer/cloud development environment প্রয়োজন।
- কোনো MCP server বা credential স্বয়ংক্রিয়ভাবে যুক্ত করা হয়নি। GitHub/Firebase access আলাদা করে নিরাপদভাবে configure করতে হবে।
- Hooks ইচ্ছাকৃতভাবে এখন যোগ করা হয়নি: স্বয়ংক্রিয় shell action অনুমোদনের আগে নিরাপত্তা ও workflow যাচাই প্রয়োজন।
- কোনো paid API, secret, service-account key বা signing key সংরক্ষণ করা হয়নি।
- এই toolkit নিজে থেকে app build, Firebase deploy, বা Play Store publish করে না; কাজের নির্দেশনা ও audit workflow দেয়।

## নিরাপত্তা
কোনো template/skill/agent ব্যবহার করার আগে তার source পড়ুন। অজানা script, hook বা MCP server অনুমতি ছাড়া চালাবেন না। Secrets কখনো chat, source control, log বা report-এ দেবেন না।
