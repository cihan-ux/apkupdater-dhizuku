# APKUpdater external installer preview

Base source: rumboalla/apkupdater 0.0.604-ci, commit
69b6fcdf52a7735ae17101efe1a0cd26222fb276.

This preview preserves the multi-source scan and adds an opt-in Settings > Options
external installer handoff for a single HTTPS APK update of an already installed
package. It asks Android to display its normal app chooser. If an installed
installer supports Dhizuku, the device owner may choose that installer, subject
to the actual Android/ROM behavior. This is NOT native Dhizuku API integration
and is not a way to circumvent Android installation policy.

The candidate must match the installed package, have a higher version code, and
have matching current signing certificates. Android still enforces installation
security. Certificate rotation, new apps, APKMirror browser-only downloads and
bundled/split APKs are not supported by this handoff. Use the original normal
installation flow for those cases. Install All is disabled while this handoff
mode is enabled; batch scan is unchanged. No install-success status is inferred
from opening the chooser. Downloaded APKs use a narrowly scoped FileProvider
and old cache files are reclaimed on subsequent use.

App ID: com.apkupdater.external; separate from upstream and previous port.
The root installation option is upstream behavior; this change never uses it.
No changes to device-owner provisioning, hidden APIs, package installer identity
or Android security enforcement.

## Build/test status

Source validation only. Android SDK 36 and Gradle 9.4.0 are required by the base.
The network error during Gradle wrapper provisioning prevented even Gradle
startup; this archive is NOT a tested or signed APK.

On a normal Android Studio installation, use the Gradle wrapper and SDK 36.
Review the diff, build a debug APK, and test on a non-production device:
- settings switch defaults off; enabling it disables the root setting;
- existing valid signed single APK update opens the Android chooser;
- wrong package, downgrade, different signature, invalid APK and download
  errors do not open a chooser;
- cancel the chooser, refresh list, and confirm no success was reported;
- use actual Dhizuku-compatible installer only if it appears in the chooser;
- test Android 10 EMUI and normal session installs independently.

The upstream push-triggered release workflow has been replaced with a manual
debug-build workflow. It grants read-only repository permission, executes unit
tests, and creates a workflow artifact, not a public release. No signing key or
secret is needed for this preview workflow. It has not been executed here.

CI branch: external-preview-ci. Debug builds are triggered by pushes to this branch only. Non-build store screenshots are omitted from this branch. No release is published.
