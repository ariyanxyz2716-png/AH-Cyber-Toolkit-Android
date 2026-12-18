# AH Cyber Toolkit — Release Notes

## v1.0.1 (versionCode 2) — 18 December 2026

- GitHub Actions: Android Build #6 (run 50320060109), commit `0a39480` — success
- APK: `app-debug.apk`, 11,814,867 bytes (~11.3 MB)
- SHA-256: `719394eb6d5cf62a91be27633dd875718150b0dcdf006d191e533ba204443912`
- Artifact: `AH-Cyber-Toolkit-debug-apk`, 11,347,018 bytes, SHA-256 `825988ec415e6315a0cc23a0d5854f1cdf6da2c6c7386aa882e1211cbc20ae26`
- Drive: `AH-Cyber-Toolkit-debug-v1.0.1.apk`
- Package: `com.ahsan.cybertoolkit`; minSdk 26 (Android 8.0+); targetSdk 35
- Permissions: INTERNET, ACCESS_NETWORK_STATE, ACCESS_WIFI_STATE only

### Fixed in 1.0.1

- Top navigation tabs now scroll horizontally — in v1.0 the tabs past the screen width were cut off on narrow phones (reported from the owner's v1.0 install)
- File Hash: coroutine now uses the screen's lifecycle scope instead of an unbound MainScope
- Log Analyzer: IPv4 addresses are now validated octet by octet (0–255); `999.999.999.999` no longer counts as an address

### Known limitations

- Debug APK (`debuggable=true`); not for distribution as a release build
- LAN Discovery may miss devices: Android without root cannot use ICMP, so reachability probes often get no reply
- Password strength is an educational estimate, not a guarantee
- URL Analyzer checks patterns only; it is not a phishing verdict
- Log Analyzer is a keyword counter, not a forensic tool
- Install and launch on a physical phone have not been tested by Muse

## v1.0 (versionCode 1) — 18 December 2026

- GitHub Actions: Android Build #4 (run 50315343861), commit `ad556ac` — success
- APK: `app-debug.apk`, 11,814,867 bytes (~11.3 MB)
- SHA-256: `e6e64ffb8915aae98a4c321918bbd8e5485875e06d856da40b9b3ea9c455ae95`
- Drive: `AH-Cyber-Toolkit-debug.apk`
- Known issue: top navigation tabs could be cut off on narrow phones (fixed in 1.0.1)
