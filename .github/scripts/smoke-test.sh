#!/usr/bin/env bash
# SPDX-License-Identifier: GPL-3.0-or-later
# Installs the app on the connected device, launches it and checks that it is still running and drawing its screen.
# Usage: smoke-test.sh APK
set -euo pipefail

package=org.acordes.app

adb install -r "$1"
adb logcat -c
adb shell am start -W -n "$package/.MainActivity"
sleep 5

adb logcat -d -b crash
adb shell pidof "$package"
adb shell uiautomator dump /sdcard/window.xml
adb shell cat /sdcard/window.xml | grep -q "package=\"$package\""
adb exec-out screencap -p > smoke-test.png
