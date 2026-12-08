# Veridium Emeralds

A data-driven mod that adds a chance for emeralds when Create crushing wheels process raw Veridium. The override is bundled in the mod JAR as an automatically enabled built-in server datapack; no external datapack is required.

## Features

Crushing raw `create:veridium` independently rolls for:

| Result | Chance |
| --- | ---: |
| 1 `create:crushed_raw_copper` | 80% |
| 1 `create:copper_nugget` | 80% |
| 1 `minecraft:emerald` | 10% |

Other Veridium stone types retain Create's copper recycling recipe.

## Compatibility

**Tested configuration:** Minecraft **1.21.1**, NeoForge **21.1.265**, and Create **6.0.10**. The built-in datapack was tested on a dedicated multiplayer server with clients that did not have Veridium Emeralds installed.

The mod metadata permits NeoForge 21.1.265 and later and Create 6.0.10 and later, but versions newer than the tested configuration have not been independently verified.

**Forge and Fabric are not supported by the current JAR.**

## Installation

### Multiplayer server

1. Install the Veridium Emeralds JAR and Create on the dedicated server.
2. Players must have Create installed on their clients, but they do **not** need Veridium Emeralds.
3. Start or restart the server. Its built-in server datapack is enabled automatically; no external ZIP or manual datapack command is needed.

### Singleplayer

Install both Veridium Emeralds and Create in the Minecraft instance's `mods` folder, then start the world. Singleplayer uses an integrated server, which loads the mod's built-in server datapack.

## Credits

Recipe support depends on [Create](https://github.com/Creators-of-Create/Create). Thanks to the Create developers and contributors for making and maintaining Create.

## License

Veridium Emeralds is distributed under the MIT License. See [LICENSE](./LICENSE).
