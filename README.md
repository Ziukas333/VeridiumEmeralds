# Veridium Emeralds

Veridium Emeralds is a small, data-driven mod for Minecraft 1.21.1. It changes what Create's crushing wheels can get from raw Veridium: crushed raw copper, copper nuggets, and a chance of emeralds.

## Features

Crushing one raw `create:veridium` independently rolls for each of these results:

| Result | Chance |
| --- | ---: |
| 1 `create:crushed_raw_copper` | 80% |
| 1 `create:copper_nugget` | 80% |
| 1 `minecraft:emerald` | 10% |

## Supported versions

- Minecraft: **1.21.1**
- NeoForge: **21.1.265 or newer in the 21.1 line**
- Create: **6.0.10 or newer**
- Veridium Emeralds: **1.0.0**

## Requirements

You need:

- A Minecraft 1.21.1 server or game using NeoForge.
- The NeoForge loader.
- Create 6.0.10 or newer.
- The Veridium Emeralds mod JAR.

## Installation

1. Stop the server, or close the game and world.
2. Put the Veridium Emeralds mod JAR in the instance or server's `mods` folder. Create must also be installed there.
3. Start the server or game and load the world. The recipe override is included as a built-in server datapack in the mod JAR and is enabled automatically; no external datapack ZIP or manual `/datapack enable` command is needed.

For multiplayer, install the mod JAR on the server and ensure Create is present as a required dependency. The recipe data is loaded by the server; clients do not need this recipe-only mod to join.

## Credits

Recipe support depends on [Create](https://github.com/Creators-of-Create/Create). Thanks to the Create developers and contributors for making Create and maintaining its recipes and modding support.

## License

Veridium Emeralds is distributed under the MIT License. See [LICENSE](./LICENSE).
