# Diggus Maximus Reborn

A fork of [Diggus Maximus](https://github.com/kyrptonaught/DiggusMaximus) with Minecraft **26.2** support — Fabric only.

[Diggus Maximus](https://github.com/kyrptonaught/DiggusMaximus) 的复刻版，支持 Minecraft **26.2** —— 仅 Fabric。

---

This mod was developed to simplify the process of mining veins consisting of identical blocks. By holding down the **"excavate"** key (bound to `~` by default, configurable), while mining a block, all connected blocks of the same type will also be mined simultaneously, saving the player time compared to mining each block individually.

本模组用于简化挖掘由相同方块组成的矿脉/树群：按住**"挖掘"键**（默认 `~`，可配置）挖掘方块时，所有相连的同类方块会被同时挖掘，省去逐个挖掘的时间。

It must be installed on **both the client and the server**. When playing on a server, the server's configuration will take precedence over the client's.

**客户端与服务器都需要安装**。联机时，服务器的配置优先于客户端。

## Features / 功能

- Multiple excavation shapes: Horizontal Layer / Layer / Hole / 1×2 / 1×2 Tunnel / 3×3 / 3×3 Tunnel
  多种连锁形状：水平层 / 竖直层 / 洞穴 / 1×2 / 1×2 隧道 / 3×3 / 3×3 隧道
- Customizable block tags and IDs for excavation
  可自定义连锁的方块标签（tag）与 ID
- Blacklist / whitelist mode
  黑名单 / 白名单模式
- Auto pickup, tool durability / player exhaustion control
  自动拾取、工具耐久 / 饥饿消耗控制
- Full Chinese localization via Mod Menu + Cloth Config
  通过 Mod Menu + Cloth Config 提供完整中文配置界面

## Installation / 安装

### Requirements / 依赖
- Minecraft **26.2** (Fabric Loader ≥ 0.19.3) /（Fabric Loader ≥ 0.19.3）
- **Fabric API** 0.156.0+26.2
- **Cloth Config** 26.2.155+
- Mod Menu 20.0.1+ (optional, provides in-game config screen)（可选，提供游戏内配置界面）

### Steps / 步骤
1. Place `diggus-maximus-<version>+mc26.2.jar` into the `mods/` folder.
   将 `diggus-maximus-<version>+mc26.2.jar` 放入 `mods/` 文件夹。
2. Ensure Fabric API and Cloth Config are also present in `mods/`.
   确保 `mods/` 中同时有 Fabric API 和 Cloth Config。
3. Launch the game — the mod loads automatically.
   启动游戏，模组自动加载。

## Usage / 使用

- Hold `~` (default) while mining to excavate connected blocks.
  按住 `~`（默认键）挖掘以连锁挖掘相连方块。
- Press the cycle-shape key to switch excavation shapes.
  按"切换形状"键切换连锁形状。
- Edit `config/diggusmaximus.json` or use the Mod Menu config screen to adjust settings.
  编辑 `config/diggusmaximus.json` 或通过 Mod Menu 配置界面调整设置。

## Building / 构建

Requires **JDK 25**. / 需要 **JDK 25**。

```bash
./gradlew build
```

Output: `build/libs/diggus-maximus-<version>+mc26.2.jar`
产物：`build/libs/diggus-maximus-<version>+mc26.2.jar`

## Porting Notes / 移植说明

The original project uses Architectury (common + fabric + neoforge). This fork drops all non-Fabric platforms:

原项目使用 Architectury 多平台结构（common + fabric + neoforge）。本复刻版移除所有非 Fabric 平台：

- Merged `common` + `fabric` source into a single pure Fabric project.
  将 `common` + `fabric` 源码合并为单一纯 Fabric 项目。
- Removed `@ExpectPlatform` (Architectury injection); implementation classes are called directly.
  移除 `@ExpectPlatform`（Architectury 注入机制），改为直接调用实现类。
- Adapted to MC 26.2 API: `mc.screen` removed → `getConfigScreen(null)`; `setScreen` → `setScreenAndShow`.
  适配 MC 26.2 API：`mc.screen` 已移除 → `getConfigScreen(null)`；`setScreen` → `setScreenAndShow`。
- Full Chinese localization (`zh_cn.json`) covering all AutoConfig options, tooltips, shapes, and key bindings.
  完整中文化（`zh_cn.json`），覆盖所有 AutoConfig 选项、提示、形状与按键绑定。

Built with Loom 1.17.19, Gradle 9.7, verified with `runServer`.
使用 Loom 1.17.19、Gradle 9.7 构建，已通过 `runServer` 验证。

## License / 许可

MIT — retains original author's license. Original mod: [kyrptonaught/DiggusMaximus](https://github.com/kyrptonaught/DiggusMaximus) (MC ≤ 1.20.1) · [qyl27/DiggusMaximus](https://github.com/qyl27/DiggusMaximus) (MC 1.20.2–26.1).

MIT —— 保留原作者许可。原模组：[kyrptonaught/DiggusMaximus](https://github.com/kyrptonaught/DiggusMaximus)（MC ≤ 1.20.1）· [qyl27/DiggusMaximus](https://github.com/qyl27/DiggusMaximus)（MC 1.20.2–26.1）。
