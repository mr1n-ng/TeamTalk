#!/usr/bin/env bash
# Run from PrivateTalk after signing the APK.
set -euo pipefail
apk=${1:-../PrivateTalk-Themes.apk}
tools="${ANDROID_HOME:-$HOME/Android/Sdk}/build-tools/35.0.0"
"$tools/apksigner" verify --verbose --print-certs "$apk"
"$tools/zipalign" -P 16 -c 4 "$apk"
info=$("$tools/aapt" dump badging "$apk")
grep -F "package: name='local.mr1n.privatetalk'" <<< "$info"
grep -F "application-label:'PrivateTalk'" <<< "$info"
grep -F "sdkVersion:'26'" <<< "$info"
grep -F "name='android.permission.RECORD_AUDIO'" <<< "$info"
grep -F "name='android.permission.INTERNET'" <<< "$info"
if grep -E 'REQUEST_INSTALL_PACKAGES|application-debuggable' <<< "$info"; then exit 1; fi
python3 - "$apk" <<'PY'
from pathlib import Path
import sys, zipfile
with zipfile.ZipFile(sys.argv[1]) as apk:
    for abi in ('arm64-v8a', 'armeabi-v7a', 'x86', 'x86_64'):
        for lib in ('libc++_shared.so', 'libts3opus_jni.so'):
            binary = apk.read(f'lib/{abi}/{lib}')
            if binary != (Path('audio-opus/src/main/jniLibs') / abi / lib).read_bytes():
                sys.exit(f'Unexpected library contents for {abi}/{lib}')
print('All four audio builds match.')
PY
