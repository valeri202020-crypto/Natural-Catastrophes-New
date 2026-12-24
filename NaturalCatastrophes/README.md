# Natural Catastrophes

Minecraft **26.3** · **Fabric** · Java **25**

This is the first project milestone: a modular Fabric project with a server-side earthquake event manager and commands.

## Included in this starter

- `/catastrophe earthquake` — starts a moderate, 10-second earthquake event.
- `/catastrophe earthquake strong` — starts a stronger, 15-second event.
- `/catastrophe stop` — stops the active earthquake.
- `/catastrophe status` — reports the current event state.
- Warning, impact, and end messages.
- Periodic atmospheric particle effects around online players.

The initial earthquake is intentionally **visual-only**: it does not damage or modify world terrain. Camera shake, custom particles, audio, configurable settings, and other disasters are planned follow-up milestones.

## Requirements

- Minecraft Java Edition 26.3
- JDK 25
- Fabric Loader 0.19.5 or newer
- Fabric API 0.166.2+26.3
- IntelliJ IDEA Community Edition (recommended)

The project uses Fabric Loom 1.18.2 and Gradle 9.7.1.

## Open and build on Windows 10

1. Extract this ZIP to a normal folder such as `C:\MinecraftMods\NaturalCatastrophes` (avoid OneDrive-synced folders).
2. Open IntelliJ IDEA and choose **Open**, then select the extracted `NaturalCatastrophes` folder.
3. Set the Gradle JVM and Project SDK to JDK 25.
4. Let IntelliJ import/sync the Gradle project and download dependencies.
5. Run the Gradle task `build`.
6. The mod JAR will be created in `build\libs\`.

To launch a development client, run the Gradle task `runClient` if it is available after Loom sync.

## Commands

Run these commands in a world with cheats enabled or as an operator on a server:

```text
/catastrophe earthquake
/catastrophe earthquake strong
/catastrophe status
/catastrophe stop
```

## Compatibility note

This starter is a generated source project, not a precompiled or runtime-tested JAR. The 26.3 toolchain values are based on Fabric's current 26.3 guidance and reference project. A successful Gradle sync/build on your machine is the next verification step; if Gradle reports an API or dependency error, share the full error text and the relevant files can be adjusted.
