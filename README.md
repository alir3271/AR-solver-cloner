# AR Solver

AR Solver is a production-oriented Android application for managing Android-managed profiles and AR Solver-owned configuration. It uses supported Android APIs and provides honest diagnostics for virtualization and Google services capabilities.

## Current development status

Phase 0 — repository inspection and architecture: complete.

Implementation is intentionally staged by platform capability. Unsupported features are not presented as working functionality.

## Documentation

- [Architecture and implementation plan](docs/ARCHITECTURE.md)

## Development constraints

- Minimum SDK: API 26
- Target/compile SDK: API 36
- Java/Kotlin: Java 17
- UI: Jetpack Compose and Material 3
- Database: Room
- Build: Gradle Kotlin DSL

## Supported versus unsupported behavior

Managed-profile creation depends on device policy, manufacturer support, Android version, and an explicit user-controlled provisioning flow. AR Solver does not spoof hardware or security-sensitive identifiers. Guest notification support depends on each guest application's own services and execution environment.
