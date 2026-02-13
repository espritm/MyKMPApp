# MyKMPApp — Momentum Protocol (MVP)

A Kotlin Multiplatform (KMP) sample project exploring a minimal, fast-to-iterate game: a hybrid Infinite Runner + Idle energy loop, built with shared business logic and native UIs per platform (Android, iOS, WearOS, WatchOS).

---

## Overview
- **Game pitch**: Alternate between an Infinite Runner (skill) and an Idle energy system (progression). Use energy to start runs, earn score from distance, improve idle/runner, repeat.
- **Platforms**: Android, iOS, WearOS, watchOS.
- **Tech**: Shared logic in KMP (module `shared`), native UIs for each platform.
- **Status**: MVP in progress. See GDD for tuning and design details.

### Game design at a glance
- **Core loop**: Idle → Generate energy → Start run → Earn score → Buy upgrades → Repeat.
- **Runner**: Jump/Slide to avoid holes, low tunnels, and platform gaps; procedural patterns with progressive difficulty.
- **Idle**: Tap/long-tap/combos to gain energy; quick, satisfying sessions (15–20s). First upgrade < 5 minutes.
- **Score**: distance * levelMultiplier; local top 5 only, no online telemetry.
- **Persistence**: local-only, JSON via shared module; resettable in Settings.
- **Inputs (WearOS/watchOS)**: Tap → Jump, Double Tap → Slide, Swipe Up → Jump, Swipe Down → Slide.

See the full design in `GDD.md` (parameters, screens, persistence, tuning targets).

---

## Architecture (KMP-first)
- **Modules**
  - `shared`: common business logic and data (Kotlin).
  - `androidApp`: Android app (native UI).
  - `androidWearApp`: WearOS app (native UI).
  - `iosApp`: iOS app (native UI).
  - `iosWatchApp`: watchOS app (native UI).
- **Shared domain (in `shared`)**
  - Engines: `GameEngine`, `IdleEngine`.
  - Systems: `EnergySystem`, `ProgressionSystem`.
  - Cross-cutting: `Rng`, `Clock`, `Storage` (injectable for tests), DTOs and serialization.
- **UI strategy**
  - MVVM per platform; ViewModel talks to shared domain.
  - Pixel-perfect UIs, platform-idiomatic controls.

---

## General guidelines
- **Language & style**
  - Comments: always in English.
  - Favor Kotlin for shared logic and Android. Keep Swift/SwiftUI minimal and idiomatic for iOS/watchOS.
- **Principles**
  - Respect SOLID, KISS, DRY, and DDD boundaries (Entities/Aggregates/Use Cases where relevant).
  - MVVM for presentation; no business logic in Views.
- **Dependencies**
  - Prefer standard libraries and official Google/JetBrains APIs.
  - Keep external libraries to a minimum. Acceptable core set: Kotlin stdlib, kotlinx.coroutines, kotlinx.serialization, Ktor (only if strictly needed).
- **Architecture & quality**
  - Deterministic tests: inject `Clock` and `Rng` in shared code.
  - Error handling explicit and minimal; avoid global state and hidden singletons.
  - No magic numbers in UI: use constants/design tokens; strive for pixel-perfect layouts.
  - Keep platform code thin; business rules live in `shared`.

---

## Getting started
### Prerequisites
- Android Studio (latest stable), Gradle wrapper.
- Xcode (latest stable) for iOS/watchOS.

### Run (quick)
- Android app: use Android Studio to Run `androidApp` on a device/emulator.
- WearOS app: Run `androidWearApp` on a Wear emulator.
- iOS app: open `iosApp/iosApp.xcodeproj` and Run a simulator.
- watchOS app: open `iosWatchApp/iosWatchApp.xcodeproj` and Run a watch simulator.

### Optional CLI (when configured locally)
```sh
# Build Android apps
./gradlew :androidApp:assembleDebug
./gradlew :androidWearApp:assembleDebug
```

---

## Persistence & data
- Local-only storage (phone/watch), JSON via the shared module.
- Data: energy, upgrades, top 5 scores, schemaVersion.
- Reset from Settings clears all local data.

---

## Scope & constraints (MVP)
- **In**: Runner (Jump/Slide), procedural basics, Idle (tap/long tap/combos), energy economy, local records, Settings (Reset).
- **Out (for now)**: online services, cosmetics, complex shop, telemetry, leaderboards.

---

## Why this repo? (personal study)
This repository is a personal study to evaluate Kotlin Multiplatform (KMP) against MAUI, fully native stacks, and Unity for a small but non-trivial app. The goal is to compare:
- Development speed and iteration time.
- UX fidelity and “pixel perfection”.
- Code reuse across platforms.
- Build/setup complexity.
- Runtime performance and determinism.

No production telemetry is collected. Store pages will provide the only external-facing information.

---

## Roadmap
- See GitHub Issues for the step-by-step tickets (README/architecture, shared engines/systems, UIs, persistence, tests, tuning).
