# PortableStations

Open vanilla utility workstations from anywhere on a Fabric server—no physical station block required.

[![Minecraft](https://img.shields.io/badge/Minecraft-26.3-brightgreen)](https://www.minecraft.net/)
[![Mod Loader](https://img.shields.io/badge/Mod%20Loader-Fabric-dbd0b4)](https://fabricmc.net/)
[![Environment](https://img.shields.io/badge/Environment-Server--side-blue)](#requirements--installation)
[![License](https://img.shields.io/badge/License-Not%20specified-lightgrey)](#license)

## Overview & Key Features

PortableStations lets players open vanilla utility station menus with commands instead of finding or placing the corresponding block. The server creates the menus, so players do not need to install the mod on their clients.

- Open crafting, anvil, enchanting, ender chest, grindstone, loom, stonecutter, cartography, and smithing menus.
- Server-side only; vanilla clients can connect without installing PortableStations.
- Enable or disable individual stations and adjust enchanting bookshelf power and anvil damage behavior.
- Station settings are stored in a JSON config file and can be changed in-game by an authorized server operator.

## Requirements & Installation

### Requirements

- Minecraft **26.3**
- Fabric Loader **0.19.5 or newer**
- Fabric API **0.169.4+26.3 or newer** (the project is built against `0.169.4+26.3`)
- Java **25** to build the mod from source

### Install on a Fabric server

1. Install a Fabric server for Minecraft 26.3 with Fabric Loader 0.19.5 or newer.
2. Download and install the matching Fabric API release.
3. Place the PortableStations mod JAR and Fabric API JAR in the server's `mods` directory.
4. Start the server. PortableStations creates its default config on first launch.

PortableStations is declared as a server environment mod. Players do not need to install it client-side.

## Commands & Permissions

| Command | Description | Required permission |
|---|---|---|
| `/craft` | Open the crafting menu. | Any player |
| `/anvil` | Open the anvil menu. | Any player |
| `/etable` | Open the enchanting menu. | Any player |
| `/echest` | Open the player's ender chest. | Any player |
| `/grindstone` | Open the grindstone menu. | Any player |
| `/loom` | Open the loom menu. | Any player |
| `/stonecutter` | Open the stonecutter menu. | Any player |
| `/cartography` | Open the cartography table menu. | Any player |
| `/smithing` | Open the smithing menu. | Any player |
| `/stations reload` | Reload the JSON configuration. | `COMMANDS_GAMEMASTER` permission |
| `/stations configure list` | List the current station and option values. | `COMMANDS_GAMEMASTER` permission |
| `/stations configure station <station> <enabled>` | Enable or disable a station. `<station>` is one of `craft`, `anvil`, `etable`, `echest`, `grindstone`, `loom`, `stonecutter`, `cartography`, or `smithing`; `<enabled>` is `true` or `false`. | `COMMANDS_GAMEMASTER` permission |
| `/stations configure enchantingBookshelfPower <power>` | Set the virtual enchanting menu's bookshelf power, from `0` to `15`. | `COMMANDS_GAMEMASTER` permission |
| `/stations configure preventAnvilDamage <enabled>` | Toggle anvil damage prevention; `<enabled>` is `true` or `false`. | `COMMANDS_GAMEMASTER` permission |

Station commands must be run by a player. Configuration commands require Minecraft's `COMMANDS_GAMEMASTER` permission; the mod does not declare a numeric permission level.

## Configuration

The server creates the file at `config/portablestations.json` (inside Fabric Loader's config directory). The initial values are:

| Key | Type | Default | Valid values | Controls |
|---|---|---:|---|---|
| `stations` | Object of boolean values | All nine stations set to `true` | Station names: `craft`, `anvil`, `etable`, `echest`, `grindstone`, `loom`, `stonecutter`, `cartography`, `smithing`; each value is `true` or `false`. | Whether the corresponding player command can open that station. |
| `enchantingBookshelfPower` | Integer | `15` | `0`–`15` | Bookshelf power used by the virtual enchanting menu. |
| `preventAnvilDamage` | Boolean | `true` | `true` or `false` | When enabled, sets the anvil damage chance to zero for anvil operations. |

Example:

```json
{
  "stations": {
    "craft": true,
    "anvil": true,
    "etable": true,
    "echest": true,
    "grindstone": true,
    "loom": true,
    "stonecutter": true,
    "cartography": true,
    "smithing": true
  },
  "enchantingBookshelfPower": 15,
  "preventAnvilDamage": true
}
```

Changing configuration with `/stations configure ...` saves the file. Use `/stations reload` to load file changes made outside the game.

## Building from Source

Run the Gradle wrapper from the project root:

```sh
./gradlew build
```

On Windows, use:

```bat
gradlew.bat build
```

The mod JAR is written to `build/libs/`.

## License

No license is declared in `fabric.mod.json`, and no `LICENSE` file is present in the repository. The project license is therefore **not specified**.
