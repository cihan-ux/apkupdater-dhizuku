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

Use JDK 21 and Android SDK platform 35 / build tools 34.0.0. The patch preserves the original port's separate app ID and explicitly authorized Dhizuku installation support; it also retains the required upstream CA resource. The patch was applied successfully against the exact upstream tag and 73 XML files parsed correctly. This source update is not yet a tested, signed Android release. The original signing key is required for in-place upgrades. Do not substitute a new signer and label the resulting package an in-place update.

Upstream GPL-3.0 license is included with the reconstructed source. No signing keys or credentials are included.
