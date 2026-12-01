# AR Solver Architecture and Development Plan

## Repository state

The repository is a new public repository on the `main` branch with no existing source files. This is therefore a clean implementation rather than a refactor. All new code must be independently reviewable and modular.

## Product boundary

AR Solver is an application-manager for Android-supported profile isolation. It does not claim container, VM, sandbox, or clone technology unless a later implementation uses an explicitly supported Android platform facility. In particular, it must not:

- use restricted or deprecated internal APIs as core dependencies;
- silently provision DevicePolicyManager profiles;
- spoof hardware identity, telephony identity, hardware attestation, Play Integrity, or security-sensitive identifiers;
- redistribute proprietary Google APKs or system images;
- conceal root, bypass integrity checks, or circumvent security controls;
- present simulated instance or installation state as real state.

## Gradle modules

```text
app
core:common
core:database
core:security
core:storage
core:compatibility
virtualization:api
virtualization:managedprofile
virtualization:runtime
virtualization:process
virtualization:packageinstaller
virtualization:experimental
device:profiles
device:identifiers
device:display
device:locale
google-services:availability
google-services:fcm
google-services:diagnostics
```

The dependency direction is:

```text
app -> feature APIs and implementation facades
app -> core modules
app -> device modules
app -> Google service modules
virtualization:managedprofile -> virtualization:api
virtualization:runtime -> virtualization:api
virtualization:process -> virtualization:api
virtualization:packageinstaller -> virtualization:api
virtualization:experimental -> virtualization:api
```

The `app` module must not declare a direct dependency on `virtualization:experimental`. Feature code depends on interfaces and uses a composition root to select supported implementations.

## Public virtualization contract

`VirtualizationBackend` provides:

- `createInstance()`
- `installApplication()`
- `launchApplication()`
- `stopInstance()`
- `deleteInstance()`
- `getInstanceStatus()`
- `getInstalledApplications()`

The contract exposes success, unavailable, unsupported, denied, and diagnostic outcomes. It must not expose methods that return a success result merely because a callback was scheduled.

## Domain model

Room stores AR Solver-owned instance metadata:

- internal UUID;
- name;
- creation timestamp;
- platform profile status;
- installed package metadata;
- storage information when available;
- device profile metadata;
- last activity;
- persisted error and diagnostic information.

Database records are deleted atomically with successful instance cleanup. If OS cleanup or provisioning fails, the record and diagnostic state remain available for later recovery unless Android guarantees an operation does not create persistent state.

## Android-managed profile model

A managed profile is the only production virtualization direction in this baseline. It must use official `DevicePolicyManager` provisioning flows and require explicit user or device-owner action.

The implementation will:

1. verify launcher and enterprise device-policy support;
2. start a provisioning activity only on a valid supported configuration;
3. pass returned provisioning data through Android's result contract;
4. associate the created Android user/profile with AR Solver's UUID;
5. persist only diagnostics and metadata the app is authorized to read;
6. display provisioned profile availability rather than assuming success.

No silent profile creation or bypass is permitted.

## Android API limitations

| API level | General limitation or requirement |
|---|---|
| 26–27 | Legacy app and package APIs may differ; no assumptions about modern package visibility or notification permission APIs. |
| 28 | Android 9 restrictions around background execution and foreground services apply. |
| 29 | Scoped storage and `ACTION_OPEN_DOCUMENT` best practices affect APK and backup handling. |
| 30 | Package visibility and package querying require declarations and appropriate user intent flows. |
| 31 | Runtime notification permission starts in Android 13, while Android 12 behavior affects package visibility and pending intents. |
| 32 | Notification and package APIs continue to require runtime/declared handling. |
| 33 | Notification permission is required for AR Solver notifications; FCM behavior remains subject to Play services and OEM policies. |
| 34 | Foreground service type declarations and user-initiated app restrictions require review. |
| 35 | Edge-to-edge and background compatibility requirements apply. |
| 36 | Use target-36 compatibility APIs and verify device-policy, package, storage, notification, and background changes against official behavior. |

Managed profiles are not available on every device, carrier build, work profile configuration, or user mode. Android-emulated managed provisioning success can differ from a physical OEM implementation.

## Device profile boundary

The editor stores descriptive metadata only. It may store a user-selected name, manufacturer label, model label, brand label, Android version metadata, display preference, DPI preference, locale, timezone, and UUID.

It must clearly distinguish applied configuration from metadata-only values. AR Solver must not present a metadata value as an OS-spoofed property.

## Storage boundary

All storage paths are profile-aware. APK import paths and backup/restore directories use application-owned storage or authorized user-selected content URIs. Code must reject traversal segments and canonicalize paths before use. Cross-profile private app data must never be read or written.

## Package management

APK installation uses Android package install flows and explicit user authorization. Package discovery respects package visibility declarations and Android's package manager rules. Launches use authorized launch intents and report resolution failures honestly.

## Google services

Diagnostics use Google Play Services availability APIs where available, plus package metadata and declared Firebase configuration checks. Results must identify Store availability, Play services availability/version, connection status, Firebase configuration, and FCM support. They must never claim certification or claim that proprietary components are present when they are not.

## Notifications

AR Solver itself may use FCM after Firebase configuration and Play services requirements are verified. A notification channel, runtime permission flow, token refresh handling, secure token registration, tap navigation, and background handling are required. Guest applications do not inherit guaranteed push delivery.

## Optional root boundary

Root support is disabled by default and implemented behind `RootCapabilityProvider`. It requires explicit authorization, capability detection, supported operation allowlisting, audit logging, and rootless fallback. The feature will not implement concealment or security-control bypass.

## Staged implementation

### Phase 0 — complete

- inspect repository;
- establish architecture;
- identify module boundaries and unsupported platform areas.

### Phase 1 — application shell

- configure Gradle and version catalog;
- create all module shells;
- create a Compose application shell, Material 3 theme, navigation, dashboard, and placeholders backed by real navigation only;
- add baseline unit and instrumentation test structure.

### Phase 2

- Room entities, DAOs, migrations, database tests, instance repository, and lifecycle state.

### Phase 3

- managed-profile provisioning contract and implementation.

### Phase 4

- package discovery, PackageInstaller, launch, uninstall, and installation status.

### Phase 5

- profile-aware storage, backup/restore validation, and path traversal tests.

### Phase 6

- metadata-only device profile editor and applied-versus-metadata diagnostics.

### Phase 7

- official Google services diagnostics.

### Phase 8

- FCM registration and notification navigation.

### Phase 9

- optional root capability provider and audit logging.

### Phase 10

- compatibility matrix, tests, crash diagnostics, and supported-platform documentation.

### Phase 11

- signed and unsigned release pipeline and artifact generation.

## Verification policy

After each implementation phase:

1. run available tests;
2. run Gradle validation and relevant build tasks;
3. inspect failures and fix root causes;
4. report exact modified files and verified functionality;
5. wait for approval before starting the next major phase.

No test or build result will be claimed unless it has actually run.

## Recommended Phase 1 structure

```text
settings.gradle.kts
build.gradle.kts
gradle/libs.versions.toml
gradle.properties
app/
core/common/
core/database/
core/security/
core/storage/
core/compatibility/
virtualization/api/
virtualization/managedprofile/
virtualization/runtime/
virtualization/process/
virtualization/packageinstaller/
virtualization/experimental/
device/profiles/
device/identifiers/
device/display/
device/locale/
google-services/availability/
google-services/fcm/
google-services/diagnostics/
```

Phase 1 will introduce real app shell navigation and a dashboard whose counts come only from repository state. It will not claim real profiles, packages, or Google services status until corresponding implementations exist.

## Acceptance notes

A successful APK alone is insufficient. Profile lifecycle, package installation, storage isolation, FCM behavior, compatibility, and crash diagnostics must be verified on supported platforms and documented honestly.
