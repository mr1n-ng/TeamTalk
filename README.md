# TeamTalk for Android

TeamTalk is an unofficial Android client for **TeamSpeak 3**. Connect directly to your server, join a voice channel, hold a button to talk, or send messages to the channel or another user. You can bookmark servers and switch between 16 interface themes.

**[Download TeamTalk.apk](https://github.com/mr1n-ng/TeamTalk/raw/refs/heads/main/downloads/TeamTalk.apk)** · [SHA-256 checksum](downloads/TeamTalk.apk.sha256) · [Build from source](BUILD-TEAMTALK.md)

Android 8.0 or newer · Version 1.5.0-teamtalk · Build 22 · Universal APK for ARM and x86 phones and emulators

## Screenshots

| LCARS | Appearance | Theme picker | Terminal UI |
|:---:|:---:|:---:|:---:|
| ![TeamTalk connection form with LCARS color bands](docs/teamtalk/lcars.png) | ![Appearance settings with Tap to change theme](docs/teamtalk/appearance.png) | ![Interface theme previews grouped by collection](docs/teamtalk/themes.png) | ![TeamTalk connection form in Terminal UI](docs/teamtalk/terminal.png) |

Captured on an Android 11 emulator using the signed APK. The example address is fictional.

## Install or update

1. Sign in to GitHub with an account that can access this private repository. Open the [APK download](https://github.com/mr1n-ng/TeamTalk/raw/refs/heads/main/downloads/TeamTalk.apk). If GitHub shows a file page, choose **Download raw file**.
2. Open **TeamTalk.apk** from Downloads. If Android asks, allow that browser or file manager to install unknown apps. You can turn the permission off again after installation.
3. Tap **Install** or **Update**. If you already have the signed PrivateTalk build, install over it to keep your identity, bookmarks and settings. The Android package name remains `local.mr1n.privatetalk` for this reason.

If Android reports a signing conflict, back up your TeamSpeak identity before removing an existing installation. A fresh installation creates a new identity that may need separate permissions on your server.

## Connect, talk and chat

1. Enter your **server address**, **voice port** (usually UDP 9987), **nickname** and any required **server password**. Tap **Connect**. A home-network address requires access to that network.
2. In **Channels**, double-tap the channel or select **Join**. A protected channel may have its own password.
3. Choose **Hold**, allow microphone access and hold **Push to talk** while speaking. Release to stop transmitting. Choose **Off** to listen only.
4. Open **Chat** to write to the channel. To message one person, open the arrow beside their name and select **Send private message**.
5. Tap **Disconnect** when finished.

## Change the theme

Open **More options → Appearance → Interface theme**. The button shows the current theme and **Tap to change theme**. Tap a preview to apply it immediately. TeamTalk remembers your selection on this device.

**LCARS** is the default. Its colored navigation rail runs horizontally to leave space for messages. Each theme has its own palette, typography and control styling. After picking a theme, you can choose **Light**, **Dark** or **System**. Select **Theme color** as the header background to remove a previously selected picture.

| Collection | Themes |
| --- | --- |
| Futures That Never Happened | LCARS · Cyberpunk |
| Foundations | Swiss Style · Newspaper Editorial |
| Systems of Order | Braun Functionalism · Instrumentation |
| Forgotten Computers | Terminal UI · Windows 95 |
| Against the Grid | Constructivism · Punk Zine |
| The Printed Interface | Luxury Editorial · Technical Manual |
| Contemporary Digital | Bento UI · Dark Industrial |
| Original Studies | Quiet Computing · Mechanical Digitalism |

## Privacy and verification

TeamTalk has not undergone an independent security audit. It makes no promise of end-to-end encryption. The private message option selects the recipient. Treat your server and its operators as part of the trust boundary.

The APK is signed. You can compare the downloaded file with the [published checksum](downloads/TeamTalk.apk.sha256) or verify the signer with Android SDK Build Tools.

```sh
apksigner verify --print-certs TeamTalk.apk
```

Expected signing certificate SHA-256 fingerprint for build 22

```text
8e22bfaf98d22f4a22e3b6b88dbc925ed5707f440958b80ee930244955387a5b
```

The signature identifies the build’s signer. It does not establish the confidentiality of calls or messages.

## Credits and license

TeamTalk is a personal fork of [monet4070/ts3-mobile](https://github.com/monet4070/ts3-mobile) based on [revision ef651f8](https://github.com/monet4070/ts3-mobile/tree/ef651f83020da7477808f8fcb28aab10cbcc48bf). Credit goes to the TS3 Mobile contributors for the Android client, TeamSpeak protocol integration, audio, messaging and identity handling. TeamTalk adds the theme picker and designs, changes the branding, and uses a separate package and signing key. The native voice libraries come from the [TS3 Mobile 1.5.0 release](https://github.com/monet4070/ts3-mobile/releases/tag/v1.5.0).

The interface designs draw on the [Interfaces collection](https://interfaces.apps.jbl2024.com/styles.html), including its [LCARS study](https://interfaces.apps.jbl2024.com/styles/lcars.html). The bundled [Antonio typeface](app/src/main/assets/licenses/antonio.txt) uses the SIL Open Font License.

[Apache License 2.0](LICENSE) · [Copyright notice](NOTICE) · [Third-party notices](THIRD_PARTY_NOTICES.md)

TeamTalk is an independent project. It is not affiliated with TeamSpeak Systems GmbH or the separate TeamTalk conferencing product.
