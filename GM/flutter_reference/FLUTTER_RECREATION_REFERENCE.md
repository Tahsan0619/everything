# True Football National Manager — Complete Flutter Recreation Reference

Generated from decompiled JADX sources at `jadx_output_full/sources/pl/mkrstudio/truefootballnm/`

---

## TABLE OF CONTENTS
1. [Architecture Overview](#1-architecture-overview)
2. [Enums (33)](#2-enums)
3. [Objects / Models (30+)](#3-objects--models)
4. [Competition System](#4-competition-system)
5. [Match Engine](#5-match-engine)
6. [Match Events (47 files)](#6-match-events)
7. [Helpers (15)](#7-helpers)
8. [Generators (1)](#8-generators)
9. [Activities (28 screens)](#9-activities)
10. [Dialogs (8)](#10-dialogs)
11. [Adapters (31)](#11-adapters)
12. [Fragments (3)](#12-fragments)
13. [Views (6)](#13-views)
14. [Interfaces (1)](#14-interfaces)
15. [Database Schema](#15-database-schema)
16. [Event Calendar & Game Flow](#16-event-calendar--game-flow)
17. [Key Formulas & Algorithms](#17-key-formulas--algorithms)

---

## 1. ARCHITECTURE OVERVIEW

### Core Pattern
- **UserData** (extends `MultiDexApplication`) — GOD OBJECT holding all game state
- All model classes implement `Serializable` for save/load
- SQLite database (`data49.png`) stores static data: player names, stadiums, clubs, countries
- Jackson (shaded) JSON library present but primarily uses Java serialization
- Game starts: September 1, 2022 (`GregorianCalendar(2022, 8, 1)`)
- Version: `"5.0"` (latest)

### Package Structure
```
pl.mkrstudio.truefootballnm/
├── activities/      (28 files — screens)
├── adapters/        (31 files — list adapters)
├── dialogs/         (8 files — popup dialogs)
├── enums/           (33 files)
├── fragments/       (3 files)
├── generators/      (1 file — PlayerGenerator)
├── helpers/         (15 files — utilities)
├── interfaces/      (1 file)
├── matchEvents/     (47 files — match simulation chain)
├── objects/         (30+ files including competitions/ and schedules/)
└── views/           (6 files — custom widgets)
```

### Navigation Flow
```
StartActivity → NewGameActivity → MainMenuActivity
                LoadGameActivity ↗
MainMenuActivity tabs: Fixtures | Inbox | Confidence
MainMenuActivity buttons: Continue | Competitions | Ranking | Squad | Tactics | Training | Friendlies | Federation | Save | Settings
SquadActivity (matchToday=true) → MatchActivity → ConferenceActivity → MainMenuActivity
```

---

## 2. ENUMS

### Position
```
GK, SW, LB, CB, RB, LWB, RWB, B, DM, LM, CM, RM, LW, AM, RW, M, CF, F
```

### Shape
```
VERY_GOOD, GOOD, AVERAGE, BAD, VERY_BAD, UNKNOWN
```

### Skill (player generation tier)
```
TOP, MEDIUM, WEAK
```

### CompetitionType
```
WORLD_CUP, WORLD_CUP_QUALIFICATION, CONTINENTAL_CHAMPIONSHIP, CONTINENTAL_CHAMPIONSHIP_QUALIFICATION,
CONTINENTAL_CUP, REGIONAL_CUP, REGIONAL_CUP_QUALIFICATION, FRIENDLY_CUP
```

### EventType
```
LEAGUE_WEEK, COMPETITION_WEEK, COMPETITION_START, COMPETITION_END, DRAW, UPDATE_COMPETITION,
MOVE_TO_HISTORY, OTHER, ARRANGE_FRIENDLY, MAKE_CALL_UPS, FINISH_COMPETITION
```

### MatchEventType
```
YELLOW_CARD, RED_CARD, GOAL, OWN_GOAL, PENALTY_GOAL, INJURY, EXTRA_TIME_WON, PENALTIES_WON, ASSIST
```

### ActionType
```
NORMAL_ACTION, CLOSE_FREE_KICK, FAR_FREE_KICK, CORNER_KICK, PENALTY_KICK,
NOT_SEVERE_COUNTER_ATTACK, NOT_VERY_SEVERE_COUNTER_ATTACK, QUITE_SEVERE_COUNTER_ATTACK,
SEVERE_COUNTER_ATTACK, VERY_SEVERE_COUNTER_ATTACK, INCREDIBLY_SEVERE_COUNTER_ATTACK
```

### Gameplay
```
ULTRA_DEFENSIVE, DEFENSIVE, NORMAL, OFFENSIVE, ULTRA_OFFENSIVE
```

### Frequency
```
EVERY_YEAR, EVERY_4_YEARS_2013, EVERY_4_YEARS_2014, EVERY_4_YEARS_2015, EVERY_4_YEARS_2016,
EVERY_4_YEARS_2023, EVERY_4_YEARS_2024, EVERY_4_YEARS_2025, EVERY_4_YEARS_2026,
EVERY_2_YEARS_2013, EVERY_2_YEARS_2014, ..., EVERY_2_YEARS_2025,
ONLY_2021, ONLY_2022, ONLY_2023, ONLY_2024,
EVERY_4_YEARS_2021_2024, EVERY_2_YEARS_2022_2023,
EVERY_YEAR_NOT_WORLD_CUP
```

### Color
```
WHITE, YELLOW, ORANGE, BLUE, RED, GREEN, BLACK
```

### Faces (ethnicity for name generation)
```
AFRICAN, ARABIC, EUROPEAN, EUROPEAN_BRITISH, EUROPEAN_NORTHERN, EUROPEAN_SOUTHERN,
ORIENTAL, LATIN, AMERICAN, OCEANIAN, CARRIBEAN, CAUCASIAN, INDIAN
```

### Rule (match rules)
```
DRAW_EXTRA_TIME_PENALTIES, FIRST_LEG_EXTRA_TIME_PENALTIES,
SECOND_LEG_EXTRA_TIME_PENALTIES, GROUP_MATCH
```

### Captain, CloseFreeKicks, CornerKicks, FarFreeKicks
```
Captain: NO, YES
CloseFreeKicks: STAY_AWAY, PENALTY_AREA, EXECUTE
CornerKicks: STAY_AWAY, PENALTY_AREA, EXECUTE
FarFreeKicks: STAY_AWAY, PENALTY_AREA, EXECUTE
```

### PenaltyKicks
```
STAY_AWAY, EXECUTE
```

### Shots, Dribbling, Diving
```
Shots: NEVER, SOMETIMES, OFTEN, ALWAYS
Dribbling: NEVER, SOMETIMES, OFTEN
Diving: NEVER, SOMETIMES, OFTEN
```

### Tackling, Passes
```
Tackling: LIGHT, NORMAL, AGGRESIVE
Passes: SHORT_PASSES, MIXED, LONG_PASSES
```

### Pressing, OffsideTraps, TimeWasting
```
Pressing: LOW, NORMAL, HIGH
OffsideTraps: NEVER, ALWAYS
TimeWasting: NEVER, WHILE_LEADING, ALWAYS
```

### DensityInPenaltyArea
```
INCREDIBLY_HIGH, VERY_HIGH, HIGH, QUITE_HIGH, NOT_VERY_HIGH, NOT_HIGH, NONE
```

### SeverityOfBallLoss
```
INCREDIBLY_SEVERE, VERY_SEVERE, SEVERE, QUITE_SEVERE, NOT_VERY_SEVERE, NOT_SEVERE
```

### Parameter (player attributes)
```
GOALKEEPING, TACKLING, STRENGTH, HEADING, PASSING, CROSSING, TECHNIQUE, AGILITY, SHOOTING
```

### SortType
```
BY_SELECTION, BY_POSITION, BY_FORM, BY_SKILL
```

### SuspensionType
```
WORLD_CUP, CONTINENTAL_CHAMPIONSHIP, WORLD_CUP_QUALIFICATION, CONTINENTAL_CHAMPIONSHIP_QUALIFICATION
```

### ZoneType
```
EUROPEAN, ASIAN, AFRICAN, OCEANIAN, NORTH_AMERICAN, SOUTH_AMERICAN,
WEST_AFRICAN, EAST_AFRICAN, SOUTH_AFRICAN, ARAB, WORLD
```

### CompetitionGoal
```
TROPHY, TOP4, PLAYOFF, NOTHING
```

### MatchGoal
```
BIG_WIN, WIN, DRAW, SMALL_LOSS
```

---

## 3. OBJECTS / MODELS

### Player (base class)
```dart
class Player implements Serializable {
  byte age;
  boolean edited;
  Position firstPosition;
  Injury injury;           // private
  String name;
  Country nationality;
  Position secondPosition;
  byte skill;              // 1-99
  Suspension suspension;   // private
  byte condition = 100;    // 0-100 fatigue
  int caps = 0;
  int goals = 0;
  Shape shape = AVERAGE;
  byte selection = -1;     // -1=unselected, 0-10=starting, 11-17=bench
  boolean unavailable = false;
}
```
**Key methods:**
- `isSuspended(CompetitionType)` → bool
- `isInjured()` → bool
- `heal()` → clears injury
- `recover(int howMuch, Random, byte recoveryLevel)` → adds condition; recovery scale: level 1→10, level 10→42
- `possiblyInjure(byte medicalServicesLevel, Random, Context, UserData, boolean training)`
- `improve()` / `worsen()` → age-based skill progression
- `updateShape()` → Markov-chain random walk across shapes
- `calculateValue(int) → int` — tiered multiplier based on skill brackets
- `getLastName()` → splits name on space, returns last part

### CompletePlayer (extends Player)
```dart
class CompletePlayer extends Player {
  byte agility;
  byte charisma;
  Club club;
  byte crossing;
  byte experience;
  byte goalkeeping;
  byte heading;
  byte passing;
  byte shooting;
  byte strength;
  byte tackling;
  byte technique;
  byte morale = 50;         // 0-100
  boolean askedToChangeClub = false;
  boolean naturalized = false;
  boolean unhappyMessageSent = false;
  byte daysToNextCall = 0;
}
```
**Key methods:**
- `getClubStatus()` → byte 1-6 (skill vs club.skill ratio)
- `improve()` / `worsen()` → recalculates sub-stats when skill changes
- `changeMorale(byte delta)` → diminishing returns at extremes

### Team
```dart
class Team {
  Country country;
  Tactics tactics;
  Training training = AI_TRAINING;
  List<Player> players;
}
```
**Key methods:**
- `makeStartingLineup(Competition, Tactics)` → sorts by skill, assigns by position match
- `getGoalScorer(Tactics)` → weighted random by offensive position value
- `getAssistant(Tactics, Player scorer)` → 1/3 chance of null (no assist)
- `getBench()` → players with selection 11-17
- `getStartingLineup()` → players with selection 0-10
- `makeSelections()` → selects 23 from country pool: 3 GK, 4 CB, 2 LB, 2 RB, variable midfielders (2-4), 2 LW, 2 RW, 3 CF
- Default tactics: ENG/ITA → 4-4-2, others → 4-5-1

### Match
```dart
class Match {
  Team homeTeam, awayTeam;
  boolean homeTeamWonByPenalties, awayTeamWonByPenalties;
  boolean homeTeamWonInExtraTime, awayTeamWonInExtraTime;
  Competition competition;
  int day;
  Stadium venue;
  byte week;
  int year;
  byte homeResult = -1;    // -1 = not played yet
  byte awayResult = -1;
}
```
**Key methods:**
- `simulateMatch(UserData)` → AI match sim using probability tables
- `isExtraTime(Rule)` → checks if rule allows extra time
- `arePenalties(Rule)` → checks if rule allows penalty shootout
- `getDate()` → formatted date string
- `getRule()` → returns competition week rule or DRAW for friendlies

### Country
```dart
class Country {
  String code;             // 3-letter ("BRA", "ENG", etc.)
  Zone continent;
  Faces faces;
  byte nationalStadiumPercentage;
  Team nationalTeam;
  Color primaryColor, secondaryColor;
  int rankingPoints;       // init: 2000 - ranking * 5
  float skill;             // e.g. 9.5 for top teams
  List<Stadium> stadiums;
  List<Stadium> futureStadiums;
  List<Club> clubs;
  List<Player> players;
  byte generationStage = 0;
}
```

### Tactics
```dart
class Tactics {
  Formation formation;
  Gameplay gameplay;
  IndividualOrders[11] individualOrders;
  OffsideTraps offsideTraps;
  Pressing pressing;
  TimeWasting timeWasting;
}
```
**Static instances:** `AI_TACTICS_451`, `AI_TACTICS_442`, `USER_TACTICS_451`, `USER_TACTICS_442`
**Key methods:**
- `getPenaltyKickTaker()` → finds player with PenaltyKicks.EXECUTE
- `getCloseFreeKickTaker()` / `getFarFreeKickTaker()` / `getCornerKickTaker()`
- `getParametersAfterCloseFreeKick()` → returns SeverityOfBallLoss + DensityInPenaltyArea

### Formation
```dart
class Formation {
  String name;
  Position[11] positions;
}
```
**Static formations (16 total):**
- `REGULAR_442`, `OFFENSIVE_442`, `DIAMOND_442`
- `REGULAR_532`, `DIAMOND_532`
- `REGULAR_541`, `DIAMOND_541`
- `REGULAR_433`
- `REGULAR_451`, `DIAMOND_451`, `DIAMOND_451_2`
- `REGULAR_352`
- From `FormationHelper`: `REGULAR_343`, `DIAMOND_343`, `REGULAR_3421`, `REGULAR_352_v2`

### IndividualOrders
```dart
class IndividualOrders {
  Shots shots;
  Dribbling dribbling;
  Tackling tackling;
  Passes passes;
  CornerKicks cornerKicks;
  FarFreeKicks farFreeKicks;
  CloseFreeKicks closeFreeKicks;
  PenaltyKicks penaltyKicks;
  Captain captain;
  Diving diving;
}
```

### Training
```dart
class Training {
  byte ballPossession = 5;
  byte setPieces = 5;
  byte fitness = 5;
  byte defending = 5;
  byte attacking = 5;
  byte mental = 5;
  // Total sum must be ≤ 30
}
```

### UserData (GOD OBJECT — extends MultiDexApplication)
```dart
class UserData {
  // Core state
  Country chosenCountry;
  List<Country> countries;
  List<Zone> zones;
  Time time;
  String playerName;
  String version = "5.0";
  
  // Match tracking
  List<ArchivedMatch> archivedMatches;
  List<Competition> competitions;
  List<Match> friendlies;
  Match currentMatch;
  List<Match> currentMatches, previousMatches;
  
  // Messaging
  List<Message> messages, futureMessages;
  
  // Manager state
  byte federationConfidence = 50;   // 0-100
  byte fansConfidence = 50;         // 0-100
  boolean selectionsMade;
  boolean gameOver;
  
  // Goals
  MatchGoal currentMatchGoal;
  CompetitionGoal currentCompetitionGoal;
  
  // Analysis
  List<TeamAnalysis> analyzedTeams;
  
  // Competition qualifiers (lists of qualified teams per continent)
  List<Team> europeanWCQTeams, southAmericanWCQTeams, asianWCQTeams, etc.;
  
  // Weekly data
  Map<String, Country> hosts;
  Map<String, Integer> rankingCurrentChanges, placeChanges, scoreChanges;
  
  // Upgrades
  byte recoveryLevel = 5;        // 1-10
  byte medicalServicesLevel = 5;  // 1-10
  
  // Interviews & Media
  List<Interview> interviews;
  List<Journalist> journalists;
  
  // Job system
  List<JobOffer> jobOffers;
  boolean automaticFriendlyArranges;
  List<FriendlyProposal> friendlyProposals;
  
  // Records
  List<Trophy> trophies;
  List<YearRank> highestRanks, lowestRanks;
  
  // Editor
  EditedData editedData;
  boolean randomNames;
  
  // Available weeks per zone for scheduling friendlies
  List<List<Integer>> availableWeeksForZones;  // daysWeeksZone1-6
}
```
**Key method: `init()`:**
1. Sets version "5.0"
2. Creates initial competitions: WorldCup2022, NationsCup2022, AmericaNationsCup2022, AfricaCupQ2022, etc.
3. Generates players: 50 MEDIUM + 55 TOP for chosen country
4. 25 TOP for elite nations: BRA, ESP, GER, ARG, NED, ITA, ENG, FRA, POR, RUS, UKR, CRO, BEL, SWE, CIV, URU, COL
5. `calculateKnowLevel()` / `calculateFormationKnowLevel()` → returns int modifier for match

### Zone
```dart
class Zone {
  List<Country> countries;
  int id;
  String name;
}
```
Zone IDs: 0=world, 1=europe, 2=south_america, 3=north_america, 4=asia, 5=africa, 6=oceania

### Stadium
```dart
class Stadium {
  int capacity;
  String city;
  Country country;
  byte importance;
  int year;          // -1 for existing, future year for planned
}
```

### Club
```dart
class Club {
  String name;
  int playerCount = 0;  // max 25
  float skill;
}
```

### Time
```dart
class Time {
  GregorianCalendar calendar;  // init: Sept 1, 2022
  EventCalendar eventCalendar;
}
```
Format: `"YYYY.MM.DD"`, Week-based with Monday as first day.

### Event
```dart
class Event {
  byte weekOfYear;
  int dayOfWeek;
  String name;
  byte number;
  EventType type;
  Frequency frequency;
}
```

### EventCalendar
Contains 100+ `Event` entries scheduling all competitions globally. Events specify week, day, competition name, event number, type, and frequency.

### Draw
```dart
class Draw {
  String competitionId;
  Team[][] groups;
  Country host;
  List<List<Country>> pots;
  int year;
}
```

### Group
```dart
class Group {
  String code;
  int[] highlightedPlaces;  // promotion spots
  List<Team> teams;
  List<Week> weeks;
}
```
**Key method:** `getOrder(Team withoutTeam)` → calculates standings by: points (W×3+D), then goal difference, then goals scored.

### Week
```dart
class Week {
  String code;
  List<Match> matches;
  Rule rule;
}
```

### CompetitionRecord
```dart
class CompetitionRecord {
  Team team;
  byte wins, draws, losses;
  int goalsScored, goalsLost;
}
```

### ArchivedMatch
```dart
class ArchivedMatch {
  Team homeTeam, awayTeam;
  int attendance;
  Stadium venue;
  byte homeResult, awayResult;
  Formation formation;
  MatchReport report;
  List<Player> userPlayers;
  String date;
  String competitionId;
}
```

### MatchReport
```dart
class MatchReport {
  ArrayList<MatchReportEvent> events;  // capacity 30
}
```
Methods: `getStatsForPlayer(Player, MatchEventType)`, `deleteEventsAfterRedCard()`, `sort()`, `getSecondYellowCardTime(Player)`

### MatchReportEvent
```dart
class MatchReportEvent {
  Player player;
  Team team;
  byte time;       // minute
  MatchEventType type;
}
```

### Injury
```dart
class Injury {
  int daysLeft;
  int daysToRecover;     // random 20-320, divided by medicalServicesLevel (min 8)
  String description;
}
```

### Suspension
```dart
class Suspension {
  int description;
  byte matchesLeft;
  byte matchesSuspended;
  SuspensionType type;
}
```

### Message
```dart
class Message {
  String authorId;      // "assistant", "chairman", etc.
  List<String> contentIds;
  List<List<String>> contentParams;
  String date;
  boolean pressArticle;
  boolean read;
  List<String> titleIds;
  List<List<String>> titleParams;
}
```

### Interview
```dart
class Interview {
  String date;
  Player player;          // for player interviews
  Journalist journalist;  // for press conferences
  List<InterviewQuestion> questions;
  List<String> answers;
}
```

### InterviewQuestion
```dart
class InterviewQuestion {
  String questionId;   // string key for localization
  Object param;
}
```

### Journalist
```dart
class Journalist {
  String name;
  String face;           // drawable resource name
  boolean known = false;
  int relationsWithPlayer = 50;  // 0-100
}
```
Methods: `improveRelations()` +20, `worsenRelations()` -20

### TeamAnalysis
```dart
class TeamAnalysis {
  Team analyzedTeam;
  String dateStarted;
  List<AnalysisResult> analysisResults;
  int daysLeftToResults = 30;
  int daysLeftToExpire = 90;
  boolean finished = false;
}
```
`generateResults()` → creates 2 AnalysisResults (one recommended, one not) with random tactical suggestions. AI team tactics influenced by country skill.

### AnalysisResult
```dart
class AnalysisResult {
  boolean recommended;
  Formation formation;
  Gameplay gameplay;
  Pressing pressing;
  TimeWasting timeWasting;
  OffsideTraps offsideTraps;
}
```

### Trophy
```dart
class Trophy {
  String competitionId;
  int year;
}
```

### JobOffer
```dart
class JobOffer {
  Country country;
  byte daysLeft;
}
```

### FriendlyProposal
```dart
class FriendlyProposal {
  Country rival;
  int week;
  int year;
  boolean home;
  byte daysToResponse;
}
```

### EditedData
```dart
class EditedData {
  HashMap<String, List<PlayerStub>> editedPlayers;  // countryCode → playerStubs
  String version;
}
```
Contains ~48 countries worth of fictional-named real-world player data (version 1.0 → 5.0 migration).

### PlayerStub
```dart
class PlayerStub {
  String name;
  byte age;
  String nationality;    // 3-letter code
  String team;           // club name
  Position position;
  byte skill;           // 1-99
  int caps;
  int goals;
}
```

### Name
```dart
class Name {
  String name;
  int chance;    // weighted probability for first name selection
}
```

### YearRank
```dart
class YearRank {
  int year;
  int rank;
}
```

### SavedGame
```dart
class SavedGame {
  File binFile;
  File infoFile;
  String name;
  long lastModified;
  boolean isExternal;
}
```

### PlayerStatsTableItem
```dart
class PlayerStatsTableItem {
  Player player;
  int result;
}
```

---

## 4. COMPETITION SYSTEM

### Competition (base class)
```dart
class Competition {
  String id;
  CompetitionType type;
  int year;
  Zone zone;
  boolean finished = false;
  boolean started = false;
  int currentWeek = 0;
  List<PlayerStatsTableItem> scorers, apps, assists, yellowCards, redCards;
}
```
**Overridable methods:** `getGroupPhase1/2/3()`, `getKnockoutPhase0/1/2()`, `hasGroupPhase1/2/3()`, `hasKnockoutPhase0/1/2()`, `getTodayMatches(Time)`, `getMatches(dates, team)`, `getCurrentGroupOrWeek(Country)`, `getNumberOfWeeks()`, `getHost()`

**Built-in methods:**
- `addToStats(Player, MatchEventType, howMany, UserData)` — tracks scorers/assists/cards/apps
- `getMatchesOfTeam(Team)` — searches all phases
- `getAllTeams()` — collects all participants
- `getMaxSkill()` — highest country skill in tournament
- `getTeamWins/Draws/Losses/GoalsScored/GoalsLost(Team)`
- `doesTeamCompete(Team)`

### Competition Subclasses (100+ files)
Located in `objects/competitions/`. Each is a specific tournament format:
- **WorldCup2022** — 32-team tournament with group + knockout
- **EuropaCup2024** — European championship
- **NationsCup** — UEFA Nations League format
- **Various qualifications**: WCQ_Europe, WCQ_SouthAmerica, WCQ_Asia, etc.
- **Regional cups**: AfricaCup, SouthAfricaCup, SouthEastAsiaCup, OceaniaCup, etc.
- Each defines its own group/knockout structure, scheduling, and qualified teams

### Schedule System (80+ files in `objects/schedules/`)
Each schedule defines match fixtures for a specific competition format.

---

## 5. MATCH ENGINE

### Dual System
1. **AI vs AI** (`Match.simulateMatch()`) — probability tables
2. **User matches** (`MatchActivity`) — real-time event chain

### AI Match Simulation (`Match.simulateMatch()`)
- Home advantage: `homeSkill × 1.035`, `awaySkill × 0.965`
- Skill difference determines score distribution (7 tiers: 80/50/40/30/20/10/0 gap)
- Result matrix produces home/away goals
- Post-score: assigns goal scorers (weighted by position), assists (1/3 no assist)
- Yellow cards: random 0-3 per team, red cards: ~1/20 chance
- All players get caps incremented (starting + bench top 5)

### User Match Simulation (`MatchActivity`)
**Timing:**
- `matchSpeed` = configurable (default 325ms per game minute)
- `commentarySpeed` = matchSpeed × 4 (min 200ms)
- Half-time at 45', full-time at 90', extra time to 120'
- Added time: 1st half 0-2min, 2nd half 2-5min

**Substitution limit:** 5 (competitive), 6 (friendlies)

**Per-minute loop (`runOneMinute()`):**
1. Exhaust players (reduce condition)
2. Update possession bar
3. Check for half-time/full-time/extra-time breaks
4. Process pending substitution announcements
5. AI rival substitutions (after 60', 1/5 chance competitive, 1/10 friendly)
6. Pick random event from probability array (16 elements)

**Event distribution (from `MatchHelper.getPossibilities()`):**
Returns `float[16]`:
- [0-1] = action probability (home/away)
- [2-3] = yellow card (home/away)
- [4-5] = red card (home/away)
- [6-7] = penalty kick (home/away)
- [8-9] = close free kick (home/away)
- [10-11] = far free kick (home/away)
- [12-13] = corner kick (home/away)
- [14-15] = injury (home/away)

**Match skill calculation (`MatchHelper.getMatchSkill()`):**
```
For each position in formation:
  base = player.skill
  base -= (100 - player.condition) / 3
  if shape == VERY_GOOD: +6
  if shape == GOOD: +3
  if shape == AVERAGE: 0
  if shape == BAD: -3
  if shape == VERY_BAD: -6
  clubStatus adjustment: (status - 4) * 2
totalSkill = 100 + average(all position skills)
```

**Modifiers:**
- Morale: all > 90 → ×1.05, all < 10 → ×0.95
- Venue: home → ×1.035, away → ×0.965
- Team analysis: formation match ±5%, gameplay/pressing ±2%, offside/timeWasting ±0.8%

### Attendance Calculation
```
base% = f(competitionType, matchAttractiveness)
  World Cup: 160%
  Friendly: 35% + attractiveness
  WCQ/CCQ: 75% + attractiveness
  Regional Cup: 90%
  Continental Cup: 70%
attractiveness = (fansConfidence/2 - 25) + (awaySkill * 5 - 25)
attendance = (base% × venue.capacity / 100) × random(0.9 to 1.1)
capped at [0, venue.capacity]
```

### Penalties Mode
When match ends 120' with draw under penalty rules → `penaltiesMode = true`

---

## 6. MATCH EVENTS (47 files)

### Event Chain Architecture
All inherit from `MatchEvent` base class:
```dart
class MatchEvent {
  Context context;
  int delay;
  Player player;
  Team team;
}
```
Key methods: `getPlayerForAction()`, `getPlayerForTackle()`, `getGoalScorer()`, `getOwnGoalScorer()`, `getGoalkeeper()`

### Full Event Chain Map
```
ActionStart
  ├── PassToLeftSide (15%)
  ├── PassToCenter (15%)
  ├── PassToRightSide (15%)
  ├── PossesionLeftSide (15%)
  ├── PossesionCenter (15%)
  ├── PossesionRightSide (15%)
  └── PassFarFromPenaltyArea (10%)

Each Pass/Possesion → one of:
  ├── CrossFromLeft / CrossFromRight
  ├── DribblingCenter / DribblingLeftSide / DribblingRightSide
  ├── PassInPenaltyArea
  ├── PassIntoPenaltyArea
  └── BallLoss → CounterAttack

Crosses/Dribbles/Passes → Shot types:
  ├── DistanceShot
  ├── HeaderShot
  ├── HeelShot
  ├── HighShot
  ├── LowShot
  ├── TechnicalShot
  ├── OneOnOne
  └── SecondShot

Shots → Outcomes:
  ├── Goal (with offside check: 7%, ×1.75 if OffsideTraps.ALWAYS)
  ├── KeeperSave → possible ChaosInPenaltyArea → GoalAfterChaos
  ├── KeeperReflect → possible CornerKick or ChaosInPenaltyArea
  ├── ShotMissed
  ├── OffTheBar → possible SecondShot
  └── OwnGoal

Special events:
  ├── CloseFreeKick (direct shot or pass into box)
  ├── FarFreeKick (cross or direct shot)
  ├── CornerKick (cross into box)
  ├── PenaltyKick (direct shot, 75% score rate base)
  ├── YellowCard
  ├── SecondYellowCard → RedCard
  ├── RedCard
  ├── Injury → Substitution
  ├── Offside
  └── Substitution

BallLoss → CounterAttack:
  Severity based on Gameplay + SeverityOfBallLoss
  Routes to attack from the other side
```

### Goal Event Details
```dart
class Goal extends MatchEvent {
  Player assistant;
  boolean canBeOffside;
  Team defendingTeam;
  boolean offside;
  boolean penalty;
}
```
- Offside check: 7% base, ×1.75 with OffsideTraps.ALWAYS
- Updates score, adds MatchReportEvent, competition stats
- Commentary varies by score differential and game time

---

## 7. HELPERS

### MatchHelper
- `getMatchSkill(Team, Tactics)` → float total skill
- `isPositionOffensive(Position)` → byte 0-4 weight
- `getPossibilities(...)` → `float[16]` probability array
- `calculateAggression()` → based on tackling style distribution
- `getPossibilityForInjury/CornerKick/FarFreeKick/CloseFreeKick()`

### EventLauncher
- `executeEvent(Event, UserData, Context)` → massive dispatcher
- Routes by event name × event type
- Handles: UPDATE_COMPETITION → init knockout rounds
- DRAW → create new competition + draw
- MAKE_CALL_UPS → prepare squad selection
- FINISH_COMPETITION → reset state
- MOVE_TO_HISTORY → archive competition

### CompetitionHelper
- `getZone(String competitionId)` → int (0=world, 1=europe, 2=south_america, 3=north_america, 4=asia, 5=africa, 6=oceania)

### DataBaseHelper (SQLite)
- `getFirstNamesForCountry(code)` → `List<Name>`
- `getLastNamesForCountry(code)` → `List<String>`
- `getAllZones()` → `List<Zone>`
- `getAllCountries(zones, context)` → `List<Country>`
- `addClubsToCountries(countries)` → populates clubs from DB
- `addStadiumsToCountries(countries)` → populates stadiums + future stadiums
- `addRegionalBelongingsToCountries(countries, zones)`
- `getAllPlayers()` → `Map<String, List<PlayerStub>>` (country → stubs)
- Database file: `data49.png` (disguised SQLite)

### MessageHelper
Factory methods for all message types:
- `buildInjuryMessage()`, `buildChairmanStartingMessage()`, `buildGameOverMessage()`
- `buildTournamentGoalMessage()`, `buildNewStadiumArticle()`, `buildFriendlyMatchArticle()`
- `buildGroupRivalsKnownArticle()`, `buildNewRankingArticle()`
- `buildCallUpsMadeArticle()` — detailed squad announcement with GK/DEF/MID/FWD sections
- `buildPlayerUnhappyNotCalledUpArticle()` — 4 variants
- `buildPlayerThankfulForTrustArticle()`
- `buildFriendlyProposalRejectedArticle()`

### TeamHelper
- `isPositionOffensive(Position)` → byte: GK=0, CB/SW=1, LB/RB/DM=2, WB/CM/LM/RM=3, else=10

### AchievementHelper
- 32 achievements with points array and requirement array
- `achievementPts = [1,1,1,1,3,5,10,10,10,10,15,40,50,50,50,50,50,75,75,100,100,100,100,100,200,200,250,250,500,750,1000,1500]`
- `achievementReq = [1,1,1,1,1,3,3,10,20,99,10,6,50,10,1,100,50,100,25,10,100,10,25,100,100,50,25,50,500,100,150,100]`
- Persisted via SharedPreferences

### FormationHelper
Additional formations not in Formation.java:
- `getRegular343()`: GK,LB,CB,RB,LM,CM,CM,RM,CF,CF,CF
- `getDiamond343()`: GK,LB,CB,RB,LM,DM,AM,RM,CF,CF,CF
- `getRegular3421()`: GK,LB,CB,RB,LM,CM,CM,RM,LW,RW,CF
- `getRegular352()`: GK,CB,CB,CB,LWB,DM,DM,RWB,AM,CF,CF

### PositionHelper
`getImportantParameter(Position)` → weighted `List<Parameter>`:
- GK: GOALKEEPING×10, PASSING×2, STRENGTH×1
- CB/SW: TACKLING×12, STRENGTH×12, HEADING×7, PASSING×6, CROSSING×1, TECHNIQUE×1, AGILITY×1, SHOOTING×1
- LB/RB/LWB/RWB: TACKLING×10, STRENGTH×10, HEADING×2, PASSING×7, CROSSING×4, TECHNIQUE×2, AGILITY×3, SHOOTING×1
- DM: TACKLING×12, STRENGTH×10, HEADING×8, PASSING×8, CROSSING×1, TECHNIQUE×2, AGILITY×2, SHOOTING×4
- LM/RM: TACKLING×2, STRENGTH×1, HEADING×2, PASSING×8, CROSSING×12, TECHNIQUE×3, AGILITY×6, SHOOTING×5
- CM: TACKLING×5, STRENGTH×5, HEADING×4, PASSING×7, CROSSING×1, TECHNIQUE×3, AGILITY×2, SHOOTING×5
- LW/RW: TACKLING×1, STRENGTH×2, HEADING×2, PASSING×3, CROSSING×5, TECHNIQUE×5, AGILITY×5, SHOOTING×5
- AM: TACKLING×1, STRENGTH×2, HEADING×2, PASSING×5, CROSSING×3, TECHNIQUE×5, AGILITY×5, SHOOTING=5
- CF: TACKLING×1, STRENGTH×4, HEADING×6, PASSING×2, CROSSING×1, TECHNIQUE×5, AGILITY×4, SHOOTING×10

### StringHelper
- `getCompetitionName(id, context)` → localized string
- `getZoneName(key, context)` → localized zone name

### ColorHelper
- `getPositionColor(Position)` → Android color int by position category

### LocaleHelper
- Handles custom locale configuration for multi-language support

### FontHelper, EditorHelper, MoneyHelper
Utility classes for font loading, player editor management, and value formatting.

---

## 8. GENERATORS

### PlayerGenerator
**`generatePlayersForCountry(dbh, country, context, howMany, skill, zones, completePlayers, editedData, randomNames)`**

1. Gets first/last names from DB for country code
2. If TOP skill && editedData has entries for country, uses player stubs
3. Creates `howMany` random players, sorts by skill
4. Replaces with edited players where applicable

**`generatePlayer()`:**
- Random age: 16-37
- Position: `getRandomPosition()` — weighted random
- Skill: `calculateSkill(countrySkill, tier)`
  - TOP: `countrySkill × 10 ± random(20-30)`
  - MEDIUM: `countrySkill × 10 - 15 to +5`
  - WEAK: lower range
- Sub-stats: uses `PositionHelper.getImportantParameter()` to weight attributes
- Experience: `calculateExperience()` — based on age
- Caps: `calculateCaps(skill, teamSkill, experience)` — skill vs team average + experience factor
- Goals: `calculateGoals(position)` — position-weighted: CF/225, AM-RW-LW/300, CM-LM-RM/400, DM/800
- Charisma: `calculateCharisma()`
- Shape: uniform random across 5 values

**Club assignment (`chooseClub()`):**
- South American players: 75% prefer European clubs
- Other continents: 25% prefer European if skill > 2.5
- Prefers domestic clubs otherwise
- Assigns to club with `playerCount < 25`

---

## 9. ACTIVITIES (28 Screens)

| Activity | Purpose |
|---|---|
| **StartActivity** | Main menu: New Game, Load Game, Editor, Achievements, Language, About |
| **NewGameActivity** | Country selection (zone spinner → country spinner), random/edited names toggle |
| **LoadGameActivity** | Load saved games from internal/external storage |
| **MainMenuActivity** | Hub with tabs (Fixtures/Inbox/Confidence), Continue button advances day |
| **MatchActivity** | Live match simulation with real-time commentary, possession bar, subs/tactics buttons |
| **SquadActivity** | 23-player squad management, position assignment, sort (skill/shape/position/form) |
| **TacticsActivity** | Formation/Gameplay/Pressing/TimeWasting/OffsideTraps/IndividualOrders configuration |
| **TrainingActivity** | 6 training sliders (fitness/setPieces/ballPossession/attacking/defending/mental), sum ≤ 30 |
| **SelectionsActivity** | Browse all country players, filter by position, call up players |
| **SubsActivity** | In-match substitution interface |
| **FriendliesActivity** | Arrange friendly matches: pick country, date, venue (home/away) |
| **ConferenceActivity** | Post-match press conference with journalist questions and answer choices |
| **DrawActivity** | Competition draw display |
| **FixturesTablesActivity** | Competition fixtures, group tables, knockout brackets |
| **RankingActivity** | FIFA-style world ranking display |
| **StatsActivity** | Competition statistics (scorers, assists, etc.) |
| **PlayerStatsActivity** | Individual player statistics |
| **FederationActivity** | Federation-related management |
| **OpponentsActivity** | View/analyze rival teams |
| **EditorActivity** | Player editor (add/modify player stubs) |
| **EditPlayerActivity** | Edit individual player details |
| **AchievementsActivity** | 32 achievements with progress tracking |
| **SaveGameActivity** | Save game to internal/external storage via Java serialization |
| **SettingsActivity** | Match speed, sound, language, etc. |
| **CallUpsActivity** | Squad call-up management |
| **JobOffersActivity** | Accept/decline job offers from other countries |
| **U21Activity** | Under-21 team management |
| **RateActivity** | App rating prompt |

### Key Settings (SharedPreferences)
| Key | Default | Description |
|---|---|---|
| `matchSpeed` | 325 | ms per game minute |
| `sound` | true | Crowd sounds on/off |
| `language` | device locale | UI language |
| `backgrounds` | true | Background images |

---

## 10. DIALOGS (8)

| Dialog | Purpose |
|---|---|
| **PlayerInfoDialog** | Detailed player info popup (stats, club, position, value) |
| **AssistantDialog** | AI assistant suggestions for squad/tactics/training (3 modes) |
| **InterviewDialog** | Player interview with questions and response choices |
| **MessageDialog** | Display inbox messages (press articles + chairman messages) |
| **AnalysisResultDialog** | Show team analysis results (recommended tactics) |
| **SelectStadiumDialog** | Stadium selection for friendly matches |
| **TeamInfoDialog** | Opposition team information display |
| **ChooseLanguageDialog** | Language selection with 24 languages |

---

## 11. ADAPTERS (31)

List/grid adapters for ListView/Spinner rendering:
`CountrySpinnerNewGameAdapter`, `DefaultSpinnerAdapter`, `FriendliesAdapter`, `IndividualOrdersAdapter`, `MatchReportAdapter`, `MatchSquadAdapter`, `PagerAdapter`, `SavedGameAdapter`, `SelectionsAdapter`, `SquadAdapter`, and more for rankings, stats, fixtures, groups, etc.

---

## 12. FRAGMENTS (3)

| Fragment | Purpose |
|---|---|
| **FixturesFragment** | Today's fixtures display in MainMenuActivity tab |
| **InboxFragment** | Message inbox in MainMenuActivity tab |
| **ConfidenceFragment** | Federation + fans confidence display in MainMenuActivity tab |

---

## 13. VIEWS (6 Custom Widgets)

| View | Purpose |
|---|---|
| **CustomFontTextView** | TextView with custom Exo-Medium font |
| **CustomFontButton** | Button with custom font |
| **CustomFontEditText** | EditText with custom font |
| **CustomFontRadioButton** | RadioButton with custom font |
| **ValuePicker** | ±1 picker widget (used for training sliders) |
| **OnSwipeTouchListener** | Swipe gesture detector |

---

## 14. INTERFACES

### ShowPlayerContext
```dart
interface ShowPlayerContext {
  void showPlayerInfo(int position);
}
```
Implemented by `SquadActivity` for player info popup callback.

---

## 15. DATABASE SCHEMA

Database file: `data49.png` (SQLite disguised as image)

### Tables (inferred from queries)
```sql
-- Player names
first_names (name TEXT, chance INT, nationality TEXT)
last_names (name TEXT, nationality TEXT)

-- Geographic
zones (id INT, zone_name TEXT)
countries (code TEXT, continent_id INT, skill REAL, ranking INT, 
           national_stadium_percentage INT, primary_color TEXT, 
           secondary_color TEXT, faces TEXT)
regional_zones_belonging (country_code TEXT, zone_id INT)

-- Venues
stadiums (city TEXT, capacity INT, importance INT, country TEXT)
future_stadiums (city TEXT, capacity INT, importance INT, year INT, country TEXT)

-- Clubs
teams (name TEXT, skill REAL, country TEXT)

-- Pre-defined players (for edited data)
players (name TEXT, club TEXT, age INT, country TEXT, position TEXT, 
         skill INT, caps INT, goals INT)
```

### Asset Files
- `countries.sql` / `countries.txt` — country data
- `players.csv` / `players.txt` — player definitions
- `teams.csv` — club data

---

## 16. EVENT CALENDAR & GAME FLOW

### Day Progression
When user presses "Continue" in MainMenuActivity:
1. `Time.nextDay()` advances calendar by 1 day
2. `Time.getTodayEvents()` returns events for today
3. Each event processed by `EventLauncher.executeEvent()`
4. Events may trigger: competitions starting, draws, call-ups, matches, etc.
5. Player recovery (condition + daily healing)
6. Injury/suspension countdown
7. Friendly proposals processed (accept/reject after `daysToResponse`)
8. Future messages delivered on their date
9. New players generated when `generationStage` changes
10. Rankings update periodically

### Match Day Flow
1. MAKE_CALL_UPS event → user selects squad → `selectionsMade = true`
2. Match day → SquadActivity (matchToday=true) → assign starting lineup
3. → MatchActivity (real-time 90/120 min simulation)
4. → ConferenceActivity (press conference)
5. → Return to MainMenuActivity
6. Match archived, stats updated, confidence adjusted

### Confidence System
- `federationConfidence` (0-100): affected by match results vs expectations
- `fansConfidence` (0-100): affected by results and public perception
- Game over when confidence drops too low

### Competition Annual Cycle
Events scheduled by week/day across the year. Major events include:
- **September**: Season start, WCQ matches
- **October-November**: WCQ + Continental qualifiers
- **January-February**: Asian/African cups
- **March**: Friendlies window, qualifiers
- **June-July**: World Cup / Continental Championships (every 4 years)
- **September-November**: New qualification cycle
- Rankings update after each international window

---

## 17. KEY FORMULAS & ALGORITHMS

### Player Skill Generation
```
baseSkill = country.skill * 10
if TOP: skill = baseSkill + random(-20, 30)
if MEDIUM: skill = baseSkill + random(-15, 5)
if WEAK: skill = lower range
Clamped to [1, 99]
```

### Match Skill Calculation
```
For each starting player:
  positionSkill = player.skill
  positionSkill -= (100 - condition) / 3
  positionSkill += shapeBonus    // +6/+3/0/-3/-6
  positionSkill += (clubStatus - 4) * 2
matchSkill = 100 + average(allPositionSkills)
```

### Home Advantage
```
homeTeamSkill *= 1.035
awayTeamSkill *= 0.965
```

### AI Match Score Distribution
```
skillDiff = homeSkill - awaySkill
Brackets: 80, 50, 40, 30, 20, 10, 0 point gaps
Each bracket has probability matrix for (homeGoals, awayGoals)
```

### Player Value Calculation
```
value = skill * multiplier_by_bracket * age_factor
Higher skill → exponentially higher value
```

### Ranking Points
```
Initial: 2000 - ranking * 5
Changes after each match based on result + opponent strength
```

### Recovery Formula
```
recoveryAmount = baseRecovery(recoveryLevel)
Level 1 → 10, Level 5 → 22, Level 10 → 42
Applied daily to all players
```

### Injury Duration
```
baseDays = random(20, 320)
actualDays = baseDays / medicalServicesLevel
minimum = 8 days
```

### Club Status
```
ratio = player.skill / club.skill
Status 1: very overqualified
Status 6: very underqualified
Affects match skill by (status - 4) * 2
```

### Shape Transition (Markov Chain)
```
From VERY_GOOD: 60% stay, 40% → GOOD
From GOOD: 30% → VERY_GOOD, 40% stay, 30% → AVERAGE
From AVERAGE: 25% → GOOD, 50% stay, 25% → BAD
From BAD: 30% → AVERAGE, 40% stay, 30% → VERY_BAD
From VERY_BAD: 40% → BAD, 60% stay
```

### Action Start Distribution
```
PassToLeftSide: 15%
PassToCenter: 15%
PassToRightSide: 15%
PossesionLeftSide: 15%
PossesionCenter: 15%
PossesionRightSide: 15%
PassFarFromPenaltyArea: 10%
```

### Offside Check
```
baseChance = 7%
if OffsideTraps == ALWAYS: chance *= 1.75
```

### Morale System
```
changeMorale(delta):
  if morale > 80 and delta > 0: diminishing returns
  if morale < 20 and delta < 0: diminishing returns
  clamp(0, 100)
```

---

## LOCALIZATION

24 supported languages:
Bosnian, Czech, German, Greek, English, Spanish, French, Croatian, Korean, Indonesian, Italian, Hungarian, Khmer, Malay, Dutch, Polish, Portuguese, Romanian, Russian, Serbian, Swahili, Thai, Turkish, Vietnamese

Fonts: `Exo-Medium.otf` (default), `KhmerOS.ttf` (Khmer)

---

## SOUNDS

Audio resources (in `res/raw/`):
- `crowd.mp3` — ambient crowd noise (looping)
- `crowd2.mp3` — secondary crowd (looping)
- `crowd3.mp3` — tertiary crowd (looping)
- Goal celebration sounds (conditional on commentarySpeed ≥ 1300)

---

## ADS INTEGRATION

- Google AdMob interstitial ads
- Shown every 3rd match (`archivedMatches.size() % 3 == 2`)
- Ad unit IDs: `ca-app-pub-1066342364129157/5001694756` (match), `ca-app-pub-1066342364129157/3854770227` (main menu)
- Google UMP consent framework
