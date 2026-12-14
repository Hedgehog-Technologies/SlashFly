# Slash Fly

[<img src="https://img.shields.io/curseforge/dt/1333631?label=CurseForge%20Downloads"/>](https://www.curseforge.com/minecraft/mc-mods/slashfly)
[<img src="https://img.shields.io/modrinth/dt/llItAGxQ?label=Modrinth%20Downloads"/>](https://modrinth.com/mod/slashfly)

![](https://img.shields.io/badge/Environment-server%2c%20opt%20client-c65135)
![](https://img.shields.io/badge/Loader-Fabric_%2b_NeoForge-darkgreen)
![](https://img.shields.io/badge/Supports_Versions-1.21.10_--_1.21.11_|_26.1_--_26.3-darkgreen)

A Minecraft mod that adds a simple `/fly` command set to singleplayer and multiplayer.

## Usage

```
/fly - Toggle flying
/fly <speed> - Change flying speed from 0.1 to 100.0 (fly must be toggled on)
```

## Release Notes
### 1.3.3
- Minor command permissions refactor
### 1.3.2
- Ensure consistent flight behavior between game mode changes
### 1.3.1
- Allow flight in creative mode even without slashfly permission in luckperms
### 1.3.0
- Add support for luckperms
   - `/fly` - `slashfly.command.fly`
   - `/fly <speed>` - `slashfly.command.fly.speed`
### 1.2.0
- Prevent losing active flight when switching game modes
### 1.1.1
- Fixed **Fabric** above ground mining speed issue
### 1.1.0
- Being underwater while flying no longer has a penalty to mining speed
### 1.0.0
- Initial Release
- `/fly` command set added
  - Flight toggle persists between logins and deaths
- Allow normal block breaking speed when flying

## Dependencies
- Minecraft: `26.3.x`

### Mod Loader
- Fabric: `0.19.0`
<!--OR-->
<!--- Forge: `65.0.1`-->
OR
- NeoForge: `26.3.0.3-beta`

[<img alt="Support me on Ko-fi" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3.2.0/assets/cozy/donate/kofi-singular-alt_vector.svg"/>](https://ko-fi.com/jag3dagster)
[<img alt="Chat with me in Discord" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3.2.0/assets/cozy/social/discord-plural_vector.svg"/>](https://discord.gg/sJggphj5UX)
