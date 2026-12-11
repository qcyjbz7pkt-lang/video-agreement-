# Video Agreement (Fabric 1.21.11)

A small **client-side** Fabric mod that shows a consent screen when the client joins a singleplayer world or multiplayer/LAN world.

## Behaviour

- Shows the agreement the first time you join each world/server on this Minecraft client.
- **AGREE** saves acceptance locally in `.minecraft/config/video-agreement.properties` and lets you play.
- **DECLINE** disconnects you to the title screen.
- Escape cannot dismiss the agreement.
- Each LAN participant must install the mod on their own Minecraft client. A client-side mod cannot display a screen on a player who has not installed it.

The saved choice is local to the computer and is keyed by the singleplayer world's name or the multiplayer server address. If you rename a singleplayer world, it may ask again.

## Build

Requirements: Java 21 and Gradle 8.12 or newer.

From this folder, run:

```bash
gradle build
```

The compiled mod will be at:

```text
build/libs/video-agreement-1.0.0.jar
```

## Install

1. Install Fabric Loader for Minecraft Java 1.21.11.
2. Install Fabric API for Minecraft 1.21.11.
3. Copy `video-agreement-1.0.0.jar` into your `.minecraft/mods` folder.
4. Launch the Fabric 1.21.11 profile.
5. For LAN, every player who needs to see the prompt must install the mod.

## Customising the wording

Edit the text in `AgreementScreen.java`, then rebuild with `gradle build`.

This is a participation prompt, not a substitute for explaining the recording to players or following the rules that apply to your video and server.
