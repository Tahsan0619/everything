# Football Career Game — Architecture Overview

## 1. Project Vision

A football management simulation game built with Flutter (Dart) targeting Android & iOS.
The player takes on roles as a club manager, national team manager, or AI-assisted strategist
across multiple game modes. The game is **offline-first** with optional cloud save.

---

## 2. High-Level Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                    │
│  (Flutter Widgets, Screens, Animations, UI Components)  │
├─────────────────────────────────────────────────────────┤
│                    STATE MANAGEMENT                      │
│  (Riverpod / Bloc — Game State, UI State, Navigation)   │
├─────────────────────────────────────────────────────────┤
│                    GAME ENGINE LAYER                     │
│  Match Simulation │ Player AI │ Transfer │ Competition   │
│  Training System  │ Finance   │ Scouting │ Progression   │
├─────────────────────────────────────────────────────────┤
│                    DOMAIN / CORE LAYER                   │
│  Data Models │ Business Rules │ Validators │ Constants   │
├─────────────────────────────────────────────────────────┤
│                    DATA / PERSISTENCE                    │
│  SQLite (Drift) │ SharedPrefs │ JSON Assets │ Hive       │
├─────────────────────────────────────────────────────────┤
│                    PLATFORM / SERVICES                   │
│  Ads (Optional) │ IAP │ Notifications │ Cloud Save       │
└─────────────────────────────────────────────────────────┘
```

---

## 3. Core Modules

| Module | Responsibility |
|--------|---------------|
| `core` | Base classes, constants, enums, extensions, utils |
| `models` | All data models (Player, Team, Match, League, etc.) |
| `engine` | Match simulation, AI decisions, stat calculations |
| `competition` | League, cup, tournament, calendar management |
| `transfer` | Transfer market, contracts, negotiations, free agents |
| `training` | Training sessions, player development, youth academy |
| `finance` | Budget, revenue, expenses, sponsorships, wages |
| `scouting` | Player discovery, reports, recommendations |
| `save_system` | Save/load game state, auto-save, multiple slots |
| `localization` | Multi-language support (i18n) |
| `ui` | All screens, widgets, themes, animations |
| `audio` | Sound effects, background music (optional) |

---

## 4. Technology Stack

| Layer | Technology | Purpose |
|-------|-----------|---------|
| Framework | Flutter 3.x | Cross-platform UI |
| Language | Dart | All game logic |
| State Mgmt | Riverpod or Bloc | Reactive state |
| Database | Drift (SQLite) | Structured game data |
| KV Store | Hive or SharedPreferences | Settings, quick-access data |
| Animations | Rive / Lottie | Match animations, UI effects |
| Charts | fl_chart | Statistics visualization |
| Ads (opt.) | google_mobile_ads | Monetization |
| IAP (opt.) | in_app_purchase | Premium features |
| Notifications | flutter_local_notifications | Match reminders |
| Testing | flutter_test, mockito | Unit + widget tests |

---

## 5. Design Principles

1. **Offline-First**: All game logic runs locally. No server required for gameplay.
2. **Data-Driven**: Game rules, team data, player stats loaded from JSON/DB — not hardcoded.
3. **Modular**: Each system is independent. Competition doesn't know about UI. Engine doesn't know about Flutter.
4. **Deterministic Simulation**: Given the same inputs, match simulation produces the same output (seeded RNG).
5. **Separation of Concerns**: Pure Dart for game logic (testable without Flutter), Flutter only for UI.

---

## 6. Startup Flow

```
App Launch
  ├── Initialize Services (DB, Prefs, Audio)
  ├── Load Localization
  ├── Check for Existing Save
  │   ├── Yes → Show "Continue" + "New Game" menu
  │   └── No  → Show "New Game" menu only
  └── Main Menu Screen
       ├── New Game → Game Setup Flow
       ├── Continue → Load Save → Hub Screen
       ├── Settings
       └── Credits
```

---

## 7. Game Loop (Per In-Game Day)

```
advanceDay()
  ├── Process Training Sessions
  ├── Process Player Recovery / Injuries
  ├── Process Transfer Market Updates
  ├── Check Calendar for Today's Events
  │   ├── Match Day? → Run Match Simulation
  │   ├── Transfer Deadline? → Close Transfer Window
  │   ├── Award Ceremony? → Show Awards
  │   └── Season End? → Process End-of-Season
  ├── Update Finance (daily expenses)
  ├── Update Player Morale
  ├── AI Manager Decisions (other teams)
  ├── Generate News/Events
  └── Auto-Save
```

---

## 8. Save System Architecture

```
SaveGame
  ├── metadata.json         (save name, date, version, game-week)
  ├── manager.json          (manager profile, reputation, history)
  ├── teams.db              (all teams, squads, budgets)
  ├── players.db            (all players, stats, contracts)
  ├── competitions.db       (leagues, cups, standings, fixtures)
  ├── transfers.db          (transfer history, market listings)
  ├── calendar.json         (season calendar, events)
  └── settings.json         (difficulty, simulation speed, etc.)
```

Multiple save slots supported. Auto-save after each game week.
