# Learning Notes - Dungeon World

**Built with Tahsan** | [GitHub: tahsan0619](https://github.com/tahsan0619)

## Tech Stack

- **Flutter** - Cross-platform UI framework
- **Bonfire** (v3.0.9) - 2D RPG game engine built on top of Flame
- **Flame** (v1.10.1) - 2D game engine for Flutter
- **flame_audio** (v2.1.3) - Audio playback for game sounds
- **url_launcher** (v6.2.1) - Opens URLs in browser for social links

## Architecture

- `lib/main.dart` - App entry point, configures BonfireWidget with dungeon map
- `lib/shared/player/` - Wizard player class and HUD interface
- `lib/shared/npc/` - Enemy AI (Ghost, Goblin)
- `lib/shared/decorations/` - Crystals, social boxes, torches, barrels, chests
- `lib/shared/worlds/dungeon.dart` - Level setup, decoration/enemy placement
- `lib/shared/others/` - Sprite sheets, dialogs, portfolio data, utilities

