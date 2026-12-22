# Development

## Toolchain

- Minecraft 1.21.11
- Fabric Loader 0.18.1
- Fabric API 0.141.7+1.21.11
- Fabric Loom 1.14 line
- Java 21

These versions are pinned for a reproducible starting point and may be updated after a successful dependency-resolution/build check.

## Build

Install a Java 21 JDK and Gradle, then run:

```bash
gradle build
```

The distributable JAR is expected under `build/libs/` after a successful build.

## Current implementation

The initial client entry point passively detects when a local world or server session becomes active and measures elapsed time. It does not keep a player connected, synthesize movement, send packets, or bypass server AFK rules. Persistence, HUD rendering, settings, and statistics are still roadmap work.
