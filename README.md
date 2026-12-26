# APKUpdater 3.15.5 External Preview

Unofficial experimental patch for the ShizuStore-listed APKUpdater by DmitryN71, release v3.15.5-207, exact upstream commit f014838273ba9657c903bf2ccb41493ec6dfc478.
Upstream: https://github.com/DmitryN71/apkupdater/tree/f014838273ba9657c903bf2ccb41493ec6dfc478 (GPL-3.0). The patch follows GPL-3.0. This branch contains the changes and a reproducible CI build, not a rehosted upstream source tree.

The preview preserves the original update sources and offers an opt-in, user-confirmed Android APK chooser for a single direct APK update of an already-installed application. It checks package name, strictly higher version, and identical current signing certificates before handing an APK to Android. The normal Android installer and any independently installed compatible APK handler remain responsible for installation. This is NOT native Dhizuku integration, and it does not grant or escalate permissions. No silent installation is added. The existing upstream installer implementations are unmodified by this feature; unsupported links and split packages require switching the preview mode off. No success is assumed just because a chooser opens.

App id: com.apkupdater.external3155. Version 3.15.5-external.1. Settings > Installation > External installer (Harici yükleyici). Batch install disabled when enabled. Test only on a non-production device. APK uses a debug signature and is not an upgrade over the original release. Device-specific compatibility is unverified.

To build: check out the exact upstream commit, apply external.patch with git apply, build with Gradle 8.7, JDK 17, SDK 35, and run :app:testDebugUnitTest. GitHub Actions automates this on this branch. No release is published.
