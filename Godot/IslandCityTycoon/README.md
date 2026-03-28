# Island City Tycoon

A 2D isometric city-building tycoon game built with **Godot 4.x** and **GDScript**.

## Quick Start

### 1. Setup Assets

The game uses [Kenney's Isometric City](https://kenney.nl/assets/isometric-city) free asset pack. The pack should be located in the parent directory as `kenney_isometric-city/`.

Run the asset setup script (PowerShell):

```powershell
cd IslandCityTycoon
.\setup_assets.ps1
```

This copies the PNG tiles into `assets/isometric/` inside the project.

### 2. Open in Godot

1. Open **Godot 4.2+** (GL Compatibility renderer)
2. Import Project → navigate to `IslandCityTycoon/project.godot`
3. Press **Play** (F5)

### 3. Controls

| Action | Keyboard | Touch/Mouse |
|--------|----------|-------------|
| Pan camera | Arrow keys | Drag (left-click or touch) |
| Zoom | Mouse wheel | Pinch gesture |
| Build menu | B | Build button |
| Bulldoze mode | X | Bulldoze button |
| Pause | Space | Speed button → Pause |
| Speed 1x/2x/3x | 1, 2, 3 | Speed button |
| Cancel | Escape / Right-click | Back button |
| Fullscreen | F11 | — |
| Center camera | — | Double-tap |

## Game Systems

- **Isometric Grid**: 32×32 tile grid, 128×64px tile size (2:1 ratio)
- **Building System**: 16 building types across 4 categories (Residential, Commercial, Roads, Decorations) with 3-level upgrades
- **Economy**: Income/expense system with day/night income multiplier, level-based rent scaling
- **Population & Happiness**: Occupancy system affected by road access, parks, shops, hospitals, schools
- **Day/Night Cycle**: 10 real minutes = 1 game day, with dawn/day/dusk/night lighting transitions
- **Random Events**: Tax bonus, tourism boom, storms, building fires, festivals, recessions
- **Progression**: 8 milestones unlock new building types based on population, income, and game day
- **Save/Load**: 3 save slots, auto-save every 2 minutes, JSON-based
- **Procedural Audio**: All sound effects generated programmatically (no audio files required)

## Project Structure

```
IslandCityTycoon/
├── project.godot          # Engine config, autoloads, input maps
├── main.tscn / main.gd    # Root scene, builds all systems
├── autoloads/              # 8 singleton managers
│   ├── game_state.gd      # Central state (grid, buildings, economy)
│   ├── game_economy.gd    # Balance config, income ticks
│   ├── input_manager.gd   # Touch/mouse/keyboard abstraction
│   ├── audio_manager.gd   # Procedural SFX & ambient music
│   ├── progression_manager.gd  # Milestone unlocks
│   ├── save_manager.gd    # JSON save/load, auto-save
│   ├── event_manager.gd   # Random events
│   └── time_manager.gd    # Day/night cycle
├── camera/
│   └── game_camera.gd     # Pan, zoom, bounds
├── systems/
│   ├── buildings/
│   │   ├── building_registry.gd  # Asset mapping & metadata
│   │   └── building_placer.gd    # Placement, demolition
│   ├── grid/
│   │   ├── isometric_grid.gd     # Terrain rendering
│   │   └── tile_highlight.gd     # Hover/ghost overlay
│   ├── roads/
│   │   └── road_network.gd       # A* pathfinding, auto-tiling
│   └── citizens/
│       ├── citizen_manager.gd    # Object pooled walking citizens
│       └── happiness_system.gd   # Batched happiness calculation
├── ui/
│   ├── hud/
│   │   ├── hud.gd          # UI orchestrator
│   │   ├── top_bar.gd      # Money, population, happiness, time
│   │   └── bottom_bar.gd   # Build, demolish, stats, speed
│   ├── panels/
│   │   ├── build_menu.gd         # Category tabs, building cards
│   │   ├── building_info_panel.gd # Building details & upgrade
│   │   ├── stats_panel.gd        # Charts & statistics
│   │   └── settings_panel.gd     # Volume, toggles, reset
│   └── components/
│       ├── event_banner.gd       # Event notification banner
│       ├── toast_notification.gd  # Unlock notifications
│       ├── minimap.gd            # Color-coded minimap
│       └── income_popup.gd       # Floating income text
├── assets/
│   └── isometric/          # Kenney tiles (copied by setup script)
└── setup_assets.ps1        # Asset copy script
```

## Targets

- **PC**: Windows, Linux, macOS (1280×720 minimum)
- **Android**: API 34, landscape orientation, touch controls

## Asset Credits

- Isometric city tiles: [Kenney.nl](https://kenney.nl) (CC0 1.0 Universal)
- All audio: Procedurally generated at runtime
- Missing textures: Auto-generated isometric diamond placeholders

## License

Game code is provided as-is. Art assets are subject to their respective licenses (see Kenney asset pack License.txt files).
