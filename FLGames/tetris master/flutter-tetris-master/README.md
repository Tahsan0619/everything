# Tetris - Built with Tahsan

A classic Tetris game built with Flutter. Supports **Android**, **iOS**, **Windows**, **macOS**, **Linux**, and **Web** with both portrait and landscape modes, keyboard and touch controls, 6 speed levels, sound effects, and screen shake.

**GitHub**: [tahsan0619](https://github.com/tahsan0619)

---

## Overview

This is a feature-complete Tetris implementation using Flutter widgets and custom Canvas rendering. The game board is a 10x20 grid rendered as individual brick cells from a sprite atlas. It features all 7 standard tetrominoes (I, O, T, S, Z, J, L), counter-clockwise rotation, hard drop, 6 progressive speed levels, line-clear animations, a next-piece preview, digital score display, and full audio feedback.

### Current Tech Stack

- **Flutter** — Cross-platform UI framework with InheritedWidget state management
- **flame_audio v2.11.10** — Sound effects (start, clear, drop, move, rotate, explosion)
- **overlay_support v2.1.0** — UI overlay system
- **vector_math v2.1.4** — Math utilities for transformations
- **flutter_localizations** — i18n support (English)

### Current Assets

- **material.png** — Master sprite atlas (digital numbers 0-9, pause icon, sound icon, dragon mascot 4-frame animation, colon for clock display)
- **6 Audio Files**: start.mp3, clean.mp3, drop.mp3, move.mp3, rotate.mp3, explosion.mp3

### Current Game Specs

| Feature | Detail |
|---------|--------|
| Board | 10 wide x 20 tall |
| Pieces | 7 standard tetrominoes |
| Rotation | Counter-clockwise, collision-checked |
| Scoring | `lines_cleared × level × 5` per clear event |
| Level-up | Every 50 lines cleared |
| Speed (Level 1-6) | 800ms, 650ms, 500ms, 370ms, 250ms, 160ms |
| Controls | Keyboard (arrows, space, P, S, R) + touch D-pad |
| Layouts | Portrait + Landscape |
| Game Over | Block lands in row 0 → auto reset animation |

### Preview

![preview](./_preview/game_gif.gif)

Landscape mode:

![landscape](./_preview/screen_land.jpg)

---

## Enhancement Plan

The following plan uses only the existing sprite atlas (`material.png`), existing audio files, and Flutter/Dart's built-in drawing capabilities (Canvas, CustomPainter, AnimationController). No external asset downloads required.

---

### 1. Hold Piece System

**Goal:** Allow players to store one piece for later use — a fundamental modern Tetris feature.

**Implementation:**

- **Hold Mechanic**: Press a new key (H or C on keyboard, dedicated hold button on touch controls) to swap the current falling piece with the held piece. If no piece is held, the current piece is stored and the next piece spawns. If a piece is already held, swap current with held.
- **Hold Restriction**: Can only hold once per piece drop. After holding, the `_canHold` flag is set to false. It resets to true when the next piece spawns naturally (not from hold).
- **Hold Display**: Add a 4x4 preview area on the status panel, below the "Next" preview. Render the held piece using the same `BrikMatrix` widget already used for the next piece preview. Label it "HOLD" using the digital font from the sprite atlas.
- **Visual Feedback**: When hold is used, briefly flash the hold area border. When hold is locked (already used this turn), dim the hold area to 50% opacity.

**Files to modify:**
- `gamer.dart` — Add `_hold` block state, `_canHold` flag, `hold()` method
- `status_panel.dart` — Add hold piece display area
- `keyboard.dart` — Map H/C key to hold action
- `controller.dart` — Add hold button to touch controls

---

### 2. Ghost Piece (Drop Shadow Preview)

**Goal:** Show where the current piece will land if hard-dropped — essential for accurate placement.

**Implementation:**

- **Ghost Calculation**: Create a method `_calculateGhostPosition()` that clones the current block, then calls `fall()` repeatedly until `isValidInMatrix()` returns false. The last valid position is the ghost position.
- **Ghost Rendering**: In `PlayerPanel`, after rendering the main game grid, overlay the ghost piece cells with a semi-transparent style. Use the existing brick rendering but with `Colors.black26` (or a subtle outline-only style — draw just the border of each ghost cell using Canvas `drawRect` with `PaintingStyle.stroke`).
- **Recalculation**: Update ghost position whenever the current piece moves (left, right, rotate). Cache the ghost position and only recalculate on piece movement, not every frame.
- **Toggle**: Allow players to toggle ghost on/off via a setting (press G key or a touch button). Store preference in game state.

**Files to modify:**
- `gamer.dart` — Ghost position calculation, cache, recalculation triggers
- `player_panel.dart` — Render ghost cells in grid
- `block.dart` — Add `clone()` method to Block class
- `keyboard.dart` — G key toggle

---

### 3. T-Spin Detection & Advanced Scoring

**Goal:** Reward advanced techniques with bonus points, making the scoring system deeper.

**Implementation:**

- **T-Spin Detection**: After a T-block lands, check the 4 corner cells of its bounding box. If at least 3 of 4 corners are occupied (by walls or filled cells), and the last move was a rotation (not a lateral move), it qualifies as a T-Spin.
- **Scoring Table Update**:
  - Single line clear: `1 × level × 5` (unchanged)
  - Double: `3 × level × 5` (currently 2 × level × 5)
  - Triple: `5 × level × 5` (currently 3 × level × 5)
  - Tetris (4 lines): `8 × level × 5`
  - T-Spin (no lines): `4 × level × 5`
  - T-Spin Single: `8 × level × 5`
  - T-Spin Double: `12 × level × 5`
  - T-Spin Triple: `16 × level × 5`
- **Visual Indicator**: When a T-Spin is detected, display "T-SPIN!" text overlay on the game panel for 1 second using an `AnimatedOpacity` widget (1.0 → 0.0 fade-out). Similarly display "DOUBLE!", "TRIPLE!", "TETRIS!" for multi-line clears.
- **Back-to-Back Bonus**: If consecutive line clears are both "difficult" (Tetris or any T-Spin), award 1.5x multiplier. Track `_lastClearWasDifficult` boolean.

**Files to modify:**
- `gamer.dart` — T-Spin detection, new scoring formula, back-to-back tracking, clear-type text display
- `block.dart` — Track last move type (rotation vs. translation) on Block class
- `player_panel.dart` — Overlay text for clear type

---

### 4. Wall Kick System

**Goal:** Allow rotation even when adjacent to walls or other blocks, using offset kicks — standard in modern Tetris (SRS).

**Implementation:**

- **SRS Wall Kick Data**: For each piece type and rotation state (0→1, 1→2, 2→3, 3→0), define a list of 5 offset tests. If basic rotation fails `isValidInMatrix()`, try each offset in sequence until one works or all fail.
- **Offset Tables** (store as `List<List<Offset>>`):
  - For J, L, S, T, Z pieces: Standard SRS offsets (5 tests per rotation)
  - For I piece: Special I-piece SRS offsets (5 tests per rotation)
  - For O piece: No wall kicks needed (doesn't rotate meaningfully)
- **Rotation Method Update**: Modify `rotate()` in Block class:
  1. Try basic rotation at current position
  2. If invalid, iterate through kick offsets for current rotation state transition
  3. Apply first valid offset, or reject rotation if none work
- **Floor Kick**: Include upward offsets in the kick table so pieces can kick up off the floor — important for T-Spin setups.

**Files to modify:**
- `block.dart` — Wall kick offset tables, modified `rotate()` with kick attempts
- `gamer.dart` — Pass game matrix to rotation for validation

---

### 5. Game Modes (Marathon, Sprint, Ultra)

**Goal:** Add variety beyond the single endless mode.

**Implementation:**

- **Marathon Mode** (current mode, refined): Play until game over. Goal: highest score. Already exists — just label it.
- **Sprint Mode**: Clear 40 lines as fast as possible. Display a countdown (40 → 0) instead of lines-cleared count. Timer runs in the status panel. On completion, show final time. No game over from topping out — just restart if stuck.
- **Ultra Mode**: 2-minute time limit. Score as many points as possible. Display countdown timer (2:00 → 0:00). When timer hits 0, game ends and shows final score. Faster play = more points.
- **Mode Selection Screen**: Before game starts (when `GameStates.none`), show a mode selector in the status panel area. Three options rendered as the digital display text: "MARATHON", "SPRINT", "ULTRA". Use up/down arrows to select, Enter/Start to confirm. Highlight current selection by rendering it with the highlight brick color (dark red).
- **Mode-Specific Display**: Sprint shows remaining lines. Ultra shows remaining time. Marathon shows total score.

**Files to modify:**
- `gamer.dart` — Game mode enum, mode-specific logic per mode, Sprint line counter, Ultra timer
- `status_panel.dart` — Mode selector display, mode-specific counters
- `keyboard.dart` — Mode selection input handling

---

### 6. Combo System

**Goal:** Reward consecutive line clears (clearing lines on back-to-back piece drops).

**Implementation:**

- **Combo Counter**: Track `_comboCount`. Increment by 1 each time a piece placement results in at least 1 line clear. Reset to 0 when a piece lands without clearing any lines.
- **Combo Bonus**: Award `comboCount × level × 2` bonus points on each combo-triggering clear. This stacks with the regular scoring.
- **Combo Display**: Show "COMBO x3!" (or current count) as overlay text on the player panel. Use the existing digital font rendering from sprite atlas to display the combo number. Text appears on clear and fades over 1 second.
- **Combo Sound**: On combos ≥3, play the `explosion.mp3` sound (currently underused) in addition to the normal `clean.mp3`.

**Files to modify:**
- `gamer.dart` — Combo tracking, bonus calculation, combo display trigger
- `player_panel.dart` — Combo text overlay rendering
- `audios.dart` — Combo sound method using explosion audio

---

### 7. Visual Polish & Effects

**Goal:** Make the game more visually satisfying using Canvas drawing and Flutter animations.

**Implementation:**

- **Line Clear Flash Effect**: Enhance the current 5-frame flashing to include a horizontal white sweep: draw a white rectangle that slides from left to right across the clearing row over 300ms using `CustomPainter` animation. The row cells then collapse with a `SlideTransition` or manual offset animation.
- **Hard Drop Trail**: When hard-dropping (Space), draw a brief vertical trail from the drop origin to the landing position. Render as a series of semi-transparent rectangles with decreasing opacity, displayed for 200ms.
- **Level-Up Celebration**: When level increases, flash the entire screen border gold (using the existing gold border color `0xFFfae36c`) with a pulse animation (0.8 → 1.0 opacity over 0.5s). Display "LEVEL UP!" text with scale animation.
- **Piece Lock Delay Visual**: Show a subtle progress indicator (thin bar below the current piece) that fills up during the 0.5s before a piece locks. If the player moves the piece, reset the indicator. Drawn via `Canvas.drawLine`.
- **Enhanced Screen Shake**: The current shake is ±1.5px. For Tetris clears (4 lines), increase to ±4px with 250ms duration. For hard drops, use the current ±1.5px. Scale shake intensity by number of lines cleared.
- **Dragon Mascot Reactions**: The animated dragon currently plays when idle. Enhance: make the dragon "celebrate" on Tetris/T-Spin (faster animation cycle) and "worry" on near-game-over (when blocks are above row 4 — animate at double speed).

**Files to modify:**
- `screen.dart` — Enhanced shake with variable intensity
- `player_panel.dart` — Line clear sweep, hard drop trail, combo text
- `status_panel.dart` — Level-up flash, dragon mascot state
- `gamer.dart` — Track clear type, near-game-over state

---

### 8. Statistics & Personal Best

**Goal:** Persistent stats that give players goals and track improvement.

**Implementation:**

- **Tracked Stats** (store as JSON file via `dart:io` or `shared_preferences`):
  - Best score per mode (Marathon, Sprint time, Ultra score)
  - Total lines cleared (lifetime)
  - Total Tetrises achieved
  - Total T-Spins achieved
  - Best combo streak
  - Total games played
  - Total pieces placed
  - Average score per game
- **Stats Display**: When game is in `GameStates.none` (not started), pressing a "Stats" button (S key repurposed or new key) shows an overlay panel. Render stats using the digital font from the sprite atlas in the game's retro pixel style. Two columns: stat name (left-aligned) and value (right-aligned).
- **New High Score**: When a game ends with a score exceeding the stored best, display "NEW BEST!" using the highlight color (dark red on golden background). Flash the score display 3 times.
- **Reset Stats**: Long-press or hold R for 3 seconds to reset all stats (with confirmation — briefly flash "RESET?" before clearing).

**Files to modify:**
- `gamer.dart` — Stats tracking, stats overlay state, high score detection
- `status_panel.dart` — Stats display rendering, high score flash
- New `stats_manager.dart` — JSON persistence for stats

---

### Summary of All Enhancements

| # | Enhancement | Complexity | Impact |
|---|------------|------------|--------|
| 1 | Hold Piece | Low-Medium | High — essential modern Tetris feature |
| 2 | Ghost Piece | Low | High — critical for accurate play |
| 3 | T-Spin & Advanced Scoring | Medium-High | High — competitive depth |
| 4 | Wall Kick (SRS) | Medium | High — standard modern rotation |
| 5 | Game Modes | Medium | High — variety & replayability |
| 6 | Combo System | Low | Medium — reward consistency |
| 7 | Visual Polish | Medium | Medium — game feel & satisfaction |
| 8 | Statistics & Personal Best | Medium | Medium — retention & goals |

**Recommended implementation order:** 2 → 1 → 4 → 3 → 6 → 5 → 7 → 8

Start with ghost piece (instant playability improvement), then hold piece (modern standard), then wall kicks (enables T-Spin setups), then T-Spin scoring (rewards skill), then combos (incremental depth). Game modes add content variety. Visual polish and stats are finishing touches.

All enhancements use only the existing `material.png` sprite atlas, 6 audio files, and Flutter/Dart's Canvas, CustomPainter, and animation APIs. No external assets required.

---

Built with Tahsan | [GitHub](https://github.com/tahsan0619)
