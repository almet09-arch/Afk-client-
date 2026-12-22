# WESI AFK CLIENT — ROADMAP

## Phase 1 — project foundation
- [x] Reserve the dedicated `Afk-client-` repository for this project.
- [x] Document scope and server-compatibility boundaries.
- [ ] Add a reproducible Fabric/Gradle build for Minecraft 1.21.11.
- [ ] Add CI build and test workflow.

## Phase 2 — reliable session tracking
- [ ] Detect client join, disconnect, and world/server transitions.
- [ ] Track elapsed session time using a monotonic clock.
- [ ] Persist session records safely and recover from malformed files.
- [ ] Add unit tests for duration calculations and persistence.

## Phase 3 — in-game HUD
- [ ] Show actual session duration, FPS, ping, coordinates, and connection state.
- [ ] Add a settings screen and keyboard shortcut.
- [ ] Support movable/enabled HUD elements and persistent layout.
- [ ] Add German and English translations.

## Phase 4 — statistics and polish
- [ ] Session history, total time, longest session, and averages.
- [ ] Export statistics.
- [ ] Accessibility, performance, and long-session testing.
- [ ] Verify Windows and macOS installation instructions.

## Non-goals
- No artificial movement, input, packet manipulation, keep-alive tricks, anti-AFK evasion, anti-cheat bypass, or other methods to mislead a server about player activity.
- No claims of compatibility or completion without a successful build and runtime test.
