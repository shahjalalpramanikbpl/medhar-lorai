# MCP ও Hooks — মেধার লড়াই

## MCP সিদ্ধান্ত
এই project-এর GitHub repository Claude Code Web-এ সরাসরি connect করা যায়। তাই GitHub-এর জন্য এখনই আলাদা MCP server বা Personal Access Token যোগ করার প্রয়োজন নেই।

এখন কোনো MCP server auto-install করা হয়নি। Firebase MCP বা অন্য external MCP যুক্ত করার আগে:
1. server-এর official source ও publisher যাচাই;
2. read-only scope দিয়ে শুরু;
3. production Firebase access আলাদা রাখা;
4. কোনো token/secret repository বা prompt-এ না রাখা;
5. write/deploy capability কেবল আলাদা অনুমোদনে enable করা।

## Hook
`.claude/settings.json` Bash PreToolUse hook চালু করে এবং `.claude/hooks/safety_gate.py` নিম্নোক্ত কমান্ড আটকায়:
- force push / hard reset
- recursive `rm -rf`
- Firebase deploy
- Play Store publishing / Gradle publish task

এটি একটি অতিরিক্ত safety guard, সম্পূর্ণ security boundary নয়। Claude Code Web Project threads-এ repository hooks নাও চলতে পারে; local CLI/Codespaces session-এ `/status` ও hook test দিয়ে যাচাই করতে হবে। Hook কার্যকর না হলে risky command চালাবেন না।
