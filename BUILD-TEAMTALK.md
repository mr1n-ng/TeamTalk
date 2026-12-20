# Building TeamTalk

The theme handler lives in the app’s ui/theme directory. InterfaceStyle defines stable preference keys, palettes and type choices. StyleStore persists the selection separately from server and identity data. StyleBand draws the header and preview graphics locally. StyleControls defines action shapes and label treatments.

## Personal build

Based on [TS3 Mobile 1.5.0](https://github.com/monet4070/ts3-mobile/tree/ef651f83020da7477808f8fcb28aab10cbcc48bf) under Apache 2.0. See LICENSE, NOTICE and THIRD_PARTY_NOTICES.md. This unofficial fork changes the app ID, version label, launcher artwork, welcome text and update entry. The app cannot install upstream updates. The original protocol and voice implementations are retained.

The audio module packages libts3opus_jni.so and libc++_shared.so for all four architectures from the [matching release](https://github.com/monet4070/ts3-mobile/releases/tag/v1.5.0) under audio-opus/src/main/jniLibs. The upstream APK SHA-256 is d3790c438884912c4aa3ad522e9e38f2c4151471aa621d9a2426e73e6771e45d. Native source edits require restoring the upstream CMake configuration and removing the prebuilt libraries first.

## Building from a fresh clone

Use JDK 17, Android SDK 35 and Build Tools 35.0.0. Set JAVA_HOME and ANDROID_HOME and run the following from the repository root.

```sh
./gradlew :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. Use a separate emulator for development. A debug signing certificate cannot update the signed APK.

## Local updates

Keep the sibling PrivateTalk-signing directory private and backed up securely. It contains both the signing key and its password, separate from the app and your TeamSpeak identity. Anyone with both files can sign an update. Never send this directory with the APK.

For a release update, the maintainer must have the original key. Increment `versionCode` in `app/build.gradle.kts`, then run these commands from the repository root.

```sh
./gradlew :app:assembleRelease
bash sign-private.sh
```

This writes and verifies ../TeamTalk.apk. Install it over the previous PrivateTalk build to keep local data.
