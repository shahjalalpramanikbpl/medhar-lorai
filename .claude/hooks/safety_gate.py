#!/usr/bin/env python3
"""PreToolUse safety gate for the Medhar Lorai repository."""
import json
import sys

try:
    payload = json.load(sys.stdin)
except Exception:
    print("Safety gate could not parse hook input; blocking the command.", file=sys.stderr)
    sys.exit(2)

command = str((payload.get("tool_input") or {}).get("command", "")).lower()
blocked = [
    ("git push --force", "Force-push is disabled to protect repository history."),
    ("--force-with-lease", "Force-push is disabled to protect repository history."),
    ("git reset --hard", "Hard reset is disabled; use a reviewed recovery plan."),
    ("rm -rf", "Recursive deletion is disabled by the project safety gate."),
    ("firebase deploy", "Production Firebase deployment requires separate explicit approval."),
    ("fastlane supply", "Play Store publishing is not authorized."),
    ("gradle publish", "Publishing tasks are not authorized."),
    ("./gradlew publish", "Publishing tasks are not authorized."),
]
for needle, reason in blocked:
    if needle in command:
        print(reason, file=sys.stderr)
        sys.exit(2)
sys.exit(0)
