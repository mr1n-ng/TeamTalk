#!/usr/bin/env bash
# Run from PrivateTalk after :app:assembleRelease.
set -euo pipefail
tools="${ANDROID_HOME:-$HOME/Android/Sdk}/build-tools/35.0.0"
key=../PrivateTalk-signing
"$tools/apksigner" sign --ks "$key/private.p12" --ks-pass "file:$key/password" \
    --ks-key-alias privatetalk --out ../PrivateTalk-Themes.apk app/build/outputs/apk/release/app-release-unsigned.apk
bash verify-private.sh ../PrivateTalk-Themes.apk
