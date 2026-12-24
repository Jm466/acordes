#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-3.0-or-later
"""Measure a task's changes and keep the ledger of accumulated task sizes.

Usage:
  test_ledger.py measure [--base REF]       Classify the uncommitted changes (vs HEAD, or vs REF).
  test_ledger.py add SIZE SUMMARY [-m MOD]  Record a finished task; print the test level to run.
  test_ledger.py status                     Show the tasks accumulated since the last full run.
  test_ledger.py reset                      Clear the ledger after a full test run passed.

SIZE is one of: none, small, medium, large.
The ledger lives in <repo>/.claude/test-ledger.json and is not committed.
"""

from __future__ import annotations

import argparse
import datetime as dt
import json
import subprocess
import sys
from pathlib import Path

POINTS = {"none": 0, "small": 1, "medium": 3, "large": 6}
LAYERS = {"domain", "core", "adapters"}
EMPTY_TREE = "4b825dc642cb6eb9a060e54bf8d69288fbee4904"

# Paths whose changes never require tests (documentation, listings, CI and agent config).
NO_TEST_PREFIXES = ("docs/", "fastlane/", ".github/", ".claude/")
NO_TEST_FILES = {"LICENSE", ".gitignore", "README.md", "AGENTS.md"}

# Paths that affect the whole build: any change here makes the task large.
BUILD_WIDE_PREFIXES = ("gradle/", "build-logic/", "config/")
BUILD_WIDE_FILES = {
    "settings.gradle.kts",
    "build.gradle.kts",
    "gradle.properties",
    "gradlew",
    "gradlew.bat",
    ".editorconfig",
}


def git(*args: str) -> str:
    return subprocess.run(["git", *args], check=True, capture_output=True, text=True).stdout


def repo_root() -> Path:
    return Path(git("rev-parse", "--show-toplevel").strip())


def ledger_path() -> Path:
    return repo_root() / ".claude" / "test-ledger.json"


def load_ledger() -> dict:
    path = ledger_path()
    if path.exists():
        return json.loads(path.read_text())
    return {"tasks": []}


def save_ledger(ledger: dict) -> None:
    path = ledger_path()
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(ledger, indent=2, ensure_ascii=False) + "\n")


def module_of(path: str) -> str | None:
    """Map a file path to its Gradle module path, e.g. modules/chords/domain/... -> :modules:chords:domain."""
    parts = path.split("/")
    if parts[0] != "modules":
        return None
    if len(parts) > 2 and parts[1] == "app":
        return ":modules:app"
    if len(parts) > 3 and parts[2] in LAYERS:
        return f":modules:{parts[1]}:{parts[2]}"
    return None


def is_no_test(path: str) -> bool:
    if path in NO_TEST_FILES or path.startswith(NO_TEST_PREFIXES):
        return True
    return path.endswith(".md")


def is_build_wide(path: str) -> bool:
    if path in BUILD_WIDE_FILES or path.startswith(BUILD_WIDE_PREFIXES):
        return True
    # A module's own build script declares its dependencies: treat it as build-wide too.
    return path.endswith(".gradle.kts") or path.endswith("libs.versions.toml")


def numstat(base: str) -> list[tuple[list[str], int]]:
    """Paths and lines added + removed of each changed file; a renamed file has its old and new path."""
    # With -z, a rename is "added\tremoved\t\0old\0new\0" instead of the unparseable "{old => new}" form.
    fields = git("diff", "--numstat", "-z", base).split("\0")
    entries = []
    i = 0
    while i < len(fields) and fields[i]:
        added, removed, path = fields[i].split("\t", 2)
        lines = (0 if added == "-" else int(added)) + (0 if removed == "-" else int(removed))
        if path:
            entries.append(([path], lines))
            i += 1
        else:
            entries.append(([fields[i + 1], fields[i + 2]], lines))
            i += 3
    return entries


def changed_lines(base: str) -> dict[str, int]:
    """Lines added + removed per file, including untracked files."""
    counts: dict[str, int] = {}
    for paths, lines in numstat(base):
        # A renamed file changes both its old and its new place, even if no line changed.
        for path in paths:
            counts[path] = counts.get(path, 0) + lines
    for path in git("ls-files", "--others", "--exclude-standard").splitlines():
        try:
            counts[path] = len((repo_root() / path).read_text(errors="ignore").splitlines())
        except (IsADirectoryError, FileNotFoundError):
            counts[path] = 0
    return counts


def measure(base: str | None) -> None:
    if base is None:
        has_head = subprocess.run(["git", "rev-parse", "--verify", "-q", "HEAD"], capture_output=True).returncode == 0
        base = "HEAD" if has_head else EMPTY_TREE
    counts = changed_lines(base)
    if not counts:
        print("No changes.")
        return

    no_test, build_wide, other = [], [], []
    modules: dict[str, int] = {}
    for path, n in sorted(counts.items()):
        if is_no_test(path):
            no_test.append(path)
        elif is_build_wide(path):
            build_wide.append(path)
        elif (mod := module_of(path)) is not None:
            modules[mod] = modules.get(mod, 0) + n
        else:
            other.append(path)

    code_lines = sum(modules.values())
    print(f"Files changed: {len(counts)}")
    print(f"No-test files: {len(no_test)}")
    for path in build_wide:
        print(f"Build-wide:    {path}")
    for mod, n in sorted(modules.items()):
        print(f"Module:        {mod} ({n} lines)")
    for path in other:
        print(f"Unclassified:  {path}  <- decide by hand")
    print(f"Code lines changed: {code_lines}")

    if build_wide:
        size = "large"
    elif not modules and not other:
        size = "none"
    elif len(modules) > 3 or code_lines > 400:
        size = "large"
    elif len(modules) > 1 or code_lines > 100:
        size = "medium"
    else:
        size = "small"
    print(f"\nSuggested size: {size}")
    if size == "small":
        print("Raise to medium if the public API of a domain or core module changed.")
    if modules:
        print("Modules (pass with -m to 'add'): " + " ".join(sorted(modules)))


def level_for(total: int) -> str:
    if total >= POINTS["large"]:
        return "large"
    if total >= POINTS["medium"]:
        return "medium"
    return "small" if total > 0 else "none"


# Gradle must run with the JDK in .tools/, and the shell state does not persist between the agent's commands.
GRADLE = "source scripts/dev-env.sh && ./gradlew"
CHECK_COMMAND = f"{GRADLE} check"


def affected_command(modules: list[str]) -> str:
    targets = " ".join(f"{m}:buildDependents" for m in modules) if modules else "<module>:buildDependents"
    return f"{GRADLE} {targets}"


def add(size: str, summary: str, modules: list[str]) -> None:
    if size == "none":
        print("Task size: none. No tests to run; the ledger is unchanged.")
        return
    ledger = load_ledger()
    ledger["tasks"].append(
        {
            "date": dt.datetime.now().isoformat(timespec="seconds"),
            "size": size,
            "points": POINTS[size],
            "summary": summary,
            "modules": modules,
        }
    )
    save_ledger(ledger)
    total = sum(t["points"] for t in ledger["tasks"])
    level = level_for(total)
    print(f"Accumulated: {len(ledger['tasks'])} task(s), {total} point(s) -> level: {level}\n")
    if level == "small":
        print(f"1. Before committing, run the affected tests:\n   {affected_command(modules)}")
    elif level == "medium":
        print(f"1. Now, run the affected tests:\n   {affected_command(modules)}")
        print(f"2. Before committing, run all tests:\n   {CHECK_COMMAND}")
        print("3. When ./gradlew check passes: test_ledger.py reset")
    else:
        print(f"1. Now, run all tests:\n   {CHECK_COMMAND}")
        print("2. When ./gradlew check passes: test_ledger.py reset")


def status() -> None:
    ledger = load_ledger()
    if not ledger["tasks"]:
        print("Ledger empty: no tasks since the last full run.")
        return
    for t in ledger["tasks"]:
        print(f"{t['date']}  {t['size']:<6}  {t['points']}  {t['summary']}")
    total = sum(t["points"] for t in ledger["tasks"])
    print(f"\nTotal: {total} point(s) -> level: {level_for(total)}")


def reset() -> None:
    ledger = load_ledger()
    ledger["tasks"] = []
    ledger["last_full_run"] = dt.datetime.now().isoformat(timespec="seconds")
    save_ledger(ledger)
    print("Ledger reset after a passing full run.")


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = parser.add_subparsers(dest="command", required=True)
    p_measure = sub.add_parser("measure")
    p_measure.add_argument("--base", default=None)
    p_add = sub.add_parser("add")
    p_add.add_argument("size", choices=POINTS)
    p_add.add_argument("summary")
    p_add.add_argument("-m", "--modules", nargs="*", default=[])
    sub.add_parser("status")
    sub.add_parser("reset")
    args = parser.parse_args()

    if args.command == "measure":
        measure(args.base)
    elif args.command == "add":
        add(args.size, args.summary, args.modules)
    elif args.command == "status":
        status()
    else:
        reset()
    return 0


if __name__ == "__main__":
    sys.exit(main())
