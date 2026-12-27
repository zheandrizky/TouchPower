
# PRODUCT.md - TouchPower

## Product Vision

TouchPower is an Android utility application that provides
an alternative way to access the native Android Power Menu
without relying on the physical power button.

## Problem

The physical power button on a smartphone can become damaged
or difficult to use.

Users need an alternative way to access system power options.

## Target User

Android users who need an alternative power menu shortcut.

## Primary User Experience

1. User opens TouchPower.
2. User sees the application dashboard.
3. User checks Accessibility Service status.
4. User enables the service through Android Settings.
5. User adds TouchPower to Quick Settings.
6. User taps the TouchPower tile.
7. Android displays its native Power Menu.

## Core Features

### Main Dashboard
- Application identity.
- Service activation status.
- Instructions for enabling Accessibility.
- Quick Settings setup instructions.

### Quick Settings Tile
- Dedicated TouchPower tile.
- Clear label and icon.
- Native Android Quick Settings integration.

### Accessibility Integration
- Explicit user activation.
- Native Android Power Menu action.
- Graceful handling when the service is unavailable.

## Non-Goals

TouchPower is NOT intended to:

- Replace Android's entire power management system.
- Force shutdown or restart without system authorization.
- Power on a completely shut-down phone.
- Replace hardware buttons for every function.
- Run unnecessary background processes.

## Privacy

The application should work locally without requiring
an account, backend, analytics, or tracking.
