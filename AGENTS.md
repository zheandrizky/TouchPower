# AGENTS.md - TouchPower

## 1. Project Overview

TouchPower is a native Android application designed to provide an alternative way to access the Android Power Menu when the physical power button is damaged or unavailable.

The primary interaction method is Android Quick Settings Tile.

The application must prioritize:

- Reliability
- Privacy and security
- Simplicity
- Low resource consumption
- Maintainability
- Android compatibility

## 2. Technology Stack

- Language: Kotlin
- Platform: Native Android
- IDE: Visual Studio Code
- Build System: Gradle
- Build Scripts: Kotlin DSL
- Android Gradle Plugin: 9.4.1
- Gradle: 9.9.4
- Compile SDK: 34
- Target SDK: 34
- Minimum SDK: 26
- Application ID: `id.zheandrizky.touchpower`

Do not change these versions or the selected technology stack without a documented technical reason and explicit user approval.

## 3. Product Requirements

Primary features:

1. Main application interface.
2. Android Quick Settings Tile.
3. Accessibility Service integration.
4. Ability to request the native Android Power Menu.
5. Accessibility Service status indicator.
6. Clear instructions for enabling the required service.

The intended Power Menu action is:

`performGlobalAction(GLOBAL_ACTION_POWER_DIALOG)`

This action must be performed through `AccessibilityService`.

Quick Settings Tile and AccessibilityService have separate responsibilities. Design their interaction carefully and ensure communication between them follows Android platform requirements.

Do not assume that TileService can directly execute AccessibilityService global actions.

## 4. Important Product Decisions

- Do not implement floating buttons.
- Do not implement screen overlays.
- Do not use `SYSTEM_ALERT_WINDOW`.
- Quick Settings Tile is the primary interaction method.
- MainActivity is the application's management interface.
- Users must explicitly enable Accessibility Service.
- Do not attempt to power on a completely shut-down device.
- Do not promise that the application can wake a powered-off device.
- Do not silently change established product decisions.

## 5. Coding Standards

- Use native Kotlin.
- Prefer simple, readable, and maintainable code.
- Follow Android development conventions.
- Use meaningful class, method, and variable names.
- Avoid unnecessary abstractions.
- Avoid duplicated logic.
- Keep responsibilities separated.
- Handle lifecycle and service disconnection properly.
- Handle unavailable services and failure states gracefully.
- Avoid unnecessary external dependencies.
- Prefer supported Android APIs over workarounds.

## 6. Security and Privacy

TouchPower must prioritize user privacy.

- No analytics.
- No advertising.
- No tracking.
- No unnecessary network access.
- No backend.
- No database unless explicitly required and approved.
- No root access.
- No hidden APIs.
- No unnecessary permissions.
- Do not retrieve window content unless genuinely required.

AccessibilityService must only perform functionality directly related to the application's purpose.

Do not collect, store, or transmit sensitive user information.

Explain the purpose of every permission introduced into the project.

## 7. Dependency Rules

Before adding a dependency:

1. Explain why it is necessary.
2. Check whether the Android SDK already provides the required functionality.
3. Evaluate maintenance status and compatibility.
4. Prefer official Android APIs.
5. Ask for approval before introducing major dependencies.

Do not upgrade dependencies automatically.

Do not add libraries merely for convenience when a simple native implementation is sufficient.

## 8. Android Compatibility

Primary testing device:

- Device: realme 10
- Android: 14
- Target Environment: realme UI

Consider:

- Android background execution restrictions.
- AccessibilityService lifecycle.
- Quick Settings Tile behavior.
- Service availability and reconnection.
- Android permission requirements.
- Manufacturer-specific system modifications.

Do not assume behavior is identical across Android manufacturers.

When a feature depends on manufacturer-specific behavior, document the limitation and verify it on the target device whenever possible.

## 9. Development Workflow

Before modifying code:

1. Inspect the existing project structure.
2. Read `AGENTS.md`, `PRODUCT.md`, and `DESIGN.md`.
3. Read `GIT_WORKFLOW.md` when performing Git or GitHub operations.
4. Inspect related source files.
5. Understand the existing implementation.
6. Identify potential compatibility or security issues.
7. Explain the proposed changes before major implementation work.

After modifying code:

1. Explain every changed file.
2. Run the relevant Gradle build or tests.
3. Report build errors honestly.
4. Distinguish between build verification and actual device testing.
5. Do not claim functionality works without testing it.
6. Update documentation when architecture or product decisions change.

## 10. Agent Restrictions

- Do not rewrite the entire project unnecessarily.
- Do not delete existing working code without justification.
- Do not change the selected technology stack.
- Do not invent Android APIs.
- Do not assume permissions are granted.
- Do not silently change product requirements.
- Do not implement unrequested features.
- Do not proceed with major architectural changes without approval.
- Do not modify unrelated files.
- Do not hide build errors or warnings.
- Do not claim device-level behavior has been verified when only a build was performed.

## 11. Documentation References

Use the following documents as the project's source of truth:

- `PRODUCT.md`: Product vision, requirements, features, and limitations.
- `DESIGN.md`: UI/UX guidelines and visual direction.
- `GIT_WORKFLOW.md`: Git and GitHub naming and workflow conventions.
- `README.md`: Public project documentation and setup instructions.

If documentation conflicts with an explicit user decision, do not silently choose one. Explain the conflict and request clarification.

## 12. Current Development Stage

Current stage: Project foundation completed.

The initial project has successfully built using the Gradle Wrapper:

`.\gradlew.bat assembleDebug`

Next development milestone:

**Milestone 1: Main Application Interface**

Create a functional MainActivity with a clean, minimal, and understandable interface.

The initial dashboard should include:

- Application identity and introduction.
- Accessibility Service status.
- Clear instructions for enabling the required service.
- A button or action to open Accessibility Settings.
- Appropriate status and error handling.

Do not implement floating buttons.

Do not implement Quick Settings Tile or AccessibilityService functionality until the main application interface has been completed and tested.

Follow the milestone sequence and do not independently expand the project scope.