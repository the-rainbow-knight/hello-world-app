#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
export ANDROID_HOME="$HOME/android-sdk"
"$HOME/gradle/gradle-8.7/bin/gradle" assembleDebug
echo
echo "APK : app/build/outputs/apk/debug/app-debug.apk"
