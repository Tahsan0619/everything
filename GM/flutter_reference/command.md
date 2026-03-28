# COMMAND: Build "True Football National Manager" in Flutter

## YOUR MISSION

You are building a **production-ready Flutter recreation** of the Android game "True Football National Manager" (package: `pl.mkrstudio.truefootballnm`). This folder contains the **complete decompiled source code** (403 Java files, 97,113 lines), **all assets** (images, audio, fonts, databases), **all XML layouts**, and **all string resources** recovered from the original APK.

Your job is to build a **100% feature-complete, pixel-better** Flutter version. The UI must be **more polished, more modern, and more beautiful** than the original while keeping the exact same game mechanics, formulas, and data.

> **CRITICAL**: This is a NATIONAL TEAM football manager game. You manage a COUNTRY's national team (not a club). You pick squads, set tactics, play World Cup qualifiers, continental championships, friendlies, etc. The game has NO transfer market — players are generated and belong to countries.

---

## REFERENCE FOLDER STRUCTURE

```
flutter_reference/
├── command.md                    ← THIS FILE (your instructions)
├── AndroidManifest.xml           ← Original manifest (all activities listed)
├── decompiled_source/            ← 403 Java source files (THE GAME LOGIC)
│   ├── activities/               ← 28 Android Activities (screens)
│   ├── adapters/                 ← 31 list adapters
│   ├── dialogs/                  ← 8 dialog classes
│   ├── enums/                    ← 33 enum types
│   ├── fragments/                ← 3 fragments
│   ├── generators/               ← PlayerGenerator
│   ├── helpers/                  ← 15 helper/utility classes
│   ├── interfaces/               ← 1 interface
│   ├── matchEvents/              ← 46 match event classes
│   ├── objects/                  ← 30+ data model classes
│   │   ├── competitions/         ← 100+ competition subclasses
│   │   └── schedules/            ← Schedule classes
│   ├── views/                    ← 6 custom views
│   ├── R.java                    ← Resource ID mappings
│   └── BuildConfig.java
├── assets/
│   ├── databases/                ← SQLite DBs + CSV + SQL files
│   │   ├── main_database.sqlite  ← Main DB (was disguised as data49.png)
│   │   ├── players.sqlite        ← Player names database
│   │   ├── countries_and_zones11.sqlite
│   │   ├── countries_and_zones2.sqlite
│   │   ├── countries.sql
│   │   ├── countries.txt
│   │   ├── players.csv
│   │   ├── players.txt
│   │   └── teams.csv
│   ├── fonts/                    ← 4 font files
│   │   ├── Aldrich-Regular.ttf   ← Main UI font
│   │   ├── alex.regular.ttf
│   │   ├── Exo-Medium.otf        ← Headlines font
│   │   └── KhmerOS.ttf           ← Khmer language support
│   ├── audio/                    ← 12 sound files
│   │   ├── crowd.mp3             ← Background crowd noise (looping)
│   │   ├── crowd2.mp3
│   │   ├── crowd3.mp3
│   │   ├── home_goal_big_europe.mp3
│   │   ├── home_goal_big_europe_2.mp3
│   │   ├── home_goal_big_latin.mp3
│   │   ├── home_goal_medium_europe.mp3
│   │   ├── home_goal_medium_latin.mp3
│   │   ├── home_goal_medium_other.mp3
│   │   ├── home_goal_small_europe.mp3
│   │   ├── home_goal_small_other.mp3
│   │   └── away_goal.mp3
│   └── images/                   ← 686 images with REAL names
│       ├── flags (afg.png, eng.png, bra.png, etc.)
│       ├── big flags (afg_big.png, eng_big.png, etc.)
│       ├── UI icons (match.png, tactics.png, training.png, etc.)
│       └── icons/ (XML drawables)
├── layouts/                      ← 112 decoded XML layout files
├── strings/
│   ├── strings_en.xml            ← 1,051 English strings
│   ├── colors.xml
│   ├── dimens.xml
│   ├── styles.xml
│   └── arrays.xml
└── resource_mapping/
    └── public.xml                ← 698 drawable ID→name mappings
```

---

## FLUTTER PROJECT STRUCTURE TO CREATE

```
lib/
├── main.dart
├── app.dart                      ← MaterialApp, theme, routes
├── theme/
│   ├── app_theme.dart            ← Dark green/black football theme
│   ├── app_colors.dart
│   └── app_text_styles.dart
├── models/
│   ├── player.dart               ← Player + CompletePlayer
│   ├── team.dart
│   ├── country.dart
│   ├── formation.dart
│   ├── tactics.dart
│   ├── training.dart
│   ├── match.dart
│   ├── match_report.dart
│   ├── club.dart
│   ├── stadium.dart
│   ├── zone.dart
│   ├── competition.dart
│   ├── user_data.dart            ← THE MAIN GAME STATE
│   ├── time_manager.dart
│   ├── event_calendar.dart
│   ├── message.dart
│   ├── interview.dart
│   ├── trophy.dart
│   ├── job_offer.dart
│   ├── injury.dart
│   ├── suspension.dart
│   ├── individual_orders.dart
│   ├── saved_game.dart
│   └── enums/
│       └── all_enums.dart        ← All 33 enums in one file
├── services/
│   ├── database_service.dart     ← SQLite database helper
│   ├── save_game_service.dart    ← Save/load game state
│   ├── audio_service.dart        ← Sound effects & crowd noise
│   └── achievement_service.dart
├── engine/
│   ├── match_engine.dart         ← THE CORE: match simulation
│   ├── match_helper.dart         ← Skill calculations, probabilities
│   ├── match_events/             ← All 46 match events
│   ├── player_generator.dart
│   ├── competition_engine.dart   ← Group/bracket/draw logic
│   └── event_launcher.dart       ← Day-by-day game progression
├── screens/
│   ├── start_screen.dart
│   ├── new_game_screen.dart
│   ├── main_menu_screen.dart
│   ├── squad_screen.dart
│   ├── squad_for_match_screen.dart
│   ├── tactics_screen.dart
│   ├── training_screen.dart
│   ├── match_screen.dart         ← LIVE match view
│   ├── substitutions_screen.dart
│   ├── fixtures_tables_screen.dart
│   ├── draw_screen.dart
│   ├── ranking_screen.dart
│   ├── player_stats_screen.dart
│   ├── friendlies_screen.dart
│   ├── federation_screen.dart
│   ├── opponents_screen.dart
│   ├── conference_screen.dart    ← Press conference
│   ├── achievements_screen.dart
│   ├── stats_screen.dart
│   ├── settings_screen.dart
│   ├── save_game_screen.dart
│   ├── load_game_screen.dart
│   ├── editor_screen.dart
│   ├── edit_player_screen.dart
│   ├── job_offers_screen.dart
│   ├── u21_screen.dart
│   ├── selections_screen.dart
│   └── call_ups_screen.dart
├── widgets/
│   ├── country_flag.dart
│   ├── player_card.dart
│   ├── formation_view.dart
│   ├── match_commentary.dart
│   ├── confidence_bar.dart
│   ├── stat_bar.dart
│   └── custom_button.dart
└── dialogs/
    ├── player_info_dialog.dart
    ├── team_info_dialog.dart
    ├── analysis_result_dialog.dart
    ├── assistant_dialog.dart
    ├── interview_dialog.dart
    ├── stadium_select_dialog.dart
    ├── language_dialog.dart
    └── achievement_dialog.dart
```

---

## GAME ARCHITECTURE — COMPLETE SPECIFICATION

### 1. GAME STATE (UserData) — THE HEART OF THE GAME

The `UserData` class is the **central game state**. It holds EVERYTHING. Reference: `decompiled_source/objects/UserData.java`

```
UserData {
  // Identity
  String playerName          // Manager's name
  String id                  // Random 10-char ID
  String version = "5.0"
  
  // Your team
  Country chosenCountry      // The country you manage
  
  // World data
  List<Country> countries    // ALL countries in the world (~230)
  List<Zone> zones          // Continental zones (Europe, Asia, Africa, etc.)
  
  // Time
  Time time                  // Game clock (starts Sept 1, 2022)
  
  // Competitions
  List<Competition> competitions
  List<Match> friendlies
  List<Match> currentMatches
  List<Match> previousMatches
  List<ArchivedMatch> archivedMatches
  
  // Messaging
  List<Message> messages
  List<Message> futureMessages
  
  // Confidence (0-100)
  byte federationConfidence = 50
  byte fansConfidence = 50
  
  // Qualified teams tracking (for all competitions)
  List<Team> ECQualifiedTeams
  List<Team> ACQualifiedTeams
  List<Team> europeWCQualifiedTeams
  List<Team> asiaWCQualifiedTeams
  List<Team> africaWCQualifiedTeams
  List<Team> southAmericaWCQualifiedTeams
  List<Team> northAmericaWCQualifiedTeams
  ... (many more qualified team lists)
  
  // World ranking
  Map<String, Integer> rankingCurrentChanges
  Map<String, Integer> rankingPlaceChanges
  Map<String, Integer> rankingScoreChanges
  Map<String, Country> hosts  // Competition hosts
  
  // Manager features
  Match currentMatch
  MatchGoal currentMatchGoal
  CompetitionGoal currentCompetitionGoal
  
  // Training & facilities
  byte recoveryLevel = 5        // 1-10
  byte medicalServicesLevel = 5  // 1-10
  
  // Press
  List<Interview> interviews
  List<Journalist> journalists
  
  // Transfers & naturalization
  List<Player> naturalizedPlayers
  List<Player> playersTransferredThisYear
  
  // Friendlies
  boolean automaticFriendlyArranges = true
  List<FriendlyProposal> friendlyProposals
  
  // Career
  List<Trophy> trophies
  List<YearRank> highestRanks
  List<YearRank> lowestRanks
  List<JobOffer> jobOffers
  boolean gameOver = false
  
  // Settings
  boolean randomNames = false
  boolean selectionsMade = false
  
  // U21 (stored in 'other' list)
  List<Player> u21Team
}
```

### 2. COUNTRY MODEL

Reference: `decompiled_source/objects/Country.java`

```
Country {
  String code              // 3-letter FIFA code (ENG, BRA, GER, etc.)
  Zone continent           // Which zone it belongs to
  float skill              // 0.0-10.0 country skill rating
  int rankingPoints        // Formula: 2000 - (ranking * 5)
  byte nationalStadiumPercentage
  Color primaryColor       // Kit color (WHITE, YELLOW, ORANGE, BLUE, RED, GREEN, BLACK)
  Color secondaryColor
  Faces faces              // Player face type for generation
  Team nationalTeam
  List<Stadium> stadiums
  List<Stadium> futureStadiums
  List<Club> clubs
  List<Player> players     // Player pool (not in squad)
  byte generationStage = 0
}
```

### 3. PLAYER MODEL (TWO TIERS)

Reference: `decompiled_source/objects/Player.java` and `CompletePlayer.java`

#### Base Player (for AI teams far from user)
```
Player {
  String name
  byte age                 // 16-37
  byte skill               // 1-99 (overall rating)
  Position firstPosition
  Position secondPosition
  Country nationality
  byte condition = 100     // 0-100
  Shape shape              // VERY_GOOD, GOOD, AVERAGE, BAD, VERY_BAD
  int caps = 0
  int goals = 0
  byte selection = -1      // -1=not selected, 0-10=starting, 11-17=bench
  boolean edited
  Injury injury            // null if healthy
  Suspension suspension    // null if not suspended
  boolean unavailable = false
}
```

#### CompletePlayer extends Player (for user's team & nearby teams)
```
CompletePlayer extends Player {
  // Detailed attributes (all byte, 1-99)
  byte goalkeeping
  byte tackling
  byte strength
  byte heading
  byte passing
  byte crossing
  byte technique
  byte agility
  byte shooting
  
  // Mental
  byte experience
  byte charisma
  byte morale = 50         // 0-99
  
  // Club
  Club club
  
  // Flags
  boolean askedToChangeClub = false
  boolean naturalized = false
  boolean unhappyMessageSent = false
  byte daysToNextCall = 0
}
```

**Club Status Formula** (determines morale impact):
- Status 6 (Star): player skill >> club skill
- Status 5 (Important): player skill > club skill
- Status 4 (Regular): player skill ≈ club skill
- Status 3 (Rotation): player skill < club skill
- Status 2 (Reserve): player skill << club skill  
- Status 1 (Youth): player skill <<< club skill
- The thresholds change based on club skill level (elite clubs >9.5, good >7.0, others)

**Shape Transition** (each week, random):
- VERY_BAD → [VERY_BAD, BAD] (50/50)
- BAD → [VERY_BAD, BAD, AVERAGE] (33/33/33)
- AVERAGE → [BAD, AVERAGE, GOOD] (33/33/33)
- GOOD → [AVERAGE, GOOD, VERY_GOOD] (33/33/33)
- VERY_GOOD → [GOOD, VERY_GOOD] (50/50)

**Condition Recovery Formula**:
```
recoveryLevel → howMuch:
1→10, 2→12, 3→15, 4→18, 5→21, 6→25, 7→29, 8→33, 9→37, 10→42
newCondition = min(100, condition + howMuch + random(0-2))
```

**Injury Probability**:
```
threshold = (medicalServicesLevel * 0.1 + 0.5) * 3000
if threshold < 1000: threshold = 1000
injured if random(0..threshold) == 0
```

**Morale Change** (diminishing returns at extremes):
```
if morale > 90 or < 10: change /= 2.5
if morale > 80 or < 20: change /= 2.0
if morale > 70 or < 30: change /= 1.5
```

### 4. FORMATION SYSTEM

Reference: `decompiled_source/objects/Formation.java` and `helpers/FormationHelper.java`

**16 formations available** — each is an array of 11 Position enums:

```
4-4-2:        GK, LB, CB, CB, RB, LM, CM, CM, RM, CF, CF
4-4-2 (2):    GK, LB, CB, CB, RB, LW, CM, CM, RW, CF, CF
4-1-2-1-2:    GK, LB, CB, CB, RB, DM, LM, RM, AM, CF, CF
5-3-2:        GK, LB, CB, CB, CB, RB, LM, CM, RM, CF, CF
5-3-2 (2):    GK, SW, CB, CB, LWB, RWB, LM, CM, RM, CF, CF
5-4-1:        GK, LB, CB, CB, CB, RB, LM, CM, CM, RM, CF
5-4-1 (2):    GK, SW, CB, CB, LWB, RWB, LM, CM, CM, RM, CF
4-3-3:        GK, LB, CB, CB, RB, LM, CM, RM, LW, RW, CF
4-5-1:        GK, LB, CB, CB, RB, DM, DM, LW, AM, RW, CF
4-5-1 (2):    GK, LB, CB, CB, RB, DM, DM, CM, LW, RW, CF
4-3-2-1:      GK, LB, CB, CB, RB, DM, DM, DM, LM, RM, CF
3-5-2:        GK, LB, CB, RB, LM, CM, CM, CM, RM, CF, CF
3-4-3:        GK, LB, CB, RB, LM, CM, CM, RM, LW, RW, CF
3-4-3 (2):    GK, CB, CB, CB, LM, CM, CM, RM, LW, RW, CF
3-4-2-1:      GK, LB, CB, RB, LM, CM, CM, RM, AM, AM, CF
3-5-2 (2):    GK, CB, CB, CB, LWB, RWB, LM, CM, RM, CF, CF
```

### 5. TACTICS SYSTEM

Reference: `decompiled_source/objects/Tactics.java`

```
Tactics {
  Formation formation
  Gameplay gameplay          // ULTRA_DEFENSIVE, DEFENSIVE, NORMAL, OFFENSIVE, ULTRA_OFFENSIVE
  Pressing pressing          // LOW, NORMAL, HIGH
  TimeWasting timeWasting    // NEVER, WHILE_LEADING, ALWAYS
  OffsideTraps offsideTraps  // NEVER, ALWAYS
  IndividualOrders[11]       // One per position slot
}

IndividualOrders {
  Shots shots           // NEVER, SOMETIMES, OFTEN, ALWAYS
  Dribbling dribbling   // NEVER, SOMETIMES, OFTEN
  Tackling tackling     // LIGHT, NORMAL, AGGRESIVE
  Passes passes         // SHORT_PASSES, MIXED, LONG_PASSES
  CornerKicks           // STAY_AWAY, PENALTY_AREA, EXECUTE
  FarFreeKicks          // STAY_AWAY, PENALTY_AREA, EXECUTE
  CloseFreeKicks        // STAY_AWAY, PENALTY_AREA, EXECUTE
  PenaltyKicks          // STAY_AWAY, EXECUTE
  Captain captain       // NO, YES
  Diving diving         // NEVER, SOMETIMES, OFTEN
}
```

### 6. TRAINING SYSTEM

Reference: `decompiled_source/objects/Training.java`

```
Training {
  byte ballPossession = 5   // 1-10
  byte setPieces = 5         // 1-10
  byte fitness = 5           // 1-10
  byte defending = 5         // 1-10
  byte attacking = 5         // 1-10
  byte mental = 5            // 1-10
}
```

### 7. MATCH ENGINE — THE MOST CRITICAL SYSTEM

Reference: `decompiled_source/helpers/MatchHelper.java` (782 lines) and `decompiled_source/activities/MatchActivity.java`

There are **TWO match simulation systems**:

#### System A: Quick Simulation (AI vs AI matches)
Used in `Match.simulateMatch()`. Uses probability tables based on skill difference.

**Skill Difference Buckets**: [80, 50, 40, 30, 20, 10, 0]

**Score Distribution Table** (7 buckets × 9 goal-difference outcomes):
```
[8,22,15,5,0,0,0,0,0],   // 80+ diff: heavily favored team dominates
[2,11,28,7,1,1,0,0,0],   // 50-79
[0,6,29,12,2,1,0,0,0],   // 40-49
[0,4,18,21,5,2,0,0,0],   // 30-39
[0,2,10,26,9,3,0,0,0],   // 20-29
[0,0,4,27,12,7,0,0,0],   // 10-19
[0,0,4,13,16,13,4,0,0]   // 0-9 (even match)
```

**Home/Away goal distributions** are separate arrays that map each outcome to exact scores.

#### System B: Real-Time Match Engine (User's matches)
Used in `MatchActivity`. This is an **event-chain** system that runs minute-by-minute.

**Match Skill Calculation** (`MatchHelper.getMatchSkill`):
```
For each starting player (not unavailable/injured):
  skill_contribution = player.getSkill(position_played) - (100 - condition) / 3
  
  Shape bonus:
    VERY_BAD: -6
    BAD: -3
    GOOD: +3
    VERY_GOOD: +6
  
  Club status bonus (CompletePlayer only):
    (clubStatus - 4) * 2
    
matchSkill = (sum / 11) + 100
```

If team has no players: `matchSkill = (country.skill * 10) + 100`

**Home Advantage**: 
```
if venue.country == homeTeam.country: home *1.035, away *0.965
if venue.country == awayTeam.country: away *1.035, home *0.965
```

**Morale Bonus**:
```
All 11 morale > 90: skill * 1.05
All 11 morale > 75 AND >6 above 90: skill * 1.025
All 11 morale < 10: skill * 0.95
All 11 morale < 25 AND >6 below 10: skill * 0.975
```

**Red Card Impact**: For each red card, penalized team loses 30 skill points, opponent gains 30.

**Confidence/Training Bonus**:
```
matchSkill *= (param1 * 0.006 + 0.97) * (param2 * 0.006 + 0.97)
// where param1 and param2 relate to knowing-formation and knowing-each-other
```

**Match Event Chain Flow**:
```
ActionStart → determines attack type based on probabilities →
  ├── PassToLeftSide/PassToRightSide/PassToCenter
  │   ├── CrossFromLeft/CrossFromRight
  │   │   ├── HeaderShot → Goal / KeeperSave / KeeperReflect / ShotMissed / OffTheBar
  │   │   └── ChaosInPenaltyArea → GoalAfterChaos / BallLoss
  │   ├── DribblingLeftSide/DribblingRightSide/DribblingCenter
  │   │   └── Shot types → Goal / Miss / Save
  │   └── PassIntoPenaltyArea / PassInPenaltyArea / PassFarFromPenaltyArea
  │       └── Shot types → Goal / Miss / Save
  ├── CornerKick → HeaderShot / ChaosInPenaltyArea
  ├── CloseFreeKick → TechnicalShot / HeelShot / HighShot / LowShot → Goal/Miss
  ├── FarFreeKick → DistanceShot → Goal / Miss / CornerKick
  ├── PenaltyKick → Goal / KeeperSave
  ├── CounterAttack → OneOnOne → Goal / Miss / Save
  └── BallLoss / InterceptionOfPass / Offside
  
Special events (random chance each minute):
  ├── YellowCard
  ├── SecondYellowCard (→ red)  
  ├── RedCard
  ├── Injury → forced Substitution
  └── Substitution (AI makes subs at 60', 75', etc.)
```

**Match Timing**:
- 90 minutes + added time (0-5 min per half)
- Extra time: 2 × 15 minutes (if competition rules require)
- Penalty shootout after extra time
- Sub limit: 5 substitutions per match

**Goal Sound Selection**:
- Home goal in big stadium (>30000) in Europe → `home_goal_big_europe.mp3`
- Home goal in medium stadium in Latin America → `home_goal_medium_latin.mp3`
- Away goal → `away_goal.mp3`
- Background: `crowd.mp3` / `crowd2.mp3` / `crowd3.mp3` (looping, volume 0.5)

### 8. POSITION SKILL WEIGHTS

Reference: `decompiled_source/helpers/PositionHelper.java`

Each position has different attribute importance (weighted list used for stat calculation):

```
GK:  Goalkeeping(10), Passing(2), Strength(1)
CB/SW: Tackling(12), Strength(12), Heading(7), Passing(6), Crossing(1), Technique(1), Agility(1), Shooting(1)
LB/RB/LWB/RWB: Tackling(10), Strength(10), Heading(2), Passing(7), Crossing(4), Technique(2), Agility(3), Shooting(1)
DM: Tackling(12), Strength(10), Heading(8), Passing(8), Crossing(1), Technique(2), Agility(2), Shooting(4)
CM: Tackling(5), Strength(5), Heading(3), Passing(10), Crossing(3), Technique(5), Agility(5), Shooting(6)
LM/RM: Tackling(3), Strength(3), Heading(1), Passing(7), Crossing(8), Technique(6), Agility(8), Shooting(5)
AM: Tackling(1), Strength(2), Heading(2), Passing(8), Crossing(4), Technique(8), Agility(8), Shooting(8)
LW/RW: Tackling(1), Strength(2), Heading(1), Passing(6), Crossing(8), Technique(8), Agility(10), Shooting(7)
CF: Strength(5), Heading(6), Passing(3), Crossing(1), Technique(5), Agility(5), Shooting(12)
```

### 9. PLAYER GENERATION

Reference: `decompiled_source/generators/PlayerGenerator.java`

- **Skill calculation**: Based on country skill rating + Skill tier (TOP/MEDIUM/WEAK)
- **Age**: Random 16-37
- **Position**: Random with weighted distribution (more CMs/CBs than GKs)
- **Experience**: Calculated from age, skill, and country skill
- **Caps**: Calculated from skill relative to country skill and experience
- **Goals**: Calculated from skill, position (forwards score more), and caps
- **Club assignment**: Matched to clubs from the database based on player skill
- **Names**: Pulled from SQLite database per nationality (first_names + last_names tables)
- **Shape**: Randomly assigned (equal 20% probability for each of 5 shapes)

### 10. COMPETITION SYSTEM

Reference: `decompiled_source/objects/competitions/Competition.java` and 100+ subclasses

**Competition Types**:
- WORLD_CUP
- WORLD_CUP_QUALIFICATION
- CONTINENTAL_CHAMPIONSHIP (Europa Cup, Africa Cup, Asia Cup, America Cup)
- CONTINENTAL_CHAMPIONSHIP_QUALIFICATION
- CONTINENTAL_CUP
- REGIONAL_CUP (East Asia Cup, Caribbean Cup, etc.)
- REGIONAL_CUP_QUALIFICATION
- FRIENDLY_CUP

**Competition has**:
```
Competition {
  String name
  Rule rule                    // GROUP_MATCH, DRAW_EXTRA_TIME_PENALTIES, etc.
  CompetitionType type
  Frequency frequency          // EVERY_YEAR, EVERY_4_YEARS_2022, etc.
  List<Group> groups
  List<Match> knockoutMatches
  Map<Player, stats> topScorers
  Map<Player, stats> topAssisters
  // etc.
}
```

**Group format**: Teams play round-robin, sorted by: Points > Goal Diff > Goals Scored > Head-to-head

**Knockout format**: Home/Away legs or single matches with extra time + penalties

### 11. GAME FLOW / DAY PROGRESSION

Reference: `decompiled_source/helpers/EventLauncher.java` and `objects/EventCalendar.java`

The game progresses **day by day**. Each day:

1. Check `EventCalendar` for today's events
2. Process events (COMPETITION_START, LEAGUE_WEEK, DRAW, etc.)
3. Check for match day → trigger match
4. Process injuries healing (days countdown)
5. Process suspensions
6. Update player shapes (weekly)
7. Process transfers (yearly)
8. Process messages
9. Check confidence levels (can trigger firing)
10. Check for new season / year rollover

**Time starts**: September 1, 2022  
**Calendar**: Uses ISO week numbers, Monday = first day of week

### 12. CONFIDENCE SYSTEM

- **federationConfidence** (0-100): Based on match results vs expectations
- **fansConfidence** (0-100): Based on match results and media
- If confidence drops too low → Job termination → Game Over (unless you get a new job offer)

**MatchGoal**: BIG_WIN, WIN, DRAW, SMALL_LOSS — federation sets expectations before each match

**CompetitionGoal**: TROPHY, TOP4, PLAYOFF, NOTHING — target for each competition

### 13. SCREENS — DETAILED SPECIFICATION

#### 13.1 Start Screen (`StartActivity`)
- Game logo
- "New Game" button
- "Continue" button (load most recent)
- "Load Game" button
- "Editor" button
- "Settings" button

#### 13.2 New Game Screen (`NewGameActivity`)
- Country selector (spinner with flag icons, grouped by continent)
- Manager name input
- Difficulty settings
- Start button → initializes UserData, generates players for ALL countries

#### 13.3 Main Menu Screen (`MainMenuActivity`) ← THE HUB
Reference: `layouts/activity_main_menu.xml`

**Top bar**: Current date display  
**Tabs**: Fixtures tab, Inbox tab (with message list), Confidence tab  
**Button grid** (2 columns):
| Continue | |
|---|---|
| Squad | U21 |
| Tactics | Training |
| Opponents | Competitions |
| Friendlies | Federation |
| Job Offers | World Ranking |
| Stats | Achievements |
| Settings | Save Game |

Each button has an icon (`match.png`, `team.png`, `tactics.png`, `training.png`, `opponents.png`, `competitions.png`, `friendlies.png`, `federation.png`, `job_offers.png`, `records.png`, `stats.png`, `achievements.png`, `settings.png`, `disc.png`)

**"Continue" button** advances the game day by day until the next match or important event.

#### 13.4 Squad Screen (`SquadActivity`)
- Shows all players in your squad (sorted by position)
- Player rows show: Name, Position, Skill, Condition bar, Shape indicator, Club
- Tap player → PlayerInfoDialog (detailed stats)
- Sort options: By Selection, By Position, By Form, By Skill

#### 13.5 Tactics Screen (`TacticsActivity`)
- Formation picker (16 formations)
- Visual formation display on pitch
- Gameplay slider (ultra-defensive ↔ ultra-offensive)
- Pressing slider (low ↔ high)
- Time wasting toggle
- Offside trap toggle
- Individual orders for each position slot (tap to configure)

#### 13.6 Training Screen (`TrainingActivity`)
- 6 sliders (1-10 each):
  - Ball Possession
  - Set Pieces
  - Fitness
  - Defending
  - Attacking
  - Mental
- Total intensity shown

#### 13.7 Match Screen (`MatchActivity`) ← THE MOST COMPLEX SCREEN
Reference: `decompiled_source/activities/MatchActivity.java`

**Pre-match**: Stadium selection, formation confirmation  
**During match**:
- Score display (Home Team 0 - 0 Away Team) with flags
- Time display with progress bar
- Starting lineups (two columns: home left, away right)
- Live text commentary (scrolling)
- Possession bar
- Action buttons: Play/Pause, Speed control (1x/2x/4x), Tactics, Substitutions, Formation
- Red card indicators
- Goal sounds play on goals

**Post-match**:
- Final score
- Match events summary
- Player ratings
- Press conference (if user's match)

#### 13.8 Press Conference (`ConferenceActivity`)
- Journalists ask questions (from Interview system)
- Player chooses responses
- Responses affect morale, confidence

#### 13.9 Friendlies Screen (`FriendliesActivity`)
- Propose friendly matches with other nations
- Accept/decline incoming proposals
- Choose stadium

#### 13.10 Rankings Screen (`RankingActivity`)
- All countries listed by ranking points
- Shows rank changes (↑↓)

#### 13.11 All Other Screens
Implement in the same pattern. See `layouts/` folder for exact layout structure of each screen. See `activities/` folder for complete logic.

### 14. DATABASE SCHEMA

The main database (`main_database.sqlite`, originally `data49.png`) contains:

```sql
-- Player names
CREATE TABLE first_names (name TEXT, nationality TEXT, chance INTEGER);
CREATE TABLE last_names (name TEXT, nationality TEXT);

-- Countries with all attributes
-- Loaded from countries_and_zones11.sqlite / countries_and_zones2.sqlite

-- Stadiums
-- Loaded from database with: country, city, capacity, importance, year

-- Clubs  
-- Loaded from teams.csv: name, skill, country
```

`players.sqlite` and `players.csv` contain real player data stubs that can be used as edited/preset players.

### 15. ALL 33 ENUMS

```dart
enum ActionType { NORMAL_ACTION, CLOSE_FREE_KICK, FAR_FREE_KICK, CORNER_KICK, PENALTY_KICK, NOT_SEVERE_COUNTER_ATTACK, NOT_VERY_SEVERE_COUNTER_ATTACK, QUITE_SEVERE_COUNTER_ATTACK, SEVERE_COUNTER_ATTACK, VERY_SEVERE_COUNTER_ATTACK, INCREDIBLY_SEVERE_COUNTER_ATTACK }
enum Captain { NO, YES }
enum CloseFreeKicks { STAY_AWAY, PENALTY_AREA, EXECUTE }
enum Color { WHITE, YELLOW, ORANGE, BLUE, RED, GREEN, BLACK }
enum CompetitionGoal { TROPHY, TOP4, PLAYOFF, NOTHING }
enum CompetitionType { WORLD_CUP, WORLD_CUP_QUALIFICATION, CONTINENTAL_CHAMPIONSHIP, CONTINENTAL_CHAMPIONSHIP_QUALIFICATION, CONTINENTAL_CUP, REGIONAL_CUP, REGIONAL_CUP_QUALIFICATION, FRIENDLY_CUP }
enum CornerKicks { STAY_AWAY, PENALTY_AREA, EXECUTE }
enum DensityInPenaltyArea { INCREDIBLY_HIGH, VERY_HIGH, HIGH, QUITE_HIGH, NOT_VERY_HIGH, NOT_HIGH, NONE }
enum Diving { NEVER, SOMETIMES, OFTEN }
enum Dribbling { NEVER, SOMETIMES, OFTEN }
enum EventType { LEAGUE_WEEK, COMPETITION_WEEK, COMPETITION_START, COMPETITION_END, DRAW, UPDATE_COMPETITION, MOVE_TO_HISTORY, OTHER, ARRANGE_FRIENDLY, MAKE_CALL_UPS, FINISH_COMPETITION }
enum Faces { AFRICAN, ARABIC, EUROPEAN, EUROPEAN_BRITISH, EUROPEAN_NORTHERN, EUROPEAN_SOUTHERN, ORIENTAL, LATIN, AMERICAN, OCEANIAN, CARRIBEAN, CAUCASIAN, INDIAN }
enum FarFreeKicks { STAY_AWAY, PENALTY_AREA, EXECUTE }
enum Frequency { EVERY_YEAR, EVERY_4_YEARS_2013, EVERY_4_YEARS_2014, ... (24 values) }
enum Gameplay { ULTRA_DEFENSIVE, DEFENSIVE, NORMAL, OFFENSIVE, ULTRA_OFFENSIVE }
enum MatchEventType { YELLOW_CARD, RED_CARD, GOAL, OWN_GOAL, PENALTY_GOAL, INJURY, EXTRA_TIME_WON, PENALTIES_WON, ASSIST }
enum MatchGoal { BIG_WIN, WIN, DRAW, SMALL_LOSS }
enum OffsideTraps { NEVER, ALWAYS }
enum Parameter { GOALKEEPING, TACKLING, STRENGTH, HEADING, PASSING, CROSSING, TECHNIQUE, AGILITY, SHOOTING }
enum Passes { SHORT_PASSES, MIXED, LONG_PASSES }
enum PenaltyKicks { STAY_AWAY, EXECUTE }
enum Position { GK, SW, LB, CB, RB, LWB, RWB, B, DM, LM, CM, RM, LW, AM, RW, M, CF, F }
enum Pressing { LOW, NORMAL, HIGH }
enum Rule { DRAW_EXTRA_TIME_PENALTIES, FIRST_LEG_EXTRA_TIME_PENALTIES, SECOND_LEG_EXTRA_TIME_PENALTIES, GROUP_MATCH }
enum SeverityOfBallLoss { INCREDIBLY_SEVERE, VERY_SEVERE, SEVERE, QUITE_SEVERE, NOT_VERY_SEVERE, NOT_SEVERE }
enum Shape { VERY_GOOD, GOOD, AVERAGE, BAD, VERY_BAD, UNKNOWN }
enum Shots { NEVER, SOMETIMES, OFTEN, ALWAYS }
enum Skill { TOP, MEDIUM, WEAK }
enum SortType { BY_SELECTION, BY_POSITION, BY_FORM, BY_SKILL }
enum SuspensionType { WORLD_CUP, CONTINENTAL_CHAMPIONSHIP, WORLD_CUP_QUALIFICATION, CONTINENTAL_CHAMPIONSHIP_QUALIFICATION }
enum Tackling { LIGHT, NORMAL, AGGRESSIVE }
enum TimeWasting { NEVER, WHILE_LEADING, ALWAYS }
enum ZoneType { EUROPEAN, ASIAN, AFRICAN, OCEANIAN, NORTH_AMERICAN, SOUTH_AMERICAN, WEST_AFRICAN, EAST_AFRICAN, SOUTH_AFRICAN, ARAB, WORLD }
```

### 16. ACHIEVEMENT SYSTEM

Reference: `decompiled_source/helpers/AchievementHelper.java`

**32 achievements** with point values and requirements:
```
Points: [1,1,1,1,3,5,10,10,10,10,15,40,50,50,50,50,50,75,75,100,100,100,100,100,200,200,250,250,500,750,1000,1500]
Requirements: [1,1,1,1,1,3,3,10,20,99,10,6,50,10,1,100,50,100,25,10,100,10,25,100,100,50,25,50,500,100,150,100]
```

Achievement strings are in `strings/strings_en.xml` (search for achievement-related string names).

### 17. SAVE/LOAD SYSTEM

Reference: `decompiled_source/objects/UserDataSerializable.java`, `activities/SaveGameActivity.java`, `activities/LoadGameActivity.java`

- Serialize entire `UserData` object (use JSON in Flutter)
- Multiple save slots
- Auto-save support
- `SavedGame` contains: name, date, country code, year

---

## UI DESIGN REQUIREMENTS — MAKE IT BEAUTIFUL

The original game uses a basic dark green/black theme. Your Flutter version must be **significantly more polished**:

### Theme
- **Dark mode primary**: Deep navy blue (#0D1B2A) with dark teal accents (#1B4332)
- **Accent color**: Vibrant gold (#FFD700) for highlights, scores, important text
- **Card backgrounds**: Semi-transparent dark surfaces with subtle gradients
- **Use Material 3** design system with custom theming
- **Smooth animations** on all transitions (page routes, list items, score changes)

### Typography
- Use the bundled **Exo-Medium** for headlines and scores
- Use the bundled **Aldrich-Regular** for body text and button labels
- Proper text hierarchy with clear size/weight differences

### Screen Polish
- **Rounded cards** for all list items (players, matches, standings)
- **Country flags** displayed as circular avatars with shadows
- **Gradient backgrounds** instead of flat colors
- **Animated confidence bars** with color gradients (red → yellow → green)
- **Player stat bars** with gradient fills
- **Formation viewer**: Animated pitch with player dots in correct positions
- **Match screen**: Beautiful live commentary with smooth scroll, animated score counter, pulsing ball icon during play
- **Smooth page transitions** between all screens
- **Haptic feedback** on button taps
- **Loading animations** with football-themed spinners

### Specific UI Enhancements Over Original
1. **Main Menu**: Use a card-grid layout instead of flat buttons. Each card has the icon, label, and a subtle shimmer effect
2. **Match Screen**: Split-screen with live pitch visualization on top, commentary below. Animated crowd noise indicator. Score with team flags and animated goal celebrations
3. **Squad Screen**: Player cards with gradient backgrounds matching position colors (GK=yellow, DEF=blue, MID=green, ATT=red)
4. **Tactics Screen**: Interactive drag-and-drop formation editor on pitch background
5. **Training Screen**: Circular/radial sliders instead of basic sliders
6. **Rankings**: Animated rank changes with up/down arrows and color coding

---

## FLUTTER PACKAGES TO USE

```yaml
dependencies:
  flutter:
    sdk: flutter
  sqflite: ^2.3.0              # SQLite database
  path_provider: ^2.1.0        # File paths
  audioplayers: ^5.2.0         # Sound effects
  provider: ^6.1.0             # State management
  shared_preferences: ^2.2.0   # Achievement/settings storage
  csv: ^5.1.0                  # CSV file parsing
  intl: ^0.19.0                # Date formatting
  flutter_animate: ^4.3.0      # Smooth animations
  google_fonts: ^6.1.0         # Fallback fonts
  fl_chart: ^0.65.0            # Stats charts
  percent_indicator: ^4.2.3    # Circular/linear indicators
  path: ^1.8.0                 # Path utilities
  collection: ^1.18.0          # Enhanced collections
```

---

## BUILD ORDER — IMPLEMENT IN THIS SEQUENCE

### Phase 1: Foundation
1. Create Flutter project with proper structure
2. Set up theme, colors, fonts
3. Implement all enums
4. Implement all model classes (Player, Team, Country, Formation, etc.)
5. Implement DatabaseService (load all SQLite data)
6. Implement SaveGameService

### Phase 2: Core Screens (No Game Logic Yet)
7. Start Screen
8. New Game Screen (country picker, player generation)
9. Main Menu Screen (the hub)
10. Squad Screen + PlayerInfoDialog
11. Tactics Screen (formation picker, all settings)
12. Training Screen

### Phase 3: Match Engine
13. Implement MatchHelper (skill calculations)
14. Implement quick simulation (Match.simulateMatch)
15. Implement all 46 match events
16. Implement MatchActivity (live match with commentary)
17. Implement audio (crowd noise, goal sounds)

### Phase 4: Competition System  
18. Implement Competition base class
19. Implement Group stage logic
20. Implement Knockout stage logic
21. Implement World Cup, Europa Cup, Africa Cup, Asia Cup, America Cup
22. Implement all qualifiers
23. Implement Draw screen

### Phase 5: Game Flow
24. Implement EventCalendar and day progression
25. Implement EventLauncher
26. Implement confidence system
27. Implement press conferences
28. Implement friendlies system
29. Implement job offers system

### Phase 6: Polish
30. Implement achievements
31. Implement statistics screens
32. Implement editor (custom players)
33. Implement U21 team
34. Implement rankings with animated changes
35. Final UI polish, transitions, animations

---

## CRITICAL IMPLEMENTATION NOTES

1. **The decompiled Java source in `decompiled_source/` is your BIBLE.** Every formula, every probability, every game mechanic is in there. When in doubt, READ THE JAVA SOURCE. Translate Java logic to Dart faithfully.

2. **Some methods have decompilation artifacts** (marked with "Code decompiled incorrectly" comments). For these, use the surrounding context and Smali comments to deduce the logic. The `--show-bad-code` version in `jadx_output_full` has these rendered as best-effort Java.

3. **The database files are REAL SQLite databases** even though some have `.png` extensions (anti-decompilation trick). `data49.png` = main database. Use them directly with sqflite.

4. **Player skill is a byte (1-99)**. Detailed attributes (goalkeeping, tackling, etc.) are also bytes. All math uses byte/int arithmetic — be careful with Dart's dynamic types.

5. **The competition system has 100+ subclasses** for specific tournament editions. You don't need to implement each one individually — create a data-driven system with configuration for group sizes, round counts, qualified team counts, etc.

6. **Country codes are FIFA 3-letter codes** (ENG, BRA, GER, etc.). Flag images are named by lowercase code (eng.png, bra.png). String resources use uppercase codes.

7. **The game starts in September 2022**. The calendar drives everything — competitions are scheduled by week number and day of week.

8. **AI team lineup selection** (`Team.makeStartingLineup`): Sorts players by skill, assigns to matching positions first, then best-fit for remaining slots. 7 bench players selected by overall skill.

9. **Save format**: The original uses Java serialization. In Flutter, use JSON encoding of the entire UserData model. Implement `toJson()` and `fromJson()` on every model class.

10. **No ads in the Flutter version.** Remove all AdMob/Google Play Services references.

11. **All 1,051 strings** are in `strings/strings_en.xml`. Parse this XML and use it for all text in the app. The original supports 96 languages — start with English only, make strings localizable for future.

12. **The `R.java` file** maps resource IDs to names. Use this + `public.xml` to understand which images go where.

---

## QUALITY CHECKLIST

Before considering any screen complete:

- [ ] All game logic matches the decompiled Java source exactly
- [ ] UI is polished with proper spacing, colors, and typography
- [ ] Animations are smooth (60fps)
- [ ] All text comes from string resources (not hardcoded)
- [ ] Country flags display correctly
- [ ] Audio plays at correct moments
- [ ] Save/load works without data loss
- [ ] Screen handles portrait orientation (the game is portrait-only)
- [ ] No crashes on edge cases (empty squad, no matches, etc.)
- [ ] State persists correctly across screen navigation

---

## START NOW

Begin with Phase 1. Read the decompiled source files as you go. The Java code IS the specification. Build it exactly right, but make it look 10x better.

Good luck. Make it production-ready.
