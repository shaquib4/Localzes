# Android modernization

Localze currently compiles and targets Android 11 (API 30). This initial maintenance change explicitly declares the launcher/deep-link component's exported status and marks notification PendingIntents immutable on API 23 and above, preserving the existing one-shot behavior and older device support. It also upgrades the local JUnit dependency from 4.12 to 4.13.2 to include the fix for CVE-2020-15250. It does **not** claim to target Android 16 yet.

## Synthetic view migration: first tranche

The nine onboarding, sign-in, registration and account/pager activities now use typed explicit Android view lookups rather than Kotlin Android Extensions. This removes 36 synthetic bindings while preserving layout IDs and existing activity behavior. The remaining activities and adapters still use the legacy plugin and need migration before it can be removed.

Run `python3 scripts/check_android_view_ids.py` as a static smoke check against the current XML layouts; this does not replace Kotlin compilation or Android UI tests.

## Next migration steps

1. Replace remaining Kotlin Android Extensions synthetic view access with explicit typed lookups or View Binding in activities and adapters. Remove deprecated plugin only after the migration compiles.
2. Upgrade the Gradle wrapper, Android Gradle plugin, Kotlin and JDK to versions compatible with compile SDK 36. Move dependencies to maintained artifacts on Google Maven or Maven Central, address the discontinued JCenter dependencies, and declare the app namespace in Gradle.
3. Replace deprecated shared-storage paths and permissions with MediaStore for public images and scoped storage/FileProvider for temporary shares. Migrate photo picking, image cropper, and camera permission handling.
4. Update notification libraries and request Android 13+ notification permission in the UI where appropriate. Verify all notification actions, deep links and explicit exported declarations against the merged manifest.
5. Replace discontinued Firebase Dynamic Links, then verify shopper/merchant authentication and shop-link navigation. Upgrade Firebase and payment SDKs with compatible integration tests; do not send live payments during tests.
6. Update compile and target SDK to API 36, test Android 15/16 edge-to-edge layout and Android 16 large-screen behavior, verify app startup, browse/search, cart, checkout, staff flows and QR/banner sharing against a sandbox backend.

Validate with `./gradlew testDebugUnitTest assembleDebug lintDebug` using the appropriate Android SDK/toolchain. Test supported legacy Android versions as well as Android 16 on an emulator or device. Keep each step independently reviewable.

Reference: [Android API level requirements](https://developer.android.com/google/play/requirements/target-sdk), [Android 12 behavior changes](https://developer.android.com/about/versions/12/behavior-changes-12), [JUnit advisory](https://github.com/junit-team/junit4/security/advisories/GHSA-269g-pwp5-87pp).
