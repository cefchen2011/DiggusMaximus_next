# Diggus Maximus Reborn

A fork of [Diggus Maximus](https://github.com/kyrptonaught/DiggusMaximus) with Minecraft **26.2** support — Fabric only.

---

This mod was developed to simplify the process of mining veins consisting of identical blocks. By holding down the **"excavate"** key (bound to `~` by default, configurable), while mining a block, all connected blocks of the same type will also be mined simultaneously, saving the player time compared to mining each block individually.

It must be installed on **both the client and the server**. When playing on a server, the server's configuration will take precedence over the client's.

## Features

- Multiple excavation shapes: Horizontal Layer / Layer / Hole / 1×2 / 1×2 Tunnel / 3×3 / 3×3 Tunnel
- Customizable block tags and IDs for excavation
- Blacklist / whitelist mode
- Auto pickup, tool durability / player exhaustion control
- Full Chinese localization via Mod Menu + Cloth Config

## Installation

### Requirements
- Minecraft **26.2** (Fabric Loader ≥ 0.19.3)
- **Fabric API** 0.156.0+26.2
- **Cloth Config** 26.2.155+
- Mod Menu 20.0.1+ (optional, provides in-game config screen)

### Steps
1. Place `diggus-maximus-<version>+mc26.2.jar` into the `mods/` folder.
2. Ensure Fabric API and Cloth Config are also present in `mods/`.
3. Launch the game — the mod loads automatically.

## Usage

- Hold `~` (default) while mining to excavate connected blocks.
- Press the cycle-shape key to switch excavation shapes.
- Edit `config/diggusmaximus.json` or use the Mod Menu config screen to adjust settings.

## Building

Requires **JDK 25**.

```bash
./gradlew build
```

Output: `build/libs/diggus-maximus-<version>+mc26.2.jar`

## Porting Notes

The original project uses Architectury (common + fabric + neoforge). This fork drops all non-Fabric platforms:

- Merged `common` + `fabric` source into a single pure Fabric project.
- Removed `@ExpectPlatform` (Architectury injection); implementation classes are called directly.
- Adapted to MC 26.2 API: `mc.screen` removed → `getConfigScreen(null)`; `setScreen` → `setScreenAndShow`.
- Full Chinese localization (`zh_cn.json`) covering all AutoConfig options, tooltips, shapes, and key bindings.

Built with Loom 1.17.19, Gradle 9.7, verified with `runServer`.

## License

MIT — retains original author's license. Original mod: [kyrptonaught/DiggusMaximus](https://github.com/kyrptonaught/DiggusMaximus) (MC ≤ 1.20.1) · [qyl27/DiggusMaximus](https://github.com/qyl27/DiggusMaximus) (MC 1.20.2–26.1).
