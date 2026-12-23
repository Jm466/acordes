#!/usr/bin/env bash
# SPDX-License-Identifier: GPL-3.0-or-later
# Checks that the commits in a range follow Conventional Commits (decision 0020).
# Usage: check-commits.sh BASE HEAD
set -euo pipefail

pattern='^(feat|fix|refactor|perf|test|docs|build|ci|chore)(\([a-z0-9-]+\))?!?: [^ ].*$'
failed=0

while IFS= read -r subject; do
  if [[ ! $subject =~ $pattern ]]; then
    printf 'Not a Conventional Commit: %s\n' "$subject" >&2
    failed=1
  fi
done < <(git log --no-merges --format=%s "$1..$2")

exit "$failed"
