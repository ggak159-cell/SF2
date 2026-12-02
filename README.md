# SF2 Combat Hub

**SF2 Combat Hub** is an advanced Android application and reverse-engineering workspace built for analyzing, inspecting, and interacting with Shadow Fight 2 (SF2) internals, Il2Cpp metadata classes, combat mechanics, and disassemblies.

## Features

- **Il2Cpp Class Inspector**: Browse and inspect classes, methods, fields, and structures dumped from SF2 binaries.
- **Combat Arena & Verification**: Interactive combat simulation and verification tools powered by analysis scripts and disassemblies.
- **Reverse Engineering Evidence**: Structured logs, class analysis, method candidates, and combat handler reports.
- **Modern Jetpack Compose UI**: Material 3 design system with dynamic themes, responsive layouts, and smooth navigation.

## Workspace Structure

- `SF2-ReverseEngineering/`: Contains dump outputs, Ghidra projects, analysis scripts (`verify-combat.py`, `disassemble-combat.py`), evidence logs, and JADX output.
- `app/`: Android application source code (Kotlin, Jetpack Compose, MVVM architecture).

## Getting Started

1. Open the project in Android Studio (Giraffe or newer).
2. Sync Gradle dependencies (`build.gradle.kts`, `libs.versions.toml`).
3. Build and run the app on an Android device or emulator.
