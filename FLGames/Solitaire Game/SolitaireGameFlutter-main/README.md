# Solitaire Game - Built with Tahsan

A classic Klondike Solitaire game built with Flutter and the Flame game engine. Every element — card rendering, sprite extraction, drag-and-drop — is handcrafted with Canvas drawing and custom components.

**GitHub**: [tahsan0619](https://github.com/tahsan0619)

---

## Overview

This is a fully functional Klondike Solitaire implementation rendered entirely through Flame's component system and Flutter Canvas. Cards are drawn from a master sprite sheet (`cards-sprites.png`) with custom coordinate extraction. The game features 7 tableau piles, 4 foundation piles, a stock/waste system with unlimited refills, full drag-and-drop with multi-card cascade movement, and a win detection system.

### Current Tech Stack

- **Flutter** — Cross-platform UI framework
- **Flame v1.1.1** — 2D game engine (PositionComponent, DragCallbacks, TapCallbacks, Sprite)
- **cupertino_icons** — iOS-style icons

### Current Assets

- **cards-sprites.png** — Master sprite sheet with all 52 card faces, rank graphics, suit symbols, and face card artwork
- **reload.png** — 32x32 refill button icon
- **Card rendering**: Custom Canvas-drawn fronts (black bg, yellow/blue borders by suit color, corner ranks, center pip layouts for A-10, gallery sprites for J/Q/K) and backs (brown bg, gold/orange borders, Flame logo)

### Current Game Rules

- **Pile (Tableau)**: Cards stack in descending rank, alternating colors (Red 5 on Black 6)
- **Foundation**: Cards stack by suit in ascending order starting from Ace (A, 2, 3...K)
- **Stock → Waste**: Click to flip one card at a time
- **Refill**: Unlimited cycles — waste cards return to stock in reversed order
- **Win**: All 4 foundations filled with 13 cards each

---

## Enhancement Plan

The following plan uses only the existing sprite sheet, reload icon, and Flame/Flutter's built-in drawing APIs (Canvas, Paint, Effects, Particles). No external asset downloads required.

---

### 1. Scoring System

**Goal:** Add a proper scoring system that rewards efficient play and penalizes wasteful moves.

**Implementation:**

- **Point Awards**:
  - Waste → Pile: +5 points
  - Waste → Foundation: +10 points
  - Pile → Foundation: +10 points
  - Revealing a face-down pile card: +5 points
  - Foundation → Pile: -15 points (voluntary move back)
- **Stock Cycle Penalty**: First cycle through stock is free. Each additional stock refill cycle deducts -20 points. This incentivizes thoughtful play.
- **Time Bonus**: On victory, award bonus points = max(0, 5000 - (elapsedSeconds × 5)). Fast wins get rewarded.
- **Score Display**: Add a `TextComponent` in the top-right corner using Canvas-drawn text (Flame's built-in `TextPaint`). Update on every scoring event. Animate score changes with a brief scale pulse effect (1.0 → 1.3 → 1.0 over 0.3s).
- **Score State**: Store `int score`, `int stockCycles`, `double elapsedTime` in the `CardsGame` class. Reset on `initiateGame()`.

**Files to modify:**
- `main.dart` — Add score state, scoring methods, score HUD component
- `card_for_game.dart` — Report drop events with source/destination info

---

### 2. Move Counter & Undo System

**Goal:** Track all moves and allow players to undo mistakes, which is essential for a proper solitaire experience.

**Implementation:**

- **Move History Stack**: Create a `List<MoveRecord>` where each `MoveRecord` stores: source component (pile/stock/waste/foundation), destination component, card(s) moved, whether a face-down card was revealed, and score change.
- **Undo Button**: Draw a 30x30 button (same style as the refill button) using Canvas — a curved arrow drawn with `Path` and `Canvas.drawPath()`. Position it next to the refill button. Tap to pop the last `MoveRecord` and reverse the action.
- **Move Counter Display**: Show total moves as a `TextComponent` next to the score. Format: "Moves: 42".
- **Undo Limit**: Allow unlimited undos but deduct -5 points per undo to discourage overuse.
- **Undo Animation**: When undoing, smoothly animate the card(s) from current position back to previous position using `MoveEffect` over 0.2s instead of instant teleport.

**Files to modify:**
- `main.dart` — Add move history list, undo method, undo button component
- `card_for_game.dart` — Push `MoveRecord` on every successful move
- New `move_record.dart` model — Store move details

---

### 3. Hint System

**Goal:** Help players who are stuck by highlighting a valid move.

**Implementation:**

- **Hint Detection Algorithm**:
  1. Scan all face-up pile cards and waste card
  2. For each, check if it can legally attach to any foundation (prioritize) or any other pile
  3. Return the first valid move found as a card + destination pair
- **Hint Button**: Draw a 30x30 lightbulb icon using Canvas `Path` (simple bulb shape with lines for rays). Position next to the undo button.
- **Hint Visualization**: When tapped, draw a pulsing yellow highlight border around the source card and a pulsing green highlight border around the destination pile/foundation. Use `ColorEffect` or an overlay `RectangleComponent` with opacity animation (0 → 0.6 → 0 over 1.5s, 2 cycles).
- **Hint Cost**: Each hint deducts -10 points from score. Display a brief "-10" text at the hint button location.
- **No Hint Available**: If no valid move exists, flash the hint button red briefly. If no moves remain and stock is empty, show a "No moves available" text overlay suggesting restart.

**Files to modify:**
- `main.dart` — Add hint detection logic, hint button, highlight rendering
- `pile.dart` / `foundation.dart` — Add highlight state for visual feedback

---

### 4. Card Animations & Visual Polish

**Goal:** Transform the static card movements into smooth, satisfying animations using Flame's built-in Effects system.

**Implementation:**

- **Deal Animation**: On `initiateGame()`, instead of instantly placing all cards, animate them sequentially. Each card slides from the stock position to its pile position using `MoveEffect` with 0.1s stagger delay. Total deal animation takes ~2.5s for 28 pile cards. Face-up cards flip at the end with a scale-X squish (1.0 → 0.0 → 1.0, changing face-down to face-up at the midpoint).
- **Foundation Auto-Complete**: When all remaining cards are face-up (no hidden pile cards remain), automatically animate cards to foundations one by one. Each card flies to its foundation with a `MoveEffect` curve (Curves.easeInOut) over 0.15s. This is the "waterfall" effect players love.
- **Card Flip Effect**: When a face-down card is revealed (after removing the card above it), animate with horizontal scale: `ScaleEffect` from (1,1) → (0,1) → (1,1) over 0.3s, switching sprite at midpoint.
- **Snap-to-Position**: On valid drop, smoothly lerp the card from drop position to the exact pile position over 0.1s using `MoveEffect`.
- **Invalid Drop Bounce**: On invalid drop, animate card back to origin with a `MoveEffect` using `CurvedEffectController(Curves.elasticOut)` for a rubber-band feel.
- **Win Celebration**: On victory, before showing the alert, run a cascade animation: all 52 cards fly off foundations and "rain" down the screen using gravity-based movement (random initial horizontal velocity, constant downward acceleration). Draw trails using Flame's `TrailComponent` or a custom particle behind each card.

**Files to modify:**
- `main.dart` — Deal animation sequence, auto-complete logic, win celebration
- `card_for_game.dart` — Flip animation, snap effect, bounce-back effect

---

### 5. Timer & Game Statistics

**Goal:** Add a timer to the current game and persistent statistics across sessions.

**Implementation:**

- **In-Game Timer**: Display elapsed time as "MM:SS" in the top area using `TextPaint`. Update every second via Flame's `update(dt)` method with an accumulated delta. Pause on win. Format with leading zeros.
- **Stats Persistence**: Use a simple JSON file via `dart:io` File (or `shared_preferences` if added). Store:
  - Total games started
  - Total games won
  - Best score (with time and moves)
  - Win percentage
  - Average completion time
  - Fastest completion time
  - Current win streak / Best win streak
  - Total cards moved (lifetime)
- **Stats Screen**: Create a new game state (not a route since this game doesn't use RouterComponent). Use a `ClickableView` overlay pattern already in the project. Draw a centered panel (500x350) with Canvas — dark background with gold border matching card back aesthetic. List stats with `TextPaint` in two columns (label : value).
- **Stats Button**: A 30x30 bar-chart icon drawn via Canvas (3 vertical bars of different heights). Position near the top-right.
- **New Game Confirmation**: When clicking refill/restart, show a "Start New Game?" confirmation using the existing `ClickableView` + alert pattern. Prevents accidental restarts.

**Files to modify:**
- `main.dart` — Timer logic, stats button, stats overlay
- New `stats_manager.dart` — JSON save/load for persistent stats
- `alert_game_won.dart` — Show final stats (score, time, moves) on win

---

### 6. Multiple Draw Modes & Difficulty

**Goal:** Add the classic "Draw 1" vs "Draw 3" mode and a Vegas scoring variant.

**Implementation:**

- **Draw 3 Mode**: Instead of revealing 1 stock card at a time, reveal 3 (fanning them slightly in the waste area with 15px horizontal offset). Only the top card is draggable. When top card is played, the next becomes active. This is standard in competitive solitaire.
- **Waste Fan Display**: Show up to 3 cards in the waste area with staggered positions: card[0] at waste.x, card[1] at waste.x + 15, card[2] at waste.x + 30. Only card[2] (topmost) is draggable.
- **Mode Selection**: Before game starts, show a simple overlay with two options drawn as Canvas rectangles: "Draw 1" and "Draw 3". Store selection in game state.
- **Vegas Scoring** (optional mode): Start with -$52 (buying the deck). Each card to foundation earns +$5. Stock can only be cycled once in Draw 1 mode or 3 times in Draw 3 mode. This creates real stakes.
- **Mode Indicator**: Display current mode ("Draw 1" / "Draw 3") as small text in the top area.

**Files to modify:**
- `main.dart` — Mode selection overlay, modified stock-to-waste logic for Draw 3
- `stock.dart` / `waste.dart` — Support for 3-card waste fan display
- `card_for_game.dart` — Waste card layering for Draw 3

---

### 7. Auto-Move & Double-Tap to Foundation

**Goal:** Quality-of-life features that reduce tedium in the endgame.

**Implementation:**

- **Double-Tap to Foundation**: When a player double-taps (or long-presses) a face-up card, automatically check if it can go to a foundation. If yes, animate it there directly. This saves dragging for obvious moves. Implement via `TapCallbacks` — track tap timestamps, if two taps within 300ms on same card, trigger auto-foundation.
- **Auto-Complete Detection**: After every move, check if all cards in all piles are face-up (no hidden cards remaining). If so, display a "Auto Complete?" prompt using the `ClickableView` pattern. On confirm, rapidly move all cards to foundations in correct order (Aces first, then 2s, etc.) with 0.1s stagger delay.
- **Waste Auto-Play**: If the waste top card can go directly to a foundation and the foundation needs it next in sequence, subtly pulse the waste card's border to indicate it's playable.
- **Smart Card Return**: When a drag is cancelled (invalid move), if the card originated from waste, return it to waste position (not just any pile). Track the source component in the drag start callback.

**Files to modify:**
- `card_for_game.dart` — Double-tap detection, smart return tracking
- `main.dart` — Auto-complete check, foundation auto-move sequence

---

### 8. Visual Theme & Background

**Goal:** Improve the visual atmosphere using only Canvas drawing.

**Implementation:**

- **Felt Table Background**: Replace the solid purple fill with a textured look. Draw a dark green base (0xff0B6623), then overlay with subtle noise using hundreds of tiny `Canvas.drawCircle()` calls with slightly varied green shades and very low opacity (0.02-0.05). This simulates felt texture without any image assets.
- **Card Shadow**: Add a subtle drop shadow behind each card during drag. Draw a slightly larger, offset (2px down, 2px right) dark rectangle with `MaskFilter.blur(BlurStyle.normal, 3)` behind the card in its `render()` method. Only visible during drag (check `isDragging` state).
- **Foundation Suit Indicators**: Draw the target suit symbol (♥, ♦, ♣, ♠) faintly inside each empty foundation area using `TextPaint` with 0.15 opacity. Helps players see which suit goes where.
- **Pile Number Labels**: Draw small "1" through "7" beneath each pile using `TextPaint` with low opacity. Useful for orientation.
- **Card Highlight on Hover** (Desktop): On mouse hover (not drag), draw a thin white border around the card. Implement via `HoverCallbacks` mixin on the Cards class.
- **Win Screen Redesign**: Replace the basic light blue rectangle with a more polished overlay: dark semi-transparent full-screen backdrop + centered gold-bordered panel (matching card back colors), with "You Win!" text, score, time, moves, and "New Game" button.

**Files to modify:**
- `background_main.dart` — Felt texture rendering
- `card_for_game.dart` — Drag shadow, hover highlight
- `foundation.dart` — Suit indicator in empty state
- `pile.dart` — Pile number label
- `alert_game_won.dart` — Redesigned win overlay

---

### Summary of All Enhancements

| # | Enhancement | Complexity | Impact |
|---|------------|------------|--------|
| 1 | Scoring System | Low | High — gives purpose to every move |
| 2 | Move Counter & Undo | Medium | High — essential for real solitaire |
| 3 | Hint System | Medium | Medium — helps stuck players |
| 4 | Card Animations | Medium | High — transforms game feel |
| 5 | Timer & Statistics | Medium | Medium — retention & replayability |
| 6 | Draw Modes & Difficulty | Medium | High — classic solitaire variants |
| 7 | Auto-Move & Double-Tap | Low-Medium | Medium — quality of life |
| 8 | Visual Theme & Background | Low-Medium | Medium — professional appearance |

**Recommended implementation order:** 1 → 4 → 2 → 7 → 8 → 3 → 6 → 5

Start with scoring (gives meaning to play), then animations (makes it feel alive), then undo (core solitaire feature), then quality-of-life shortcuts. Visual theme and hints polish the experience. Draw modes and stats add depth for replayability.

All enhancements use only the existing `cards-sprites.png` sprite sheet, `reload.png` icon, and Flame/Flutter's Canvas drawing, Effects, and component APIs. No external assets required.

---

Built with Tahsan | [GitHub](https://github.com/tahsan0619)
