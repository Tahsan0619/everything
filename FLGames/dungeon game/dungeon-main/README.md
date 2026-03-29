# Dungeon World

**Built with Tahsan** | [GitHub: tahsan0619](https://github.com/tahsan0619)

A 2D RPG dungeon exploration game built with Flutter and the Bonfire game engine. Navigate through a dark dungeon, battle enemies (ghosts and goblins), collect magic crystals, and interact with in-game social links.

## Current Features

- Top-down 2D RPG gameplay using the Bonfire engine (built on Flame)
- Playable wizard character with movement and attack animations
- Two enemy types: Ghost (ranged AI) and Goblin (melee AI)
- Collectible crystals (9 color variants) linked to portfolio projects
- Social media link boxes (GitHub, LinkedIn, Instagram, HackerRank, LeetCode, IO)
- NPC dialog system with multi-step conversations
- Tile-based dungeon map with collision detection
- Keyboard and touch controls
- Cross-platform: Android, iOS, Web, Windows, macOS, Linux
- GitHub Pages deployment via CI/CD

---

## Enhancement Plan

### 1. Expanded Dungeon Map & Level System

The current game uses a single dungeon map. Enhance it with multiple interconnected levels:

- **Multiple dungeon floors**: Create 3-5 distinct dungeon floors using Bonfire's `WorldMapByTiled`. Each floor has unique tile layouts, increasing enemy density, and different crystal placements.
- **Floor transitions**: Add staircase/portal decorations that trigger map transitions when the player walks over them. Use Bonfire's `GameComponent` sensors for trigger zones.
- **Progressive difficulty**: Floor 1 has 2 ghosts, Floor 2 has 3 ghosts + 2 goblins, Floor 3 introduces faster enemies with higher damage.
- **Mini-map overlay**: Use a `CustomPainter` widget overlay to render a small mini-map in the corner showing explored areas and crystal locations.

### 2. Combat System Overhaul

The current combat is basic. Build a proper RPG combat loop:

- **Health system**: Add an HP bar for the wizard using a `PositionComponent` overlay. Start with 100 HP. Ghosts deal 10 damage, Goblins deal 20 damage on contact.
- **Attack cooldown**: Implement a cooldown timer (1 second) between attacks using `Timer` from Bonfire. Show a visual cooldown indicator on the player HUD.
- **Knockback effect**: When the player is hit, apply a brief knockback using `MoveEffect` to push the wizard backward.
- **Enemy health bars**: Display a small red bar above each enemy showing their remaining HP. Ghosts have 30 HP, Goblins have 50 HP.
- **Death and respawn**: When HP reaches zero, show a "Game Over" dialog with score (crystals collected) and a "Restart" button that reloads the current floor.

### 3. Crystal Collection & Scoring

Turn crystal collection into a meaningful game mechanic:

- **Score counter**: Add a persistent score HUD in the top-right corner using `TextComponent`. Each crystal awards 10-50 points based on rarity (color).
- **Crystal rarity tiers**: Blue/Green = Common (10 pts), Yellow/Pink = Uncommon (25 pts), Red/Violet/DarkRed = Rare (50 pts).
- **Collection counter**: Show "X/7 Crystals" on the HUD. Collecting all 7 crystals on a floor unlocks the exit to the next floor.
- **Crystal pickup animation**: When a crystal is collected, play a scale-up + fade-out animation using `ScaleEffect` and `OpacityEffect` from Flame.
- **High score persistence**: Save the highest score to local storage using `SharedPreferences` (add as dependency). Display it on the main menu.

### 4. Player Progression & Inventory

Add RPG depth without requiring new art assets:

- **Experience points**: Each enemy kill grants XP (Ghost = 15 XP, Goblin = 30 XP). Use a progress bar on the HUD for XP.
- **Level up**: Every 100 XP, the wizard levels up. Each level increases max HP by 10 and attack damage by 5. Show a "Level Up!" text animation using `TextComponent` with `MoveEffect`.
- **Potion system**: The existing `PotionLife` decoration already exists. Make it restore 25 HP when collected. Limit to 3 potions per floor.
- **Speed boost**: Collecting a special crystal (YellowGreen) temporarily increases movement speed by 1.5x for 10 seconds using a timer.

### 5. Enhanced Enemy AI

The current enemies follow basic patrol/chase patterns. Improve them:

- **Ghost behavior**: Ghosts should patrol in a circular pattern using `MoveAlongThePath`. When the player enters a radius of 5 tiles, they switch to chase mode. Ghosts pass through obstacles (they're ghosts).
- **Goblin behavior**: Goblins patrol a linear path. When they spot the player, they charge at 1.5x speed. They cannot pass through obstacles and should use Bonfire's `A*` pathfinding.
- **Enemy spawn waves**: After clearing all enemies on a floor, spawn a bonus wave of 2 extra enemies for bonus XP. Use `Timer.periodic` to spawn them with a 3-second delay between each.
- **Boss enemy**: On the final floor, spawn a larger Goblin (2x sprite scale using `scale` property) with 200 HP and double damage as a boss fight.

### 6. Visual & Audio Polish

Enhance the game feel using only existing assets and built-in Flutter/Flame capabilities:

- **Screen shake**: On player damage, apply a brief screen shake using `CameraComponent.shake()` from Bonfire.
- **Particle effects**: Use Flame's `ParticleSystemComponent` to spawn small colored particles when crystals are collected or enemies are defeated.
- **Fog of war**: Use a `CustomPainter` with a radial gradient to create a circular light around the wizard with darkness beyond.
- **Torch flicker**: The existing torch decorations can have a subtly animated glow using `OpacityEffect` to oscillate between 0.7 and 1.0 opacity.
- **Background ambient sound**: Use `flame_audio` (already a dependency) to play looping dungeon ambient audio. Add a mute toggle button on the HUD.

### 7. UI & Menu System

The current main screen is minimal. Add proper game menus:

- **Start screen**: A title screen with "Dungeon World" text, "Start Game" and "High Scores" buttons rendered using Flame's `TextComponent` and `TapCallbacks`.
- **Pause menu**: Pressing ESC or a pause button overlays a semi-transparent dark layer with "Resume", "Restart", and "Quit" options.
- **Settings**: Add a simple settings overlay for sound on/off toggle and difficulty selection (Easy/Normal/Hard), which adjusts enemy speed and damage multipliers.
- **Floor transition screen**: When moving between floors, show a brief "Floor 2" text fade-in/fade-out screen using `OpacityEffect`.

---

**Developer**: Tahsan | [github.com/tahsan0619](https://github.com/tahsan0619)
