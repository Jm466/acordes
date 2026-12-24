#!/usr/bin/env bash
# SPDX-License-Identifier: GPL-3.0-or-later
# Builds the debug APK with the JDK in .tools/, installs it on the connected device and launches it.
# Usage: install-debug.sh
# With several devices connected, choose one with ANDROID_SERIAL=<serial from adb devices>.
set -euo pipefail

package=org.acordes.app
repo_root=$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)
apk="$repo_root/modules/app/build/outputs/apk/debug/app-debug.apk"
export JAVA_HOME="$repo_root/.tools/jdk"

if [ ! -x "$JAVA_HOME/bin/java" ]; then
    echo "error: the JDK is not installed; run scripts/install-dev-environment.sh" >&2
    exit 1
fi

# The system's adb is used, not the SDK's, so that both do not fight over the adb server.
if ! command -v adb > /dev/null; then
    echo "error: adb is not installed" >&2
    exit 1
fi

"$repo_root/gradlew" -p "$repo_root" :modules:app:assembleDebug
adb install -r "$apk"
adb shell am start -n "$package/.MainActivity"
