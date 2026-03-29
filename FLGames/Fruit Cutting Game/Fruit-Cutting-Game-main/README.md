# Fruit Cutting Game - Built with Tahsan

<img src="assets/icons/fruit_cutting_logo.png" height="80px" alt="game logo"/>

An addictive arcade-style fruit-cutting game built with Flutter and the Flame game engine. Swipe to slice flying fruits, dodge bombs, and conquer three difficulty modes across multiple levels.

**GitHub**: [tahsan0619](https://github.com/tahsan0619)

---

## Overview

Fruit Cutting Game is a cross-platform (Android, iOS, Web) arcade game where players swipe to cut fruits as they launch upward from the bottom of the screen. The game features physics-based fruit trajectories, angle-aware slicing that splits fruits into halves, three difficulty modes (Easy, Medium, Hard) each with 3 levels of increasing intensity, bomb hazards, a 3-miss tolerance system, and background music with slicing sound effects.

### Current Tech Stack

- **Flutter** — Cross-platform UI framework
- **Flame v1.21.0** — 2D game engine (SpriteComponent, RouterComponent, ParallaxComponent, TextComponent, DragCallbacks, TapCallbacks)
- **flame_audio** — Background music (OGG) and sound effects (MP3)
- **url_launcher** — External link handling
- **intl** — Internationalization support
- **path_provider** — File system access for screenshots

### Current Assets

**Fruits (8):** Apple, Banana, Cherry, Kiwi, Orange, Peach, Pineapple, Watermelon
**Hazards (3):** Bomb, Flame, Flutter icon
**Audio:** Background music (`Aylex-Off-Road.ogg`), slice SFX (`bush-cut.mp3`, `sword-cut-type.mp3`)
**Fonts:** Insanibu (bold), Insanibc (bold condensed), Soft Marshmallow
**UI:** Parallax background, fruit cutting logo, Flutter icon

### Current Game Modes

| Level | Easy (fruits) | Medium (fruits) | Hard (fruits) |
|-------|---------------|-----------------|---------------|
| 1     | 15            | 20              | 30            |
| 2     | 20            | 30              | 40            |
| 3     | 30            | 40              | 60            |

**Spawn intervals** decrease from 1.5s (Easy L1) down to 0.5s (Hard L3).

---

## Enhancement Plan

The following plan uses only existing assets (the 8 fruits, 3 hazards, current audio, current fonts) plus Flutter's built-in drawing capabilities (Canvas, Paint, CustomPainter) and Flame's particle system, effects, and component framework. No external asset downloads required.

---

### 1. Combo System & Score Multipliers

**Goal:** Reward rapid, consecutive cuts with escalating point multipliers. This is the single biggest gameplay depth improvement.

**Implementation:**

- **Combo Counter**: Track consecutive successful cuts within a rolling 2-second window. Each cut resets the timer. If the timer expires or a fruit is missed, the combo resets to 0.
- **Multiplier Tiers**:
  - 1-4 cuts: 1x (normal)
  - 5-9 cuts: 2x multiplier
  - 10-14 cuts: 3x multiplier
  - 15-19 cuts: 5x multiplier
  - 20+ cuts: 8x multiplier
- **Visual Feedback**: Use Flame's `TextComponent` with scaling effects to display the current multiplier (e.g., "x3!") near the cut location. Use Canvas color tinting — white (1x), yellow (2x), orange (3x), red (5x), pulsing magenta (8x).
- **Combo Counter HUD**: Add a persistent combo counter in the top-center using the Marshmallow font, with a shrinking circular timer arc drawn via `Canvas.drawArc()` showing time remaining before combo drops.
- **Multi-Slice Bonus**: Already partially supported (fruits can be cut multiple times). Enhance this: if a player cuts 3+ fruits in a single swipe, award a "Frenzy" bonus of +5 points per fruit in the combo.

**Files to modify:**
- `main_router_game.dart` — Add combo state (counter, timer, multiplier)
- `game.dart` — Hook cuts into combo tracking
- `fruit_component.dart` — Report cuts to combo system
- New `combo_display.dart` component — HUD overlay for combo counter

---

### 2. Fruit-Specific Scoring & Weighted Spawning

**Goal:** Make each fruit type feel distinct with different point values and spawn frequencies.

**Implementation:**

- **Point Values** (update `FruitModel` to include `basePoints`):
  - Cherry: 3 pts (small, fast — hardest to hit)
  - Kiwi: 2 pts
  - Apple, Orange, Peach: 1 pt (standard)
  - Banana: 1 pt
  - Pineapple: 2 pts (larger target but less common)
  - Watermelon: 4 pts (rare, large, slow arc — big reward)
- **Spawn Weights**: Adjust spawn probability per level. Early levels favor common fruits (apple, orange, banana). Later levels increase rare fruits (watermelon, cherry) and bombs.
- **Weighted Spawn Table** per level stored as a `Map<int, List<double>>` of fruit index to probability weight.
- **Visual Size Variation**: Scale the `SpriteComponent` size based on fruit type — cherry at 0.7x, watermelon at 1.4x of the baseline 50px. This is cosmetic only using existing sprites.

**Files to modify:**
- `fruit_model.dart` — Add `basePoints` and `sizeMultiplier` fields
- `main_router_game.dart` — Update fruit list with new properties
- `game.dart` — Use weighted random selection for spawning

---

### 3. Power-Up Fruits (Special Effects)

**Goal:** Introduce special power-up effects triggered by specific fruit types, using only visual tinting on existing sprites.

**Implementation:**

- **Freeze Time (Watermelon)**: 15% chance a watermelon spawns with a blue tint overlay (use `Paint` with `BlendMode.srcATop` and a semi-transparent blue). When cut, all fruits on screen slow to 0.3x speed for 3 seconds. Apply via `SpeedEffectController` on active fruit components.
- **Score Burst (Pineapple)**: 10% chance a pineapple spawns with a golden glow (yellow tint + `Canvas.drawCircle` halo). When cut, awards 10 bonus points instantly. Use Flame's `ParticleSystemComponent` with `CircleParticle` to create a gold sparkle burst.
- **Shield (Cherry)**: 10% chance a cherry spawns with a green tint. When cut, forgives the next missed fruit (reduces mistake counter by 1, minimum 0).
- **Visual Indicators**: Power-up fruits pulse gently using `ScaleEffect` oscillation (0.95x to 1.05x over 0.5s) so players can identify them.
- **Spawn Logic**: Power-ups only appear in Level 2+ to keep Level 1 as a learning/warm-up phase.

**Files to modify:**
- `fruit_model.dart` — Add `isPowerUp` and `powerUpType` enum
- `fruit_component.dart` — Apply tint rendering and pulse effect
- `game.dart` — Handle power-up activation on cut

---

### 4. Progressive Difficulty & Endless Mode

**Goal:** Add a 4th game mode — Endless — and make the existing 3 modes more granular.

**Implementation:**

- **Endless Mode**: Fruits spawn indefinitely with gradually increasing speed. Spawn interval starts at 1.5s and decreases by 0.02s every 10 fruits, flooring at 0.3s. Bomb frequency increases from 10% to 30% over time. Game ends on 3 misses or 1 bomb hit. Score is tracked as a personal best.
- **Mode Selector Update**: The existing `InteractiveButtonComponent` cycles Easy → Medium → Hard → Endless. Assign a 4th icon (use the existing `flame.png` asset with an orange tint to represent Endless/Fire mode).
- **Dynamic Difficulty in Existing Modes**: Within each level, increase bomb frequency by 5% for every 10 fruits spawned. This makes the tail end of each level more tense.
- **Bonus Levels**: Between Level 2 and Level 3, insert a "Bonus Round" — 10 seconds, fruits only (no bombs), 2x base points. Use the existing level transition countdown screen with modified text.

**Files to modify:**
- `main_router_game.dart` — Add Endless mode constant, update mode cycling
- `game.dart` — Implement endless spawn loop and dynamic bomb scaling
- `home.dart` — Update mode selector with 4th option
- `interactive_button_component.dart` — Support 4 modes

---

### 5. Visual Juice & Particle Effects

**Goal:** Make every cut feel satisfying with particle effects, screen shake, and trail improvements — all rendered via Canvas/Flame primitives.

**Implementation:**

- **Fruit Splash Particles**: On every cut, spawn 8-12 `CircleParticle` instances with the fruit's dominant color (hardcode a `Color` per fruit type). Particles should have random velocity, gravity, and fade-out over 0.5s using `AcceleratedParticle` and `FadingParticle`.
- **Screen Shake on Bomb**: When a bomb is accidentally cut, shake the camera by applying a rapid `MoveEffect` oscillation (±5px, 4 cycles, 0.3s duration) to the game's camera component.
- **Improved Slice Trail**: The existing desktop trail (`SliceTrail`) draws a line. Enhance it: draw a gradient from white-center to transparent-edge using `Paint` with `MaskFilter.blur`. Add a secondary thinner trail 2px wide in the fruit's color.
- **Background Pulse on Multiplier**: When combo multiplier increases, briefly flash the `ParallaxComponent` brightness by overlaying a white `RectangleComponent` with opacity animation (0 → 0.15 → 0 over 0.2s).
- **Level Transition Animation**: Between levels, use a `ScaleEffect` zoom-out on all remaining components and a `TextComponent` "Level X Complete!" with a bounce-in scale effect (0 → 1.1 → 1.0).
- **Cut Fruit Rotation**: When a fruit splits into halves, add `RotateEffect` to each half — one clockwise, one counter-clockwise — as they fall. Already partially supported, enhance the rotation speed.

**Files to modify:**
- `fruit_component.dart` — Add particle spawning on cut, enhance half-fruit rotation
- `game.dart` — Add screen shake, background pulse, level transition effects
- New `fruit_particles.dart` — Particle color mapping and burst factory
- `slice_trail.dart` — Enhanced gradient rendering

---

### 6. Statistics & Personal Bests

**Goal:** Give players persistent stats that motivate replayability, using `shared_preferences` (already available via path_provider patterns) or simple file I/O.

**Implementation:**

- **Tracked Stats** (store as JSON via `path_provider`):
  - Total fruits cut (lifetime)
  - Total games played
  - Best score per mode (Easy, Medium, Hard, Endless)
  - Best combo streak
  - Total bombs hit
  - Fastest victory time per mode
  - Fruits cut per type (8 counters)
- **Stats Screen**: New route `stats` accessible from the home screen via a button. Display stats in a scrollable list using `TextComponent` with the Insanibu font. Use Canvas-drawn bar charts for fruit-type distribution (8 horizontal bars, each colored to match the fruit).
- **Post-Game Summary**: After game over or victory, show a brief summary overlay: score, combo max, accuracy (fruits cut / total spawned), time taken. Use existing `PaintDecorator` blur overlay pattern from `game_pause.dart`.
- **New Personal Best Indicator**: If player beats their best score, display "NEW BEST!" using `ScaleEffect` bounce and rotating `TextComponent`.

**Files to modify:**
- New `stats_manager.dart` — Load/save stats JSON
- New `stats_screen.dart` — Stats display route
- `game_over.dart` / `game_victory.dart` — Show post-game summary
- `home.dart` — Add stats button
- `app_router.dart` — Register stats route

---

### 7. Improved HUD & UI Polish

**Goal:** Make the in-game HUD more informative and the menus more polished using existing fonts and Canvas drawing.

**Implementation:**

- **Animated Score Counter**: Instead of instantly updating the score text, lerp the displayed value toward the actual score over 0.3s for a "counting up" effect. Override `update()` in the score `TextComponent`.
- **Life Icons**: Replace the text-based mistake counter with 3 heart icons drawn via `Canvas.drawPath()` (heart shape path). Filled red = remaining, outline only = lost. When a life is lost, play a shrink + fade animation.
- **Pause Menu Redesign**: Add "Restart" and "Home" buttons alongside the existing Resume. Use the `RoundedButton` component already built. Add a semi-transparent dark overlay with blur (already implemented — extend it).
- **Home Screen Polish**: Add a gentle floating animation to the fruit logo using `MoveEffect` (up/down 5px over 2s, infinite repeat). Add a "tap anywhere to start" pulsing text under the Play button.
- **Level Progress Bar**: During gameplay, show a thin horizontal bar at the top of the screen indicating how many fruits have been spawned out of the total for the current level. Draw with `Canvas.drawRRect` — background gray, fill green, width proportional to progress.
- **Mode Badge**: On the game screen, show the current mode as a colored badge (green=Easy, yellow=Medium, red=Hard, orange=Endless) using a rounded rectangle drawn on Canvas with text inside.

**Files to modify:**
- `game.dart` — Add progress bar, animated score, life icons
- `game_pause.dart` — Add restart/home buttons
- `home.dart` — Floating logo, pulsing text
- `score_display.dart` — Animated lerp counter

---

### 8. Audio Enhancements

**Goal:** Make audio more dynamic using only the existing audio files and Flame's audio API.

**Implementation:**

- **Pitch Variation on Cut**: Randomly vary the playback rate of slice SFX between 0.8x and 1.2x using `FlameAudio.play()` with pitch parameter. This prevents repetitive sound fatigue.
- **Combo Sound Escalation**: As combo count increases, slightly increase the pitch of slice sounds (1.0x at combo 1, up to 1.5x at combo 20+). Creates an exciting escalation feel.
- **Volume Duck on Pause**: When game pauses, fade background music volume from 0.3 to 0.05 over 0.5s. Resume fades back up.
- **Bomb Impact**: On bomb hit, set BGM volume to 0 for 0.5s, then fade back in. The sudden silence + explosion screen shake creates a dramatic failure moment.
- **Victory Fanfare**: On game victory, stop the background music and play the slice SFX 5 times rapidly with ascending pitch (1.0x, 1.2x, 1.4x, 1.6x, 1.8x) — a makeshift celebratory jingle using existing assets.

**Files to modify:**
- `main_router_game.dart` — Audio helper methods for pitch/volume control
- `fruit_component.dart` — Combo-aware pitch on cut
- `game_pause.dart` — Volume ducking
- `game_victory.dart` — Victory jingle sequence

---

### Summary of All Enhancements

| # | Enhancement | Complexity | Impact |
|---|------------|------------|--------|
| 1 | Combo System & Score Multipliers | Medium | High — core gameplay depth |
| 2 | Fruit-Specific Scoring | Low | Medium — variety & strategy |
| 3 | Power-Up Fruits | Medium | High — excitement & surprise |
| 4 | Endless Mode & Progressive Difficulty | Medium | High — replayability |
| 5 | Visual Juice & Particles | Medium | High — game feel |
| 6 | Statistics & Personal Bests | Medium | Medium — retention |
| 7 | HUD & UI Polish | Low-Medium | Medium — professional feel |
| 8 | Audio Enhancements | Low | Medium — immersion |

**Recommended implementation order:** 1 → 2 → 5 → 7 → 3 → 4 → 8 → 6

Start with the combo system (it transforms the core loop), then scoring variety, then visual polish to make existing mechanics feel better. Power-ups and endless mode add content. Audio and stats are finishing touches.

All enhancements build on the existing Flame component architecture, use the same 8 fruit sprites + 3 hazard sprites + 2 audio files + 2 fonts, and draw additional visuals using Flutter/Flame's Canvas, Particles, and Effects APIs.

---

Built with Tahsan | [GitHub](https://github.com/tahsan0619)
