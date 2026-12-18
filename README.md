# AH Cyber Toolkit — Android Native v1.0.1

> Current release: **v1.0.1** (versionCode 2) — built by GitHub Actions (Android Build #6, 18 Dec 2026). Debug APK, 11,814,867 bytes, SHA-256 `719394eb6d5cf62a91be27633dd875718150b0dcdf006d191e533ba204443912`. Requires Android 8.0+ (minSdk 26).
> Fixed in 1.0.1: top navigation tabs now scroll horizontally (in v1.0 some tabs were cut off on narrow phones); File Hash coroutine scope fix; Log Analyzer now validates IPv4 octets (0–255). See [RELEASE-NOTES.md](RELEASE-NOTES.md).
> Note: install/launch on a physical phone has not been tested by Muse. v1.0 was installed on the owner's phone; the top-nav issue above was reported from that install.

Kotlin + Jetpack Compose starter project. Built for phone-only editing/building with Code on the Go (CoGo).

## Modules included
- Dashboard
- Password strength estimate (local calculation)
- URL pattern analyzer (offline; does not visit target)
- SHA-256 and SHA-512 file hashing (Android document picker; streaming)
- DNS lookup
- HTTPS response-header check (HEAD request; HTTPS only)
- LAN discovery (private IPv4 /24 reachability checks)
- Limited TCP port check (only RFC1918 private IPv4 targets; fixed small port list)
- Pasted-log keyword analysis

## Build on Android phone
1. Install Code on the Go from https://appdevforall.org/code-on-the-go/
2. Complete its setup and install the required build tools when prompted. The project uses AGP 8.13.2, Kotlin 2.3.21, JDK 17 bytecode target, compileSdk 36.
3. Extract this ZIP into a folder accessible to CoGo.
4. In CoGo, open the extracted `AH-Cyber-Toolkit-Android` project folder.
5. Allow Gradle sync and dependency downloads. First build requires internet and several GB of free storage may be needed by the IDE/toolchain.
6. Choose the `app` configuration and run/build the debug APK (typically Build > Assemble/Run or the toolbar Run action).
7. Find the output under `app/build/outputs/apk/debug/app-debug.apk`. Tap it to install, allowing installation from CoGo when Android asks.

## Important notes
- This is a source project, not a prebuilt APK.
- The exact menus may differ slightly by CoGo release.
- The project is a starter implementation; build compatibility depends on CoGo's installed SDK/build tools and dependency availability.
- Some Android devices restrict local network discovery. The LAN scan may return only a subset because Android and Wi-Fi routers can block reachability probes.
- The app does not request location, root, accessibility, VPN, or broad storage permissions.
- Website header check performs a HEAD request only. It is not a vulnerability scanner.
- Port check is restricted in code to RFC1918 private IPv4 addresses and a small fixed port list. Use only on your own network/lab.
- Debug APK is for testing. For distribution, create and safely back up your own release signing key.
