[# PortableStations

Open useful vanilla workstations from anywhere on your server.

[![Minecraft 26.3](https://img.shields.io/badge/Minecraft-26.3-brightgreen)](https://www.minecraft.net/)
[![Fabric](https://img.shields.io/badge/Mod%20Loader-Fabric-dbd0b4)](https://fabricmc.net/)
[![Server-side](https://img.shields.io/badge/Environment-Server--side-blue)](#)
[![Modrinth](https://img.shields.io/badge/Modrinth-View%20project-1bd96a)](https://modrinth.com/mod/simple-quick-homes/moderation)

PortableStations is a server-side Fabric mod that lets players open vanilla utility station menus with simple commands—no station blocks required, and no client-side mod installation needed.

## Features

- Open crafting, anvil, enchanting, ender chest, grindstone, loom, stonecutter, cartography, and smithing menus.
- Works server-side with vanilla clients.
- Configure which stations are available, enchanting bookshelf power, and anvil damage behavior.

## Getting Started

Install the mod and its dependencies on a Fabric server:

- Minecraft **26.3**
- Fabric Loader **0.19.5 or newer**
- Fabric API **0.169.4+26.3 or newer**

Place the PortableStations and Fabric API JAR files in the server's `mods` folder, then start the server. Players do not need to install the mod.

## Commands

Players can use `/craft`, `/anvil`, `/etable`, `/echest`, `/grindstone`, `/loom`, `/stonecutter`, `/cartography`, and `/smithing` to open the corresponding menus.

Server operators with the `COMMANDS_GAMEMASTER` permission can use `/stations configure` to manage settings, `/stations configure list` to view them, and `/stations reload` to reload the configuration.

## Configuration

The config is created at `config/portablestations.json` in the Fabric config directory. It controls per-station enablement, enchanting bookshelf power (`0`–`15`), and whether anvil damage is prevented.

## Building

Build from source with the Gradle wrapper:

```sh
./gradlew build
```

On Windows:

```bat
gradlew.bat build
```

The built JAR is placed in `build/libs/`.

## License

No license is currently specified in the repository.
](https://modrinth.com/mod/simple-quick-homes)
