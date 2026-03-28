# Football Career Game — Documentation Index

## Project Overview
A football management simulation game built with Flutter (Dart).
6 game modes, offline-first, full career progression, realistic simulation.

---

## Documentation Files

### Architecture
| File | Description |
|------|-------------|
| [docs/01_ARCHITECTURE_OVERVIEW.md](docs/01_ARCHITECTURE_OVERVIEW.md) | High-level architecture, tech stack, design principles, game loop, save system |

### Core Systems
| File | Description |
|------|-------------|
| [docs/systems/COMPETITION_SYSTEM.md](docs/systems/COMPETITION_SYSTEM.md) | Leagues, cups, continental competitions, calendar, fixtures, standings, draws, progression |
| [docs/systems/PLAYER_AND_MATCH_ENGINE.md](docs/systems/PLAYER_AND_MATCH_ENGINE.md) | Player attributes, match simulation engine, tactics, ratings, injuries, cards |
| [docs/systems/GAME_MODES.md](docs/systems/GAME_MODES.md) | All 6 game modes: Club Career, National Team, AI Manager, Challenge, Legends, Online |
| [docs/systems/ECONOMY_AND_CURRENCY.md](docs/systems/ECONOMY_AND_CURRENCY.md) | Revenue, expenses, transfers, contracts, valuations, facilities, sponsorships |
| [docs/systems/TRAINING_SCOUTING_YOUTH.md](docs/systems/TRAINING_SCOUTING_YOUTH.md) | Training system, scouting, youth academy, morale, press conferences, awards |

### Data Models
| File | Description |
|------|-------------|
| [docs/models/DATA_MODELS.md](docs/models/DATA_MODELS.md) | Complete Dart data models: Player, Club, League, Match, Transfer, Calendar, News, all enums |

### UI/UX & Project Structure
| File | Description |
|------|-------------|
| [docs/FLUTTER_PROJECT_STRUCTURE.md](docs/FLUTTER_PROJECT_STRUCTURE.md) | Full folder layout, dependencies (pubspec.yaml), clean architecture layers, initialization, testing strategy |
| [docs/flows/UI_UX_FLOWS.md](docs/flows/UI_UX_FLOWS.md) | Complete screen map, wireframes for all screens, navigation, design system, component library |

---

## How to Use This Documentation

### Starting Development (Recommended Order)
1. **Read** `01_ARCHITECTURE_OVERVIEW.md` — understand the big picture
2. **Set up** Flutter project using `FLUTTER_PROJECT_STRUCTURE.md`
3. **Implement** data models from `DATA_MODELS.md` (foundation everything builds on)
4. **Build** the match engine from `PLAYER_AND_MATCH_ENGINE.md` (core gameplay)
5. **Add** competition logic from `COMPETITION_SYSTEM.md`
6. **Add** economy from `ECONOMY_AND_CURRENCY.md`
7. **Add** training/scouting from `TRAINING_SCOUTING_YOUTH.md`
8. **Build** game modes one at a time from `GAME_MODES.md` (start with Club Career)
9. **Build** UI screens following `UI_UX_FLOWS.md`

### Feeding to Copilot
When starting a new coding session, share the relevant MD file(s) for context.
For example:
- Building match simulation? → Share `PLAYER_AND_MATCH_ENGINE.md`
- Building transfer screen? → Share `ECONOMY_AND_CURRENCY.md` + `UI_UX_FLOWS.md`
- Setting up the project? → Share `FLUTTER_PROJECT_STRUCTURE.md`

---

## What You Need to Create (Not Included)

### Original Assets (create your own)
- Team logos (use a logo generator or design tool)
- Player face images (use AI-generated faces or silhouettes)
- Kit designs (simple colored templates)
- Country flags (public domain, freely available)
- Stadium illustrations
- UI icons (use icon packs like Material Icons, Phosphor, etc.)
- Sound effects (freesound.org, mixkit.co — free with attribution)
- Background music (incompetech.com, free with attribution)

### Game Data (create your own)
- Fictional team names, player names (use name generators per nationality)
- League structures per country (base on real structures, change names)
- Competition formats
- Starting player attribute distributions

### Tip for Fictional Data
Use fictional but realistic-sounding names:
- Instead of "Manchester United" → "Red Thorns FC" 
- Instead of "Lionel Messi" → Use country-appropriate randomly generated names
- League structures can mirror real ones (20-team league, relegation system)
  since game mechanics/rules are not copyrightable

---

## Total Documentation Coverage

| System | Covered |
|--------|---------|
| Architecture & Tech Stack | ✅ |
| Match Simulation Engine | ✅ |
| Player Attributes & Ratings | ✅ |
| Tactics & Formations | ✅ |
| Competition (League/Cup/Continental) | ✅ |
| Calendar & Scheduling | ✅ |
| Standings & Progression | ✅ |
| Transfer Market & Negotiations | ✅ |
| Player Valuation | ✅ |
| Contract System | ✅ |
| Financial Management | ✅ |
| Stadium & Facility Upgrades | ✅ |
| Sponsorship System | ✅ |
| Training System | ✅ |
| Player Development & Aging | ✅ |
| Injury System | ✅ |
| Scouting System | ✅ |
| Youth Academy | ✅ |
| Morale & Player Happiness | ✅ |
| Press Conferences | ✅ |
| Awards & Records | ✅ |
| 6 Game Modes | ✅ |
| Manager Reputation & Career | ✅ |
| Board Objectives & Sacking | ✅ |
| AI Manager Decisions | ✅ |
| Save/Load System | ✅ |
| All Data Models (Dart) | ✅ |
| Flutter Project Structure | ✅ |
| Dependencies (pubspec.yaml) | ✅ |
| All UI Screens & Wireframes | ✅ |
| Navigation Flow | ✅ |
| Design System (Colors/Type/Components) | ✅ |
| Testing Strategy | ✅ |
