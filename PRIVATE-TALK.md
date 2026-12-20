# PrivateTalk for Android 8 and newer

Copy only PrivateTalk-Themes.apk to the phone and open it. If prompted, allow that file manager to install apps from this source, then turn the permission off again after installation.

1. Enter your TeamSpeak 3 hostname or IP, voice port (usually 9987), nickname and any server password. Tap **Connect**. A local network address requires a route to your home network, such as home Wi-Fi or a VPN.
2. Double-tap a channel or use **Join**. Use the channel password if prompted.
3. Choose **Hold**, grant microphone access and hold **Push to talk** to speak. Release to listen. Use **Off** for listen-only mode.
4. Open **Chat** for the current channel. For a direct message, use the arrow beside a user and choose **Send private message**.
5. Bookmark the server for later. Tap **Disconnect** when finished.

A new installation creates a separate TeamSpeak identity. Your desktop server groups may need to be assigned to that identity. Back up the phone identity before clearing data or uninstalling.

## Interface themes

Open **More options → Settings → Appearance → Interface theme**. Tap a preview to apply it and save it on this device. Each style starts in its recommended mode. You can then change Light, Dark or System independently. If you have an older saved header picture, choose **Theme color** in the header background options to see the plain console.

The designs adapt the [Interfaces catalog](https://interfaces.apps.jbl2024.com/styles.html) to the same Android controls. The channels, participants and chat tabs stay in the same order. LCARS uses a horizontal rail on phones. The Antonio display typeface is bundled under the SIL Open Font License.

| Collection | First style | Second style |
| --- | --- | --- |
| Futures That Never Happened | LCARS | Cyberpunk |
| Foundations | Swiss Style | Newspaper Editorial |
| Systems of Order | Braun Functionalism | Instrumentation |
| Forgotten Computers | Terminal UI | Windows 95 |
| Against the Grid | Constructivism | Punk Zine |
| The Printed Interface | Luxury Editorial | Technical Manual |
| Contemporary Digital | Bento UI | Dark Industrial |
| Original Studies | Quiet Computing | Mechanical Digitalism |

The theme handler lives in the app’s ui/theme directory. InterfaceStyle defines stable preference keys, palettes and type choices. StyleStore persists the selection separately from server and identity data. StyleBand draws the header and preview graphics locally. StyleControls defines action shapes and label treatments.

## Personal build

Based on [TS3 Mobile 1.5.0](https://github.com/monet4070/ts3-mobile/tree/ef651f83020da7477808f8fcb28aab10cbcc48bf) under Apache 2.0. See LICENSE, NOTICE and THIRD_PARTY_NOTICES.md. This unofficial fork changes the app ID, version label, launcher artwork, welcome text and update entry. The app cannot install upstream updates. The original protocol and voice implementations are retained.

The audio module packages libts3opus_jni.so and libc++_shared.so for all four architectures from the [matching release](https://github.com/monet4070/ts3-mobile/releases/tag/v1.5.0) under audio-opus/src/main/jniLibs. The upstream APK SHA-256 is d3790c438884912c4aa3ad522e9e38f2c4151471aa621d9a2426e73e6771e45d. Native source edits require restoring the upstream CMake configuration and removing the prebuilt libraries first.

## Local updates

Keep the sibling PrivateTalk-signing directory private and backed up securely. It contains both the signing key and its password, separate from the app and your TeamSpeak identity. Anyone with both files can sign an update. Never send this directory with the APK.

Use JDK 17, Android SDK 35 and Build Tools 35.0.0. Set JAVA_HOME and ANDROID_HOME, increment versionCode in app/build.gradle.kts for updates and run from this directory.

```sh
./gradlew :app:assembleRelease
bash sign-private.sh
```

This writes and verifies ../PrivateTalk-Themes.apk. Install it over the previous PrivateTalk build to keep local data.
