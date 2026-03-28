# Island City Tycoon — Comprehensive Project Audit

**Audited**: All 34 source files + 128 asset PNGs  
**Engine**: Godot 4.6, GL Compatibility renderer  
**Grid**: 32×32 isometric, code-built scene tree

---

## Summary

The project compiles and launches but is **unplayable** due to several critical bugs working in concert:

1. The game starts at `game_time=0.0` (midnight), so the `CanvasModulate` darkens the entire screen to night within ~1 second. Dawn begins at 120 real seconds.
2. `TILE_WIDTH=128` / `TILE_HEIGHT=64` but actual Kenney tiles are **132 px wide** with a ~66 px base diamond. Every tile is positioned ~4 px too tight horizontally and ~2 px vertically, creating grid-wide overlap.
3. Sprite anchoring uses default `centered=true` without offset, so the diamond bases of tiles with different heights (99–133 px) don't align vertically.
4. `InputManager.get_world_position()` uses the wrong transform (`get_global_transform()` instead of canvas inverse), so all tap-to-place actions map to incorrect world positions.
5. HUD `Control` wrappers (TopBar, BottomBar, etc.) never set their own anchors, leaving them at 0×0 size. Their children anchor relative to a zero-size parent, making all UI effectively invisible.

The two most obvious symptoms from the screenshot — **dark screen** and **overlapping tiles** — map directly to bugs #1–3 above.

---

## 1. Critical Bugs (Prevent Core Functionality / Crashes)

### BUG-C01: Tile dimension mismatch — overlapping grid
**Files**: `autoloads/game_state.gd` (lines 18–19), `systems/grid/isometric_grid.gd`, all systems using `grid_to_iso()`  
**Problem**: Constants `TILE_WIDTH=128`, `TILE_HEIGHT=64`. Actual Kenney Isometric City tiles are **132 px wide**; the base diamond is ~66 px tall (132/2 for 2:1 ratio). Every tile is placed 4 px too close horizontally and 2 px too close vertically, compounding across 32 columns.  
**Measured tile widths**: All 128 PNGs are exactly 132 px wide; heights vary (99–133 px) based on content height above the diamond.  
**Impact**: Tiles visibly overlap on every row/column. The entire grid is distorted.  
**Fix**: Change `TILE_WIDTH = 132`, `TILE_HEIGHT = 66`.

### BUG-C02: Game starts at midnight — screen goes dark immediately
**Files**: `autoloads/game_state.gd` (line 72: `game_time: float = 0.0`), `autoloads/time_manager.gd`  
**Problem**: `game_time` initialises to `0.0`. TimeManager maps `0.0` to `night` (before `DAWN_START=0.2`). The CanvasModulate lerps from white to `COLOR_NIGHT(0.4, 0.45, 0.65)` at 5% per frame, reaching near-full darkness within 1 second (~60 lerps). Dawn doesn't begin until `game_time=0.2`, which at 1× speed takes `0.2 × 600 = 120` real seconds (2 minutes).  
**Impact**: New game appears completely dark. Screenshot confirms this.  
**Fix**: Initialise `game_time = 0.35` (mid-morning) so the game starts in daylight.

### BUG-C03: InputManager.get_world_position() uses wrong transform
**File**: `autoloads/input_manager.gd` (lines 32–34)  
**Code**:
```gdscript
func get_world_position(screen_pos: Vector2) -> Vector2:
    if _camera:
        return _camera.get_global_transform() * screen_pos
    return screen_pos
```
**Problem**: `get_global_transform()` returns the camera node's scene-tree transform, not the canvas/view projection. The correct conversion is `_camera.get_canvas_transform().affine_inverse() * screen_pos`. The hover highlight in `main.gd` uses `camera.get_global_mouse_position()` (correct), so the highlight shows the right tile while the actual tap position is wrong.  
**Impact**: Every tap/click places buildings at wrong coordinates. Tapping a building to inspect it selects the wrong one.

### BUG-C04: Minimap calls `.get()` on a String (crash)
**File**: `ui/components/minimap.gd` (lines 81–87)  
**Code**:
```gdscript
var building = GameState.get_building_at(Vector2i(x, y))  # Returns String
if building.is_empty():
    return Color(0.3, 0.5, 0.25)
var btype = building.get("type", "")  # String has no .get() → ERROR
```
**Problem**: `get_building_at()` returns a building ID String, not a Dictionary. `.get("type", "")` does not exist on String.  
**Impact**: Runtime error as soon as any tile has a building. Minimap crashes.

### BUG-C05: StatsPanel._count_buildings_by_category() — same String-as-Dictionary crash
**File**: `ui/panels/stats_panel.gd` (lines 216–222)  
**Code**:
```gdscript
var building = GameState.get_building_at(pos)  # Returns String
if building.is_empty():
    continue
var btype = building.get("type", "")  # String.get() → ERROR
```
**Impact**: Opening the Stats panel when any building exists causes a crash.

### BUG-C06: HUD Controls have 0×0 size — all UI invisible
**Files**: `ui/hud/top_bar.gd`, `ui/hud/bottom_bar.gd`, all panel scripts  
**Problem**: `TopBar`, `BottomBar`, and all panel Controls extend `Control` and are added as children of `HUD` (`CanvasLayer`). None of them set their own anchors. A `Control` child of `CanvasLayer` has its parent rect = viewport (1280×720), but default anchors `(0,0,0,0)` give size `(0,0)`. The `PanelContainer` children set `PRESET_TOP_WIDE`/`PRESET_BOTTOM_WIDE` relative to their 0×0 parent, so they also get zero width.  
**Impact**: Top bar, bottom bar, build menu, all panels are invisible or zero-width. Player cannot see money, population, build buttons, or any UI.  
**Fix**: Each HUD child Control needs `set_anchors_preset(Control.PRESET_FULL_RECT)` and `mouse_filter = Control.MOUSE_FILTER_IGNORE` at the start of `_ready()` / `_build_ui()`.

### BUG-C07: Sprite vertical misalignment — no offset for variable-height tiles
**Files**: `systems/grid/isometric_grid.gd`, `systems/buildings/building_placer.gd`  
**Problem**: All sprites use default `centered=true` without setting `sprite.offset`. Kenney tiles have the diamond base at the **bottom** of the image, with variable heights (99–133 px). A centered 133 px sprite places its center at y=66.5, but a centered 99 px sprite places its center at y=49.5. The diamond bases end up at different vertical positions, causing buildings to "float" or "sink" relative to their tiles.  
**Impact**: Terrain tiles and buildings don't align vertically despite being at the same grid position.  
**Fix**: For each sprite, set `offset.y = (sprite.texture.get_height() / 2.0) - (TILE_HEIGHT / 2.0)` to push the diamond base to the correct position. Or set `centered = false` and manually position.

---

## 2. Major Bugs (Incorrect Behaviour / Wrong Output)

### BUG-M01: BuildingInfoPanel — "on_fire" vs "is_on_fire" key mismatch
**File**: `ui/panels/building_info_panel.gd` (line 160)  
**Code**: `var on_fire = building_data.get("on_fire", false)`  
**Correct key**: GameState stores the flag as `"is_on_fire"` (see `game_state.gd` line 172).  
**Impact**: Fire status is never displayed in the info panel; "ON FIRE" label never appears.

### BUG-M02: BuildingInfoPanel occupancy display shows raw float
**File**: `ui/panels/building_info_panel.gd` (line 148)  
**Code**: `_occupancy_label.text = str(int(occupancy)) + " / " + str(capacity)`  
**Problem**: `occupancy` is a 0.0–1.0 proportion, not an integer count. `int(0.5)` = 0. The display should be `int(occupancy * capacity)`.  
**Impact**: Occupancy always shows `0 / N` even with partial occupancy.

### BUG-M03: Tile texture asset conflicts — shared PNGs between building types
**File**: `systems/buildings/building_registry.gd`  
**Conflicts**:
| Asset File | Used By |
|---|---|
| `cityTiles_075.png` | `tree` (tiles) **and** `school` (tiles_l3) |
| `cityTiles_058.png` | `lamp` (tiles) **and** `school` (tiles_l2) |

**Impact**: A Level 2 school looks identical to a street lamp. A Level 3 school looks identical to a tree.

### BUG-M04: Duplicate toast for building unlocks
**Files**: `ui/components/toast_notification.gd` (line 14: connects `ProgressionManager.building_unlocked`), `ui/hud/hud.gd` (line 80: also connects same signal → calls `toast_notification.show_toast()`)  
**Problem**: Two separate listeners both fire on `building_unlocked`, each creating a separate toast notification.  
**Impact**: Player sees two notifications for every building unlock.

### BUG-M05: `BuildingPlacer._create_building_visual` — construction tween created before sprite is in tree
**File**: `systems/buildings/building_placer.gd` (lines 79–87)  
**Code**:
```gdscript
buildings_layer.call_deferred("add_child", sprite)
...
var tween = create_tween()
tween.tween_property(sprite, "modulate", ...)
```
**Problem**: The tween is created on `BuildingPlacer` targeting a sprite that isn't in the tree yet (deferred add). While the tween can still modify the sprite's property, the visual won't be visible until the deferred frame. Tween timing starts immediately but the sprite doesn't render until next frame.  
**Impact**: First frame of construction animation is lost. Minor visual glitch.

---

## 3. Minor Bugs

### BUG-m01: GameCamera._on_double_tap parameter name
**File**: `camera/game_camera.gd` (line 81)  
**Code**: `func _on_double_tap(screen_pos: Vector2) -> void:`  
**Problem**: Parameter named `screen_pos` but receives `world_pos` from `InputManager.double_tap` signal. Not a runtime bug (parameter unused — function just centers on grid center).

### BUG-m02: InputManager KEY_B / KEY_X handlers are dead code
**File**: `autoloads/input_manager.gd` (lines 130–135)  
**Problem**: `BottomBar._input()` handles `build_menu` and `bulldoze` actions first (via `is_action_pressed`) and calls `set_input_as_handled()`. Since `InputManager` uses `_unhandled_input`, these key handlers never execute.

### BUG-m03: EventBanner countdown only tracks first active event
**File**: `ui/components/event_banner.gd` `_process()` + `autoloads/event_manager.gd` `get_active_event_remaining()`  
**Problem**: `get_active_event_remaining()` returns `active_events[0].remaining`. If a second event starts while the first is active, the countdown and banner info may be inconsistent.

### BUG-m04: `get_terrain_texture()` is non-deterministic
**File**: `systems/buildings/building_registry.gd` (line 174)  
**Code**: `var tile_name = variants[randi() % variants.size()]`  
**Problem**: For grass (2 variants), each call picks a random variant. `IsometricGrid` caches per-position (safe), but any external caller gets random results. Not currently a problem since only `IsometricGrid` calls it (with caching), but the function's API is misleading.

### BUG-m05: Placeholder texture dimension doesn't match real tiles
**File**: `systems/buildings/building_registry.gd` (line 145)  
**Code**: `Image.create(132, 101, ...)` — hardcoded 132×101 but real tiles range from 132×99 to 132×133.

### BUG-m06: BottomBar._process polls every frame for mode check
**File**: `ui/hud/bottom_bar.gd` (lines 95–99)  
**Problem**: Runs every frame only to check `GameState.current_mode == BULLDOZE` and update button text. Should use a signal instead.

---

## 4. Missing Implementations

| # | Feature | Notes |
|---|---|---|
| MI-01 | Grid line rendering / toggle | Settings "Show Grid Lines" toggle emits `grid_toggled` but nothing receives or acts on it |
| MI-02 | Save slot selection UI | `SaveManager` supports 3 slots; no UI to choose between them |
| MI-03 | Tutorial / onboarding | New players see a dark map with no guidance |
| MI-04 | Bulldoze mode cursor indicator | No visual feedback that demolish mode is active beyond button text change |
| MI-05 | Land purchase cost preview | No tooltip when hovering purchasable locked tiles |
| MI-06 | Construction complete notification | Buildings silently finish construction after 3-second tween |
| MI-07 | Fire repair from info panel | Info panel shows "tap to repair" text but clicking doesn't trigger `EventManager.repair_fire()` |
| MI-08 | Landscape lock for Android | `project.godot` missing `window/handheld/orientation` setting |
| MI-09 | icon.svg missing | `project.godot` references `res://icon.svg` which doesn't exist in the project |

---

## 5. Wrong Values / Constants

| # | File | Value | Issue | Correct Value |
|---|---|---|---|---|
| WV-01 | `game_state.gd:18` | `TILE_WIDTH = 128` | Actual tile width is 132 px | `132` |
| WV-02 | `game_state.gd:19` | `TILE_HEIGHT = 64` | Diamond base height is 66 px (132/2) | `66` |
| WV-03 | `game_state.gd:72` | `game_time = 0.0` | Starts at midnight | `0.35` (mid-morning) |
| WV-04 | `time_manager.gd:7` | `REAL_SECONDS_PER_DAY = 600.0` | 10 real minutes per day is very long; 2 min of darkness on start | Reduce to ~180–300, or start in daytime |
| WV-05 | `time_manager.gd:63` | Lerp factor `0.05` | At 60 fps, 95% of transition happens in <1 second; no smooth dawn/dusk visible | `0.005` or use delta-aware lerp |
| WV-06 | `building_registry.gd` | `cityTiles_075.png` for tree AND school L3 | Asset conflict | Assign unique tiles |
| WV-07 | `building_registry.gd` | `cityTiles_058.png` for lamp AND school L2 | Asset conflict | Assign unique tiles |
| WV-08 | `game_economy.gd:37` | `_income_interval = 60.0` game-seconds | At 1× speed, first income at 60 real seconds. Very long wait. | `30.0` or shorter |

---

## 6. Broken Asset References

| # | Reference | Status |
|---|---|---|
| BA-01 | `res://icon.svg` in `project.godot` | **Missing** — file not found in project |
| BA-02 | All `cityTiles_XXX.png` in `BuildingRegistry` | **Present** — 128 PNGs verified in `assets/isometric/` (tiles 000–127) |
| BA-03 | No `.import` file validation | Godot auto-generates `.import` files — 128 `.import` files verified alongside PNGs |

---

## 7. Performance Concerns

| # | File | Issue | Severity |
|---|---|---|---|
| PC-01 | `isometric_grid.gd` | 1024 `Sprite2D` nodes at startup (32×32). A `TileMap` would batch draw calls. | Medium |
| PC-02 | `happiness_system.gd` | Per-building radius scan (up to 145 tiles per building for radius 8). Mitigated by batch processing (10/tick, 30s interval). | Low |
| PC-03 | `income_popup.gd` | Labels in world space — font doesn't scale with camera zoom. At 0.4× zoom text becomes tiny, at 2.5× it's huge. | Low |
| PC-04 | `minimap.gd` | Regenerates full 32×32 pixel image every 2 seconds including `set_pixel` per tile. Very light. | Negligible |
| PC-05 | `main.gd _process()` | `camera.get_global_mouse_position()` + `iso_to_grid()` every frame. Very light. | Negligible |

---

## 8. Autoload Registration

All 8 autoloads are registered in `project.godot` and files exist:

| Order | Name | File | Status |
|---|---|---|---|
| 1 | GameState | `autoloads/game_state.gd` | ✅ OK — loads first, no dependencies |
| 2 | GameEconomy | `autoloads/game_economy.gd` | ✅ OK — depends on GameState |
| 3 | InputManager | `autoloads/input_manager.gd` | ✅ OK |
| 4 | AudioManager | `autoloads/audio_manager.gd` | ✅ OK |
| 5 | ProgressionManager | `autoloads/progression_manager.gd` | ✅ OK — depends on GameState, AudioManager |
| 6 | SaveManager | `autoloads/save_manager.gd` | ✅ OK — depends on all above |
| 7 | EventManager | `autoloads/event_manager.gd` | ✅ OK — depends on GameState, GameEconomy, AudioManager |
| 8 | TimeManager | `autoloads/time_manager.gd` | ✅ OK — depends on GameState |

**Note**: `BuildingRegistry` is NOT an autoload — it uses `class_name` with all-static methods. This works in Godot 4 but is an unusual pattern. Its `static var _texture_cache` persists across scenes.

---

## 9. Scene Structure Issues

| # | Issue | Impact |
|---|---|---|
| SS-01 | `main.tscn` is a bare `Node2D` — entire tree built via code in `main.gd` | Cannot preview layout in editor; harder to debug; no visual scene editing |
| SS-02 | `CanvasModulate` added to `Main` (Node2D) before `World` | Correct for day/night (affects default canvas only, not CanvasLayer HUD), but combined with BUG-C02 produces dark-on-launch |
| SS-03 | `IncomePopup` (Label pool) is in `effects_layer` under `World` (world space) | Labels render in world coords; text size varies with zoom level |
| SS-04 | `TileHighlight` is a direct child of `World` with `z_index=200` | Works but draws over everything in the world including buildings |
| SS-05 | `CitizenManager` is child of `citizens_layer` but also is a `Node2D` that creates children | Citizens render in citizens_layer, which is correct for z-ordering |

---

## 10. Cross-File API Consistency Check

| Caller | Called Method / Signal | Status |
|---|---|---|
| `hud.gd` → `building_info_panel.show_for_building(bid: String)` | Exists at line 206 | ✅ OK |
| `hud.gd` → `building_info_panel.hide_panel()` | Exists at line 202 | ✅ OK |
| `hud.gd` → `build_menu.show_menu()` / `hide_menu()` | Both exist | ✅ OK |
| `hud.gd` → `stats_panel.show_panel()` / `hide_panel()` | Both exist | ✅ OK |
| `hud.gd` → `settings_panel.show_panel()` / `hide_panel()` | Both exist | ✅ OK |
| `main.gd` → `GameEconomy.income_collected` signal | Exists (line 4 of game_economy.gd) | ✅ OK |
| `main.gd` → `building_info_panel.upgrade_requested` signal | Exists | ✅ OK |
| `main.gd` → `building_info_panel.demolish_requested` signal | Exists | ✅ OK |
| `settings_panel` → `AudioManager.set_music_volume()` / `set_sfx_volume()` | Both exist | ✅ OK |
| `progression_manager` → `AudioManager.play_unlock()` | Exists | ✅ OK |
| `minimap.gd` → `GameState.get_building_at()` returns **String** | ❌ Caller treats as **Dictionary** — see BUG-C04 |
| `stats_panel.gd` → `GameState.get_building_at()` returns **String** | ❌ Caller treats as **Dictionary** — see BUG-C05 |

---

## Fix Priority Order (Recommended)

1. **BUG-C01** + **BUG-C07** — Fix tile dimensions (132×66) and sprite offset. This resolves the grid overlap.
2. **BUG-C02** + **WV-05** — Start `game_time=0.35` and fix lerp rate. This resolves the dark screen.
3. **BUG-C06** — Add `PRESET_FULL_RECT` anchors to all HUD child Controls. This makes UI visible.
4. **BUG-C03** — Fix `get_world_position()` to use correct canvas transform. This makes clicking work.
5. **BUG-C04** + **BUG-C05** — Fix minimap and stats panel to use `get_building_info()` after `get_building_at()`.
6. **BUG-M01** — Fix "on_fire" → "is_on_fire" key.
7. **BUG-M02** — Fix occupancy to display `int(occupancy * capacity)`.
8. **BUG-M03** — Reassign conflicting tile assets.
9. **BUG-M04** — Remove duplicate toast signal connection.
10. Remaining minor bugs and missing features.
