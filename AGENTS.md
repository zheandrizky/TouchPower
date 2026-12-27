
# AGENTS.md - TouchPower

## 1. Project Overview

TouchPower is a native Android application designed to provide
an alternative way to access the Android power menu when the
physical power button is damaged or unavailable.

The primary interaction method is Android Quick Settings Tile.

The application must prioritize reliability, privacy, simplicity,
low resource consumption, and compatibility with Android devices.

## 2. Technology Stack

- Language: Kotlin
- Platform: Native Android
- IDE: Visual Studio Code
- Build system: Gradle
- Build scripts: Kotlin DSL
- Android Gradle Plugin: 9.4.1
- Gradle: 9.9.4
- Compile SDK: 34
- Target SDK: 34
- Minimum SDK: 26
- Application ID: id.zheandrizky.touchpower

Do not change these versions without a documented technical reason
and explicit approval from the user.

## 3. Product Requirements

Primary features:

1. Main application interface.
2. Android Quick Settings Tile.
3. Accessibility Service integration.
4. Ability to request the native Android Power Menu.
5. Accessibility Service status indicator.
6. Clear instructions for enabling the required service.

The intended power menu action is:

performGlobalAction(GLOBAL_ACTION_POWER_DIALOG)

The action must be performed through AccessibilityService.

Quick Settings Tile and AccessibilityService have separate
responsibilities. Design their interaction carefully.

## 4. Important Product Decisions

- Do not implement floating buttons or screen overlays.
- Do not use SYSTEM_ALERT_WINDOW.
- Quick Settings Tile is the primary interaction method.
- MainActivity is the application's management interface.
- Users must explicitly enable Accessibility Service.
- Do not attempt to power on a completely shut-down device.
- Do not promise that the application can wake a powered-off device.

## 5. Coding Standards

- Use native Kotlin.
- Prefer simple and readable code.
- Follow Android development conventions.
- Use meaningful class, method, and variable names.
- Avoid unnecessary abstractions.
- Avoid duplicated logic.
- Keep responsibilities separated.
- Handle lifecycle and service disconnection properly.
- Avoid unnecessary external dependencies.

## 6. Security and Privacy

TouchPower must prioritize user privacy.

- No analytics.
- No advertising.
- No tracking.
- No unnecessary network access.
- No backend.
- No database unless explicitly required.
- No root access.
- No hidden APIs.
- No unnecessary permissions.
- Do not retrieve window content unless genuinely required.

Accessibility Service must only perform functionality
directly related to the application's purpose.

## 7. Dependency Rules

Before adding a dependency:

1. Explain why it is necessary.
2. Check whether Android SDK already provides the functionality.
3. Evaluate maintenance and compatibility.
4. Prefer official Android APIs.
5. Ask for approval before introducing major dependencies.

Do not upgrade dependencies automatically.

## 8. Android Compatibility

Primary testing device:

- Device: realme 10
- Android: 14
- Target environment: realme UI

Consider Android background execution restrictions,
Accessibility Service lifecycle, Quick Settings behavior,
and manufacturer-specific system modifications.

Do not assume behavior is identical across Android manufacturers.

## 9. Development Workflow

Before modifying code:

1. Inspect the existing project structure.
2. Read AGENTS.md, PRODUCT.md, and DESIGN.md.
3. Inspect related source files.
4. Understand existing implementation.
5. Explain the proposed changes.

After modifying code:

1. Explain every changed file.
2. Run the relevant Gradle build.
3. Report build errors honestly.
4. Do not claim functionality works without testing it.
5. Update documentation when architecture or product decisions change.

## 10. Agent Restrictions

- Do not rewrite the entire project unnecessarily.
- Do not delete existing working code without justification.
- Do not change the selected technology stack.
- Do not invent Android APIs.
- Do not assume permissions are granted.
- Do not silently change product requirements.
- Do not implement unrequested features.
- Do not proceed with major architectural changes without approval.

## 11. Current Development Stage

Current stage: Project foundation completed.

The initial project has successfully built using:

gradle assembleDebug

Next development milestone:

Create a functional MainActivity with a clean interface.

Do not implement floating buttons.

Quick Settings Tile implementation comes after the main application interface is completed and tested.
