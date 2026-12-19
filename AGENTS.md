# AGENTS.md

## Project purpose

This repository is a personal, single-player cheat-modification of Shattered Pixel Dungeon. The goal is to add optional conveniences and cheat features while keeping the original game structure recognizable and preserving normal gameplay when cheats are disabled.

Treat this as a mod of the existing game, not a rewrite. Do not assume a particular cheat feature is wanted unless it is explicitly requested.

## Repository structure

This is a multi-module Gradle project.

- `core/`: shared game logic and most gameplay code.
- `SPD-classes/`: shared classes used by the game modules.
- `android/`: Android application module.
- `desktop/`: desktop application module.
- `ios/`: iOS application module.
- `services/`: platform/service integrations.
- `docs/`: upstream developer documentation.

Most gameplay changes will belong in `core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/`. Before editing, inspect the relevant class and its callers rather than duplicating existing systems.

## Development principles

1. **Keep cheats opt-in.** A cheat should be explicitly enabled by the player, preferably through a clearly named setting or in-game UI. Do not silently alter ordinary gameplay.
2. **Prefer small, local changes.** Reuse existing actors, items, buffs, windows, settings, and scene/UI patterns where appropriate. Avoid broad refactors for an isolated feature.
3. **Preserve vanilla behavior.** When a cheat is disabled, existing game behavior should remain unchanged.
4. **Respect game lifecycle and state.** Account for level transitions, hero death/revival, save/load, challenges, and game resets when modifying persistent or run-specific state.
5. **Keep saves safe.** Make new persisted fields backward-compatible. Supply sensible defaults when loading older saves, and avoid changing serialized identifiers or formats unnecessarily.
6. **Avoid platform-specific gameplay logic.** Put shared gameplay behavior in `core/`; keep Android, desktop, and iOS code limited to platform-specific integration.
7. **Do not invent APIs.** Confirm available methods, fields, and conventions in the checked-out source before using them.

## Code conventions

- Follow the surrounding Java style and naming conventions.
- Keep changes focused and avoid unrelated formatting or cleanup.
- Use existing game mechanisms for localization, UI layout, sprites, audio, and persistence.
- Do not hard-code user-facing strings when the project has an established message/localization mechanism.
- Avoid adding dependencies unless the feature genuinely requires one.
- Add comments for non-obvious behavior, not for code that is self-explanatory.

## Build and verification

Use the Gradle wrapper from the repository root.

Common commands:

```bash
# Compile the desktop module
./gradlew desktop:debug

# Build the Android debug APK
./gradlew android:assembleDebug

# Run available tests
./gradlew test
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

The project uses Java 11 compatibility settings; the upstream setup documentation may specify a newer JDK for the actual build environment. Check `docs/quick-setup.md` and the Gradle configuration if the build fails due to a JDK or Android SDK mismatch.

After making changes:
- Run the narrowest relevant compile or test task.
- If shared gameplay code changes, compile at least the desktop module; also compile Android when practical.
- Report exactly which checks were run and whether they passed. Do not claim a build or test passed if it was not run.

## Licensing and attribution

This repository is derived from Shattered Pixel Dungeon. Preserve the existing license and copyright notices. The upstream project is GPL-3.0; keep `LICENSE.txt` and relevant attribution intact. Any distribution of modified versions must comply with the applicable license terms and the upstream project's branding/storefront guidance.

## Working workflow

1. Inspect the relevant implementation and nearby patterns.
2. Identify whether the change affects run state, saved state, UI, localization, or platform code.
3. Implement the smallest coherent change.
4. Review the diff for unintended upstream changes.
5. Run the relevant Gradle checks and summarize the result.
