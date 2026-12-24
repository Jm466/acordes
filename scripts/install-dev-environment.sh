#!/usr/bin/env bash
# SPDX-License-Identifier: GPL-3.0-or-later
# Installs the JDK and the Android SDK that the build and the editor need into .tools/, inside the repository,
# and points the build and the editor at them in local.properties and .vscode/settings.json.
# Nothing is installed outside the repository.
# Usage: install-dev-environment.sh
# Running it again only installs what is missing or what changed version in this script.
set -euo pipefail
# Without it, a failed download or checksum inside $(download ...) would not stop the script.
shopt -s inherit_errexit

# Eclipse Temurin 21, the same distribution and version line as the CI
jdk_archive=OpenJDK21U-jdk_x64_linux_hotspot_21.0.13.1_2.tar.gz
jdk_url=https://github.com/adoptium/temurin21-binaries/releases/download/jdk-21.0.13.1%2B2/$jdk_archive
jdk_sha256=bb8a93f9ae6e7a693b2b721e85dbeff26ae1a77447985a8d7afcdd9c7cf6222e

# Command-line tools 22.0. From 23.0 on, sdkmanager no longer accepts the licenses that Gradle needs
# to download SDK packages, and its replacement downloads itself unpinned when it runs.
cmdline_tools_archive=commandlinetools-linux-15859902_latest.zip
cmdline_tools_url=https://dl.google.com/android/repository/$cmdline_tools_archive
cmdline_tools_sha256=4e4c464f145a7512b57d088ac6c278c03c9eea610886b35a5e0804e74eedf583

# The packages the build asks for. Gradle would download them too, but the editor needs them before any build.
sdk_packages=("platforms;android-37.1" "build-tools;36.0.0")

repo_root=$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)
tools_dir="$repo_root/.tools"
jdk_dir="$tools_dir/jdk"
sdk_dir="$tools_dir/android-sdk"
cmdline_tools_dir="$sdk_dir/cmdline-tools/latest"

if [ "$(uname -s)-$(uname -m)" != "Linux-x86_64" ]; then
    echo "error: only Linux x86_64 is supported" >&2
    exit 1
fi

for tool in curl tar unzip sha256sum; do
    if ! command -v "$tool" > /dev/null; then
        echo "error: $tool is not installed" >&2
        exit 1
    fi
done

# Each installed folder keeps the name of the archive it came from, so a new version in this script replaces it.
is_installed() {
    local dir=$1 archive=$2
    [ "$(cat "$dir/.archive" 2> /dev/null)" = "$archive" ]
}

# Downloads an archive into a temporary folder, checks its SHA-256 and prints its path.
download() {
    local url=$1 sha256=$2 file
    file="$download_dir/$(basename "$url")"
    curl -fsSL "$url" -o "$file"
    echo "$sha256  $file" | sha256sum -c --quiet - >&2
    echo "$file"
}

install_jdk() {
    local archive_file
    archive_file=$(download "$jdk_url" "$jdk_sha256")
    rm -rf "$jdk_dir"
    mkdir -p "$jdk_dir"
    tar -xzf "$archive_file" -C "$jdk_dir" --strip-components=1
    echo "$jdk_archive" > "$jdk_dir/.archive"
}

install_cmdline_tools() {
    local archive_file
    archive_file=$(download "$cmdline_tools_url" "$cmdline_tools_sha256")
    unzip -q "$archive_file" -d "$download_dir"
    rm -rf "$cmdline_tools_dir"
    mkdir -p "$(dirname "$cmdline_tools_dir")"
    mv "$download_dir/cmdline-tools" "$cmdline_tools_dir"
    echo "$cmdline_tools_archive" > "$cmdline_tools_dir/.archive"
}

download_dir=$(mktemp -d)
trap 'rm -rf "$download_dir"' EXIT

if is_installed "$jdk_dir" "$jdk_archive"; then
    echo "JDK already installed"
else
    echo "Installing the JDK into $jdk_dir"
    install_jdk
fi

if is_installed "$cmdline_tools_dir" "$cmdline_tools_archive"; then
    echo "Android command-line tools already installed"
else
    echo "Installing the Android command-line tools into $cmdline_tools_dir"
    install_cmdline_tools
fi

# sdkmanager runs on the JDK just installed, not on the system's.
export JAVA_HOME="$jdk_dir"
sdkmanager="$cmdline_tools_dir/bin/sdkmanager"
# yes is killed by SIGPIPE when sdkmanager stops reading, which pipefail would treat as a failure.
{ yes || true; } | "$sdkmanager" --sdk_root="$sdk_dir" --licenses > /dev/null
echo "Installing the SDK packages: ${sdk_packages[*]}"
"$sdkmanager" --sdk_root="$sdk_dir" "${sdk_packages[@]}"

local_properties="$repo_root/local.properties"
if [ -e "$local_properties" ]; then
    echo "local.properties already exists: check that it contains sdk.dir=$sdk_dir"
else
    echo "sdk.dir=$sdk_dir" > "$local_properties"
    echo "Created local.properties with sdk.dir=$sdk_dir"
fi

# The Kotlin extension for VSCodium needs the JDK as an absolute path, so this file is per developer and not versioned.
editor_settings="$repo_root/.vscode/settings.json"
editor_jdk_setting="\"intellij.jdkForSymbolResolution\": \"$jdk_dir\""
if [ -e "$editor_settings" ]; then
    echo ".vscode/settings.json already exists: check that it contains $editor_jdk_setting"
else
    mkdir -p "$(dirname "$editor_settings")"
    printf '{\n    %s\n}\n' "$editor_jdk_setting" > "$editor_settings"
    echo "Created .vscode/settings.json with the JDK for the Kotlin extension"
fi

echo "Done. To use ./gradlew in a terminal, run: source scripts/dev-env.sh"
