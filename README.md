# Hand Blocker

Client-side **NeoForge 1.21.1** mod that lets you toggle locking your off-hand (second/left hand) with a single keybind.

## Features
- **Client-side only** — works in singleplayer and on any multiplayer server without server installation.
- **Toggle keybind** — press once to lock, press again to unlock. Unbound by default; configure it under **Controls → Key Binds → Hand Blocker** (`Блокировка левой руки`).
- **Blocks active off-hand use** — prevents placing blocks and using items (food, potions, ender pearls, fishing rods, torches, shields, etc.) with the off-hand.
  - Also cancels active off-hand item use immediately if toggled while holding right-click.
  - Swapping items with `F` and moving items in the inventory remain unaffected.
  - Passive mechanics (such as Totem of Undying) continue to work normally.
- **HUD indicator** — draws a crisp red border and a compact padlock icon on the off-hand slot while locked (respects main-arm left/right setting).
- **Session-only state** — resets to unlocked on game restart.
- **Localization** — English (`en_us`) and Russian (`ru_ru`).

## Installation
1. Download `handblocker-1.0.0.jar` from [Releases](../../releases).
2. Place it into your Minecraft `mods/` folder (requires **NeoForge 1.21.1**).
3. Bind a key in **Options → Controls → Key Binds → Hand Blocker**.

## Building from Source
Requires **Java 21**.

```powershell
.\gradlew.bat build --no-daemon
```

The built JAR will be placed in `build/libs/handblocker-1.0.0.jar`.

## License
MIT
