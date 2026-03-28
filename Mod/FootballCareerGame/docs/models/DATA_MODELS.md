# Data Models — Complete Reference

## 1. Overview

All data models are pure Dart classes with no Flutter dependencies.
They live in `lib/models/` and are used by both the game engine and UI layers.
Models are serializable to JSON for save/load and to SQL for database storage.

---

## 2. Core Entity Models

### 2.1 Manager
```dart
class Manager {
  final String id;
  String firstName;
  String lastName;
  String nationality;
  DateTime dateOfBirth;
  int reputation;              // 0-100
  String? currentClubId;
  String? currentNationalTeamId;
  ManagerCareerHistory history;
  ManagerPreferences preferences;

  // Coaching attributes (affect training and tactics effectiveness)
  int tacticalKnowledge;       // 0-100
  int manManagement;           // 0-100
  int youthDevelopment;        // 0-100
  int discipline;              // 0-100
  int motivation;              // 0-100
}

class ManagerCareerHistory {
  List<ManagerJob> jobs;       // List of all managerial positions held
  int totalMatchesManaged;
  int totalWins;
  int totalDraws;
  int totalLosses;
  List<Trophy> trophiesWon;
  int totalSeasonsManaged;
}

class ManagerJob {
  String clubId;
  DateTime startDate;
  DateTime? endDate;
  JobEndReason? endReason;     // RESIGNED, SACKED, CONTRACT_EXPIRED, RETIRED
  int matchesManaged;
  int wins;
  double winPercentage;
  List<Trophy> trophies;
}
```

### 2.2 Team / Club
```dart
class Club {
  final String id;
  String name;
  String shortName;            // 3-letter abbreviation
  String country;
  String city;
  String leagueId;
  int founded;                 // Year

  // Visuals (reference to asset paths — YOUR OWN ASSETS)
  String logoAssetPath;
  String primaryColor;         // Hex
  String secondaryColor;       // Hex
  String homeKitAssetPath;
  String awayKitAssetPath;

  // Squad
  List<String> playerIds;      // References to Player.id
  String captainId;

  // Staff
  List<StaffMember> staff;

  // Facilities
  Stadium stadium;
  int trainingFacilityLevel;   // 1-5
  int youthAcademyLevel;       // 1-5
  int medicalFacilityLevel;    // 1-5

  // Finances
  ClubFinances finances;

  // Competitive
  int leaguePosition;
  int continentalCoefficient;  // For European/Asian competition seeding
  int domesticReputation;      // 0-100
  int internationalReputation; // 0-100
  List<String> rivalClubIds;

  // Board
  BoardExpectation boardExpectation;
  int boardConfidence;         // 0-100
  BoardPersonality boardType;  // PATIENT, AMBITIOUS, FRUGAL, SUGAR_DADDY
}

class Stadium {
  String name;
  int capacity;
  int level;                   // 1-6
  bool isExpanding;
  DateTime? expansionCompleteDate;
  int expansionTargetCapacity;
}

class StaffMember {
  String name;
  StaffRole role;              // HEAD_COACH, ASST_COACH, GK_COACH, FITNESS, SCOUT, PHYSIO
  int ability;                 // 0-100
  double weeklyWage;
}
```

### 2.3 National Team
```dart
class NationalTeam {
  final String id;
  String name;
  String countryCode;          // ISO 3166-1 alpha-2
  String confederation;        // UEFA, CONMEBOL, CAF, AFC, CONCACAF, OFC
  int fifaRanking;
  int reputationScore;
  String? managerId;
  String logoAssetPath;
  String primaryColor;
  String secondaryColor;

  // Current squad (selected for current campaign)
  List<String> squadPlayerIds;

  // All eligible players (derived from Player.nationality)
  List<String> get eligiblePlayerIds => _queryByNationality();

  // Competition status
  String? currentCompetitionId;
  NationalTeamStatus status;   // QUALIFIED, ELIMINATED, IN_QUALIFIERS
}
```

### 2.4 League
```dart
class League {
  final String id;
  String name;
  String country;
  int tier;                    // 1 = top division, 2 = second, etc.
  int reputation;              // 0-100 (affects TV money, player interest)
  int teamCount;
  List<String> teamIds;

  // Season
  int currentSeason;
  int currentGameWeek;
  List<LeagueStanding> standings;
  List<GameWeek> schedule;

  // Rules
  int promotionSpots;          // How many teams promote
  int relegationSpots;         // How many teams relegate
  int playoffSpots;            // Promotion/relegation playoffs
  int continentalSpots;        // How many qualify for continental comp
  int secondaryContinentalSpots;

  // Financial
  double tvDealTotal;          // Total TV money pool
  Map<int, double> prizeMoney; // Position → prize amount

  // Regulations
  int maxForeignPlayers;       // -1 = unlimited
  int maxSquadSize;
  int homegrownRequired;       // Min players trained at club
  bool hasAwayGoalsRule;
  int subsAllowed;             // Max substitutions per match (typically 5)
  int benchSize;
}
```

### 2.5 Competition (Cup / Continental)
```dart
class CupCompetition {
  final String id;
  String name;
  CompetitionType type;        // DOMESTIC_CUP, CONTINENTAL_GROUP_KO, SUPER_CUP
  String country;              // Or "INTERNATIONAL" for continental
  int reputation;

  // Structure
  List<CupRound> rounds;
  CupRound? currentRound;
  bool isTwoLegged;            // For knockout rounds
  bool hasGroupStage;
  int groupCount;
  int teamsPerGroup;

  // Group stage data (if applicable)
  List<CompetitionGroup>? groups;

  // Knockout bracket
  List<KnockoutTie>? bracket;
}

class CupRound {
  String name;                 // "Round of 32", "Quarter-Final", "Semi-Final", "Final"
  int roundNumber;
  List<Fixture> fixtures;
  bool isCompleted;
}

class CompetitionGroup {
  String groupName;            // "Group A", "Group B"
  List<String> teamIds;
  List<LeagueStanding> standings;
  List<Fixture> fixtures;
}

class KnockoutTie {
  String homeTeamId;
  String awayTeamId;
  Fixture firstLeg;
  Fixture? secondLeg;          // null if single-leg (e.g., final)
  String? winnerId;
  bool wentToExtraTime;
  bool wentToPenalties;
  PenaltyShootout? penalties;
}
```

---

## 3. Match & Result Models

### 3.1 Fixture
```dart
class Fixture {
  final String id;
  String competitionId;
  String homeTeamId;
  String awayTeamId;
  DateTime scheduledDate;
  int gameWeek;                // Or round number for cups
  MatchStatus status;          // SCHEDULED, IN_PROGRESS, COMPLETED, POSTPONED
  MatchResult? result;
  String? venueStadiumId;
  int attendance;
  WeatherCondition weather;    // CLEAR, RAINY, SNOWY, WINDY, HOT
}

class MatchResult {
  int homeGoals;
  int awayGoals;
  int homeGoalsHalfTime;
  int awayGoalsHalfTime;
  List<GoalEvent> goals;
  List<CardEvent> cards;
  List<SubstitutionEvent> substitutions;
  List<InjuryEvent> injuries;
  Map<String, PlayerMatchStats> playerStats;  // playerId → stats
  MatchStats teamStats;
  int addedTimeFirstHalf;
  int addedTimeSecondHalf;
  bool wentToExtraTime;
  int? homeGoalsExtraTime;
  int? awayGoalsExtraTime;
  PenaltyShootout? penaltyShootout;
}

class MatchStats {
  int homePossession;          // %, e.g., 55
  int awayPossession;          // %, e.g., 45
  int homeShots;
  int awayShots;
  int homeShotsOnTarget;
  int awayShotsOnTarget;
  int homeCorners;
  int awayCorners;
  int homeFouls;
  int awayFouls;
  int homeOffsides;
  int awayOffsides;
  int homePassAccuracy;        // %
  int awayPassAccuracy;
}
```

### 3.2 Match Events
```dart
class GoalEvent {
  int minute;
  String scorerId;
  String? assisterId;
  GoalType type;               // OPEN_PLAY, HEADER, FREE_KICK, PENALTY, OWN_GOAL, LONG_SHOT
  String teamId;
}

class CardEvent {
  int minute;
  String playerId;
  CardType type;               // YELLOW, SECOND_YELLOW, RED
  String reason;               // "Reckless tackle", "Time wasting", etc.
}

class SubstitutionEvent {
  int minute;
  String playerOffId;
  String playerOnId;
  SubReason reason;            // TACTICAL, INJURY, FATIGUE
}

class InjuryEvent {
  int minute;
  String playerId;
  InjuryType type;
  int recoveryDays;
  InjurySeverity severity;     // TRIVIAL, MINOR, MODERATE, SERIOUS, SEVERE
}

class PenaltyShootout {
  List<PenaltyKick> homeKicks;
  List<PenaltyKick> awayKicks;
  String winnerId;
}

class PenaltyKick {
  String playerId;
  PenaltyResult result;        // SCORED, SAVED, MISSED, HIT_POST
}
```

### 3.3 Player Match Stats
```dart
class PlayerMatchStats {
  String playerId;
  int minutesPlayed;
  double rating;               // 2.0 - 10.0
  int goals;
  int assists;
  int shots;
  int shotsOnTarget;
  int keyPasses;
  int passesCompleted;
  int passesAttempted;
  int tackles;
  int interceptions;
  int clearances;
  int dribbles;
  int dribblesSuccessful;
  int foulsCommitted;
  int foulsSuffered;
  int aerialDuelsWon;
  int aerialDuelsLost;
  int saves;                   // GK only
  int goalsConceded;           // GK/defenders
  bool cleanSheet;
  bool manOfTheMatch;
  int yellowCards;
  bool redCard;
}
```

---

## 4. Transfer Models

```dart
class TransferListing {
  final String id;
  String playerId;
  String sellingClubId;
  double askingPrice;
  ListingType type;            // FOR_SALE, LOAN_AVAILABLE, FREE_AGENT
  DateTime listedDate;
  List<TransferBid> bids;
}

class TransferBid {
  final String id;
  String buyingClubId;
  String playerId;
  double offerAmount;
  double? agentFee;
  Map<String, dynamic> addOns; // {"goalsBonus": 500000, "sellOnClause": 0.15}
  BidStatus status;            // PENDING, ACCEPTED, REJECTED, COUNTER, WITHDRAWN
  DateTime bidDate;
}

class TransferCompleted {
  final String id;
  String playerId;
  String fromClubId;
  String toClubId;
  double fee;
  double agentFee;
  double? sellOnPercentage;
  TransferType type;           // PERMANENT, LOAN, FREE_TRANSFER, LOAN_WITH_OPTION
  DateTime completedDate;
  PlayerContract newContract;
}
```

---

## 5. Calendar & Event Models

```dart
class GameCalendar {
  int currentSeason;
  DateTime currentDate;
  int currentGameWeek;
  List<CalendarEvent> events;
}

class CalendarEvent {
  DateTime date;
  CalendarEventType type;
  // MATCH_DAY, TRANSFER_WINDOW_OPEN, TRANSFER_WINDOW_CLOSE,
  // INTERNATIONAL_BREAK_START, INTERNATIONAL_BREAK_END,
  // SEASON_START, SEASON_END, PRE_SEASON, AWARD_CEREMONY,
  // YOUTH_INTAKE, DRAW_EVENT, DEADLINE_DAY
  String? competitionId;
  String? description;
}

class TransferWindow {
  String name;                 // "Summer Window", "Winter Window"
  DateTime openDate;
  DateTime closeDate;
  bool get isOpen => DateTime.now().isBetween(openDate, closeDate);
}
```

---

## 6. Training Models

```dart
class TrainingSchedule {
  String clubId;
  Map<DayOfWeek, TrainingSession> weeklySchedule;
  // Typically no training on match days and day after match
}

class TrainingSession {
  TrainingFocus focus;
  // ATTACKING, DEFENDING, PHYSICAL, TECHNICAL, TACTICAL,
  // SET_PIECES, MATCH_PREPARATION, REST_DAY
  TrainingIntensity intensity; // LIGHT, MODERATE, INTENSE
  List<String> participantIds; // Which players (injured excluded)
}

// Training effect on players:
// Each session adds small increments to relevant attributes
// ATTACKING focus → +shooting, +finishing, +positioning
// DEFENDING focus → +tackling, +marking, +interceptions
// PHYSICAL focus  → +pace, +stamina, +physical
// TECHNICAL focus → +dribbling, +passing, +crossing
// TACTICAL focus  → +vision, +decisions, +positioning, +teamwork

class TrainingReport {
  String playerId;
  double trainingPerformance;  // 0-100 (how well they trained this week)
  Map<String, double> attributeChanges; // {"shooting": +0.2, "passing": +0.1}
}
```

---

## 7. News & Events Models

```dart
class NewsItem {
  final String id;
  DateTime date;
  String headline;
  String body;
  NewsCategory category;
  // TRANSFER, MATCH_RESULT, INJURY, CONTRACT, AWARD,
  // RETIREMENT, YOUTH, BOARD, FINANCIAL, MILESTONE
  String? relatedEntityId;     // Player, club, competition ID
  NewsPriority priority;       // LOW, MEDIUM, HIGH, BREAKING
  bool isRead;
}

class ManagerInbox {
  List<NewsItem> news;
  List<Message> messages;
  // Messages from: Board, Players (unhappy), Agents, Media, Other managers
}

class Message {
  String id;
  String fromName;
  MessageType type;            // BOARD_REQUEST, PLAYER_COMPLAINT, AGENT_OFFER, MEDIA_QUESTION
  String subject;
  String body;
  List<MessageOption> responseOptions; // Player picks a response
  bool requiresResponse;
  DateTime deadline;           // Must respond before this
}
```

---

## 8. Enums Reference

```dart
enum Position {
  GK, CB, LB, RB, LWB, RWB, CDM, CM, CAM, LM, RM, LW, RW, ST, CF
}

enum Foot { LEFT, RIGHT, BOTH }

enum Formation {
  f442, f433, f352, f4231, f532, f343, f4141, f451, f4321, f3421, f541
}

enum MentalityLevel { DEFENSIVE, CAUTIOUS, BALANCED, ATTACKING, ALL_OUT_ATTACK }

enum CompetitionType { LEAGUE, DOMESTIC_CUP, CONTINENTAL, SUPER_CUP, INTERNATIONAL, FRIENDLY }

enum MatchStatus { SCHEDULED, LIVE, COMPLETED, POSTPONED, CANCELLED }

enum TransferType { PERMANENT, LOAN, FREE_TRANSFER, LOAN_WITH_OPTION, LOAN_WITH_OBLIGATION }

enum InjuryType {
  MINOR_KNOCK, MUSCLE_STRAIN, HAMSTRING, ANKLE_SPRAIN, GROIN,
  CALF_TEAR, MCL, ACL, BROKEN_BONE, ACHILLES, CONCUSSION, BACK
}

enum InjurySeverity { TRIVIAL, MINOR, MODERATE, SERIOUS, SEVERE }

enum WeatherCondition { CLEAR, CLOUDY, RAINY, SNOWY, WINDY, HOT, FOGGY }

enum BoardPersonality { PATIENT, AMBITIOUS, FRUGAL, SUGAR_DADDY, INTERFERING }

enum Confederation { UEFA, CONMEBOL, CAF, AFC, CONCACAF, OFC }

enum Difficulty { BEGINNER, AMATEUR, SEMI_PRO, PROFESSIONAL, LEGENDARY }
```

---

## 9. Serialization Strategy

All models should implement:
```dart
abstract class Serializable {
  Map<String, dynamic> toJson();
  // Factory constructor: fromJson(Map<String, dynamic> json)
}
```

For database storage (Drift/SQLite), create companion table definitions
that map model fields to SQL columns. Complex nested objects (like
`List<GoalEvent>`) are stored as JSON text columns in the DB.
