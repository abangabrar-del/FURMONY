# FURMONY

Android app starter for FURMONY, built with Kotlin, Jetpack Compose, and Firebase. The repository intentionally contains no fictional character profiles or artwork: add only assets and identities supplied or explicitly approved by their owner.

## Current status

This is an Android Studio project scaffold on `com.furmony.app`. It includes a dark violet/lavender/champagne theme, Compose screens and navigation, email/password authentication, Google Credential Manager sign-in, Firebase Apple OAuth entry point, Firestore user-profile repository, FCM service hook, and starter-deny-by-default Firestore/Storage rules.

Firebase services are **not active or verified** until you add your own Firebase configuration, enable providers, publish appropriate rules, and test against your project. Chat/community data, notifications, voice/video calling, and production account-security flows are UI/integration placeholders. WebRTC requires a signaling service and TURN/STUN configuration and is not implemented here.

## Requirements

- Android Studio with Android SDK 36 installed
- JDK 17
- Gradle 8.13-compatible environment (Android Studio can import the project and provision Gradle)
- A Firebase project for backend testing

## Setup

1. Open this repository's root folder in Android Studio and allow Gradle sync.
2. Confirm `applicationId` and `namespace` in `app/build.gradle.kts` match the Android app registered in Firebase. The sample is `com.furmony.app`.
3. Register an Android app in Firebase Console, download its `google-services.json`, and put it at `app/google-services.json`. This file is deliberately gitignored; do not commit private project configuration.
4. In Firebase Authentication, enable Email/Password and Google. Configure OAuth consent/client IDs and add your debug/release SHA-1 and SHA-256 fingerprints. Replace `google_web_client_id` in `app/src/main/res/values/strings.xml` with the Web client ID from your OAuth configuration.
5. For Apple OAuth on Android, configure the Apple provider in Firebase with your Apple Service ID, Team ID, Key ID, private key, and Firebase callback URL. Apple Developer credentials are required.
6. Create Firestore and Storage only when needed. Review and deploy `firestore.rules` and `storage.rules`; current rules intentionally deny community/chat access.
7. Run the `app` configuration on an Android emulator or device. Test sign-in with configured providers before relying on any backend feature.

## Project layout

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/furmony/app/
│       │   ├── MainActivity.kt
│       │   ├── data/                 # Firebase repositories
│       │   ├── services/             # FCM integration hook
│       │   └── ui/                   # Auth, screens, reusable Compose components
│       └── res/values/strings.xml
├── build.gradle.kts
├── settings.gradle.kts
├── firestore.rules
└── storage.rules
```

## Components and screens

`AuthScreen`, `AppHeader`, `CharacterGallery`, `CommunityCard`, `UpdateCard`, `ProfileCard`, `ChatBubble`, and `LoadingScreen` are Compose UI building blocks in `app/src/main/java/com/furmony/app/ui/`. Tabs provide Home, Updates, Chat, Communities, and Settings entry points. Character category sections are empty until owner-approved assets are added.

## Assets

Place approved character art under `app/src/main/res/drawable/` (or a documented asset directory), use stable descriptive filenames, and preserve the names/categories provided by the owner: Kemono, Toony, Mix, and Saurus. No character data has been invented in this starter.

## Backend and release readiness

- **Authentication:** Email/password is implemented in the UI. Google and Apple require Firebase/OAuth setup and device testing.
- **Firestore/Storage:** a user-profile repository and restrictive starter rules are provided; rules must be extended and tested before community or messaging use.
- **FCM:** service callback is present; token persistence, notification channels, runtime permission UX, and delivery tests remain to be done.
- **Voice/video:** not implemented. Add WebRTC, authenticated signaling, TURN credentials, call permissions, and abuse/privacy controls before enabling.
- **Build:** this repository was scaffolded but has not been built in an Android SDK environment. Validate Gradle sync, emulator behavior, and release signing locally.

## Dependencies

The versions are pinned in `app/build.gradle.kts` and the root Gradle file. Keep Android Gradle Plugin, Kotlin, Compose compiler plugin, Firebase BoM, and Android SDK versions compatible when upgrading; use the official Android/Firebase compatibility guidance and re-run Gradle sync/tests.
