# SPDX-License-Identifier: GPL-3.0-or-later
# Points the current shell at the JDK and the Android SDK in .tools/, so that ./gradlew and sdkmanager use them.
# Usage: source scripts/dev-env.sh   (from bash or zsh; running it as a program would change nothing)

# BASH_SOURCE is bash's path to this file; %x is zsh's.
_acordes_script=${BASH_SOURCE[0]:-${(%):-%x}}
_acordes_root=$(cd "$(dirname "$_acordes_script")/.." && pwd)

export JAVA_HOME="$_acordes_root/.tools/jdk"
export ANDROID_HOME="$_acordes_root/.tools/android-sdk"

# platform-tools is left out so that the system's adb keeps being the one in use.
for _acordes_dir in "$ANDROID_HOME/cmdline-tools/latest/bin" "$JAVA_HOME/bin"; do
    case ":$PATH:" in
        *":$_acordes_dir:"*) ;;
        *) PATH="$_acordes_dir:$PATH" ;;
    esac
done
export PATH

if [ ! -x "$JAVA_HOME/bin/java" ]; then
    echo "warning: the JDK is not installed; run scripts/install-dev-environment.sh" >&2
fi

unset _acordes_script _acordes_root _acordes_dir
