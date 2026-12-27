# APKUpdater Dhizuku 3.15.5 (source update)

Unofficial Dhizuku port of [DmitryN71 APKUpdater 3.15.5 (207)](https://github.com/DmitryN71/apkupdater/releases/tag/v3.15.5-207). This review branch leaves the published 3.15.3 release unchanged. Android application ID `com.apkupdater.dhizuku`, versionCode 207, versionName 3.15.5-dhizuku1.

## Reproduce the source

```sh
git clone --branch v3.15.5-207 --depth 1 https://github.com/DmitryN71/apkupdater.git apkupdater-dhizuku
cd apkupdater-dhizuku
git rev-parse HEAD # f014838273ba9657c903bf2ccb41493ec6dfc478
git apply --check ../APKUpdater-3.15.5-Dhizuku.patch
git apply ../APKUpdater-3.15.5-Dhizuku.patch
./gradlew :app:assembleDebug :app:testDebugUnitTest
```

Use JDK 21 and Android SDK platform 35 / build tools 34.0.0. The patch preserves the original port's separate app ID and explicitly authorized Dhizuku installation support; it also retains the required upstream CA resource. The patch was applied successfully against the exact upstream tag and 73 XML files parsed correctly. The debug build succeeded with Gradle 8.7, JDK 21 and Android SDK 35. All 34 unit tests passed (0 failures, 0 skipped). The debug APK manifest and v2 signature were verified; device installation and live updater behavior remain untested. This is not a release signed with the previous key. The original signing key is required for in-place upgrades. Do not substitute a new signer and label the resulting package an in-place update.

Upstream GPL-3.0 license is included with the reconstructed source. No signing keys or credentials are included.

## Debug test build verification

- APK SHA-256: `53a0b6d25f12c73f92b8fc15d963ad563185713dc7f43462d6251dcd216f81af`
- Old release signer SHA-256: `71929c38c8af0247e2a5d6b181d3efe2511651400e5ff15810d55f0f2b4cd0a2`
- Debug signer SHA-256: `6ae2587c916cfa59f56832e6d26906ec6867ab0d36e1b2fa8d40c12228059f29`

The debug APK cannot update the previous signed APK in-place. Preserve existing app data and obtain the original signing key before releasing an upgrade.
