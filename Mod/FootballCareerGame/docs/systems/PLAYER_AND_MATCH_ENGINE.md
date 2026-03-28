# Player System & Match Engine Design

## 1. Player Data Model

### 1.1 Core Player Attributes
```dart
class Player {
  // Identity
  final String id;
  String firstName;
  String lastName;
  String nationality;       // ISO country code
  DateTime dateOfBirth;
  int get age => _calculateAge();

  // Physical
  int height;               // cm (160-205)
  int weight;               // kg (55-100)
  Foot preferredFoot;       // LEFT, RIGHT, BOTH
  int fitness;              // 0-100 (current physical condition)
  int stamina;              // 0-100 (max endurance)
  int injuryProneness;      // 0-20 (hidden, higher = more injuries)

  // Position
  Position primaryPosition;           // GK, CB, LB, RB, CDM, CM, CAM, LW, RW, ST
  List<Position> secondaryPositions;  // Can play here at reduced effectiveness
  int versatility;                    // How well they adapt to secondary positions

  // Technical Attributes (0-100 scale, typically 20-95 for pros)
  int pace;
  int shooting;
  int passing;
  int dribbling;
  int defending;
  int physical;
  int heading;
  int crossing;
  int finishing;
  int longShots;
  int freeKicks;
  int penalties;
  int tackling;
  int marking;
  int interceptions;
  int positioning;

  // Goalkeeping (only relevant for GK)
  int gkDiving;
  int gkHandling;
  int gkKicking;
  int gkReflexes;
  int gkPositioning;

  // Mental Attributes
  int composure;
  int vision;
  int decisions;
  int determination;
  int teamwork;
  int workRate;
  int leadership;
  int aggression;
  int bravery;

  // Hidden Attributes (not shown to player, influence simulation)
  int consistency;       // How often they perform at their peak
  int bigGamePlayer;     // Performance boost in important matches
  int dirtiness;         // Likelihood of fouls/cards
  int潜力ceiling;        // Maximum potential overall (for youth development)

  // Status
  int morale;            // 0-100
  int matchSharpness;    // 0-100 (increases with play time)
  ContractInfo contract;
  InjuryInfo? currentInjury;
  int overallRating;     // Calculated from attributes based on position

  // Career Stats
  CareerStats careerStats;
  SeasonStats currentSeasonStats;
}
```

### 1.2 Position-Based Overall Rating Calculation
```dart
int calculateOverall(Player p) {
  switch (p.primaryPosition) {
    case Position.GK:
      return weightedAvg({
        p.gkDiving: 0.20, p.gkHandling: 0.18, p.gkReflexes: 0.22,
        p.gkPositioning: 0.20, p.gkKicking: 0.10, p.composure: 0.10,
      });
    case Position.CB:
      return weightedAvg({
        p.defending: 0.20, p.tackling: 0.18, p.heading: 0.12,
        p.marking: 0.15, p.physical: 0.12, p.positioning: 0.13,
        p.composure: 0.10,
      });
    case Position.ST:
      return weightedAvg({
        p.finishing: 0.25, p.shooting: 0.15, p.positioning: 0.15,
        p.pace: 0.10, p.dribbling: 0.10, p.heading: 0.10,
        p.composure: 0.15,
      });
    // ... similar for each position
  }
}
```

### 1.3 Potential & Development
```
Player Development Curve:

Rating
  95 ┤                          ╭──── Peak (27-31)
  85 ┤                    ╭─────╯
  75 ┤              ╭─────╯
  65 ┤        ╭─────╯               ╲
  55 ┤  ╭─────╯                       ╲ Decline (32+)
  45 ┤──╯ Youth (16-20)                 ╲
     └──────┬──────┬──────┬──────┬──────┬──→ Age
           16     20     24     28     32    36

Growth Rate Factors:
- Training quality (facility level, coach quality)
- Playing time (more minutes = faster growth)
- Determination attribute
- Competition level (higher league = faster growth)
- Morale (happy players develop faster)
- Age (fastest growth 17-23, plateau 27-30, decline 32+)
```

---

## 2. Match Engine

### 2.1 Simulation Philosophy
The match engine simulates a 90-minute match in discrete time steps.
Each step represents ~1 minute of game time. The engine does NOT render
real-time gameplay — it calculates events probabilistically.

### 2.2 Match Engine Architecture
```
MatchEngine
  ├── MatchState           (current score, time, possession, ball zone)
  ├── TeamMatchState ×2    (formation, energy levels, morale, tactics)
  ├── EventGenerator       (creates match events based on probabilities)
  ├── ProbabilityCalculator (converts attributes to % chances)
  ├── InjuryProcessor      (random injury events during match)
  ├── CardProcessor        (yellow/red card logic)
  ├── SubstitutionAI       (AI-controlled sub decisions)
  └── MatchReport          (generated after simulation)
```

### 2.3 Pitch Zones
```
The pitch is divided into zones for possession flow:

  ┌─────────────────────────────────────────┐
  │          ATTACK_BOX (penalty area)      │  ← Shooting zone
  ├─────────────────────────────────────────┤
  │          ATTACK_THIRD                   │  ← Crossing, through-balls
  ├─────────────────────────────────────────┤
  │          MIDFIELD                       │  ← Buildup, passing
  ├─────────────────────────────────────────┤
  │          DEFENSE_THIRD                  │  ← Defending, clearances
  ├─────────────────────────────────────────┤
  │          DEFENSE_BOX (penalty area)     │  ← Last-ditch defending
  └─────────────────────────────────────────┘

Ball transitions between zones based on team actions.
Possession changes zone based on action success/failure.
```

### 2.4 Minute-by-Minute Simulation Loop
```dart
MatchResult simulate(Team home, Team away, MatchContext context) {
  final state = MatchState.initialize(home, away, context);

  for (int minute = 1; minute <= 90 + injuryTime; minute++) {
    // 1. Determine which team has possession
    final attackingTeam = state.teamWithBall;
    final defendingTeam = state.teamWithoutBall;

    // 2. Determine action based on ball zone
    final action = _selectAction(attackingTeam, state.ballZone);

    // 3. Calculate success probability
    final successChance = _calculateProbability(
      action, attackingTeam, defendingTeam, state,
    );

    // 4. Roll dice (seeded RNG)
    final roll = state.rng.nextDouble();

    // 5. Process outcome
    if (roll < successChance) {
      _processSuccess(action, state, minute);
    } else {
      _processFailure(action, state, minute);
    }

    // 6. Decrease player energy
    _updateStamina(state, minute);

    // 7. Check for substitutions (AI decision at 60', 70', 80')
    _checkSubstitutions(state, minute);

    // 8. Random events (injury, card)
    _processRandomEvents(state, minute);
  }

  return state.toResult();
}
```

### 2.5 Action Types Per Zone
```
DEFENSE_BOX:
  - Clearance (heading/physical)
  - Short pass out (passing/composure)
  - Long ball forward (passing/vision)
  - GK distribution (gkKicking)

DEFENSE_THIRD:
  - Tackle attempt (tackling/aggression)
  - Interception (interceptions/positioning)
  - Pass to midfield (passing)
  - Dribble out (dribbling/pace)

MIDFIELD:
  - Short pass (passing)
  - Through ball (vision/passing)
  - Long ball (passing)
  - Dribble forward (dribbling)
  - Long shot (longShots/shooting)
  - Tackle (tackling)

ATTACK_THIRD:
  - Cross (crossing)
  - Through ball (vision/passing)
  - Dribble into box (dribbling/pace)
  - Long shot (longShots)
  - Pass to wing (passing)

ATTACK_BOX:
  - Shot on target (finishing/composure)
  - Header (heading)
  - Pass/cutback (passing/vision)
  - Dribble past defender (dribbling)
  - GK save attempt (gkDiving/gkReflexes/gkPositioning)
```

### 2.6 Goal Probability Formula
```dart
double calculateGoalProbability({
  required Player shooter,
  required Player goalkeeper,
  required ShotType shotType,
  required double distanceFromGoal,  // 0.0 (on line) to 1.0 (edge of box)
  required int minute,
  required MatchState state,
}) {
  // Base chance depends on shot type
  double base = switch (shotType) {
    ShotType.normal     => 0.12,
    ShotType.header     => 0.08,
    ShotType.freeKick   => 0.06,
    ShotType.penalty    => 0.75,
    ShotType.longShot   => 0.04,
    ShotType.oneOnOne   => 0.35,
  };

  // Shooter skill modifier
  double attackMod = (shooter.finishing * 0.4 +
                      shooter.composure * 0.3 +
                      shooter.shooting * 0.3) / 100;

  // GK skill modifier (reduces chance)
  double gkMod = (goalkeeper.gkDiving * 0.3 +
                  goalkeeper.gkReflexes * 0.35 +
                  goalkeeper.gkPositioning * 0.35) / 100;

  // Distance modifier (closer = higher chance)
  double distMod = 1.0 - (distanceFromGoal * 0.5);

  // Fatigue modifier (tired players less accurate)
  double fatigueMod = shooter.currentStamina / 100;

  // Pressure modifier (big game attribute for important matches)
  double pressureMod = state.isHighPressure
      ? shooter.bigGamePlayer / 100
      : 1.0;

  return (base * attackMod * distMod * fatigueMod * pressureMod)
         * (1.0 - gkMod * 0.6)  // GK reduces chance by up to 60%
         .clamp(0.01, 0.95);     // Always 1-95% range
}
```

### 2.7 Possession Model
```dart
// Who gets possession each minute is determined by midfield battle
double calculatePossession(Team home, Team away) {
  double homeMidfield = 0;
  double awayMidfield = 0;

  for (var p in home.startingXI) {
    if (p.isInMidfield) {
      homeMidfield += p.passing * 0.3 + p.vision * 0.2 +
                      p.workRate * 0.2 + p.teamwork * 0.15 +
                      p.physical * 0.15;
    }
  }
  // Same for away...

  // Tactics modifier
  homeMidfield *= home.tactics.possessionModifier;
  awayMidfield *= away.tactics.possessionModifier;

  // Home advantage (+5-8%)
  homeMidfield *= 1.06;

  return homeMidfield / (homeMidfield + awayMidfield); // 0.0 to 1.0
}
```

---

## 3. Tactics System

### 3.1 Formation Presets
```
4-4-2          4-3-3          3-5-2          4-2-3-1        5-3-2
GK             GK             GK             GK             GK
LB CB CB RB    LB CB CB RB    CB CB CB       LB CB CB RB    LWB CB CB CB RWB
LM CM CM RM    CM CM CM       LWB CM CM RWB  CDM CDM        CM CM CM
ST ST          LW   ST   RW   ST ST          CAM            ST ST
                                              LW    RW
                                              ST
```

### 3.2 Tactical Instructions
```dart
class TacticalSetup {
  Formation formation;

  // Team Instructions
  MentalityLevel mentality;     // DEFENSIVE, CAUTIOUS, BALANCED, ATTACKING, ALL_OUT
  TempoLevel tempo;             // SLOW, NORMAL, FAST, VERY_FAST
  PassingStyle passingStyle;    // SHORT, MIXED, DIRECT, LONG_BALL
  DefensiveWidth width;         // NARROW, NORMAL, WIDE
  DefensiveLine defLine;        // DEEP, NORMAL, HIGH, VERY_HIGH
  PressingIntensity pressing;   // LOW, MEDIUM, HIGH, GEGENPRESSING

  // Set Piece Takers
  String cornerTakerId;
  String freeKickTakerId;
  String penaltyTakerId;

  // Player-specific instructions
  Map<String, PlayerInstruction> playerInstructions;
}

enum PlayerInstruction {
  stayBack,           // Don't join attacks
  getForward,         // Join attacks often
  cutInside,          // Winger cuts inside
  stayWide,           // Winger stays on touchline
  markTightly,        // Close marking on opponent
  roamFreely,         // Freedom to find space
  shootMoreOften,
  crossMoreOften,
  tackleHarder,
  holdPosition,
}
```

### 3.3 Tactical Impact on Simulation
```
Formation/Tactic → Modifies these probabilities:
──────────────────────────────────────────────────
High pressing     → +15% interception chance, -10% stamina per minute
Deep defense      → -20% shots conceded, -15% shots created
Counter-attack    → +25% chance of fast break on turnover
Possession        → +10% pass success, -5% shot frequency
Wide play         → +20% crosses, +10% headers
Direct play       → +15% through balls, -10% possession
All-out attack    → +30% shots, +25% goals conceded risk
```

---

## 4. Player Match Rating

### 4.1 Rating Calculation (6.0 - 10.0 scale)
```dart
double calculateMatchRating(PlayerMatchStats stats, Position pos) {
  double rating = 6.0; // Base rating

  // Positive events
  rating += stats.goals * 0.8;
  rating += stats.assists * 0.5;
  rating += stats.keyPasses * 0.1;
  rating += stats.successfulDribbles * 0.08;
  rating += stats.interceptions * 0.06;
  rating += stats.tackles * 0.05;
  rating += stats.clearances * 0.04;
  rating += stats.accuratePassPct * 0.01; // per % above 70

  // Negative events
  rating -= stats.goalsConceded * 0.15;   // For defenders/GK
  rating -= stats.yellowCards * 0.3;
  rating -= stats.redCard ? 1.5 : 0;
  rating -= stats.bigChancesMissed * 0.3;
  rating -= stats.errorsLeadingToGoal * 0.8;
  rating -= stats.foulsCommitted * 0.05;

  // GK specific
  if (pos == Position.GK) {
    rating += stats.saves * 0.2;
    rating += stats.cleanSheet ? 0.5 : 0;
    rating += stats.penaltySaved ? 0.8 : 0;
  }

  return rating.clamp(2.0, 10.0);
}
```

### 4.2 Season Stats Tracking
```dart
class SeasonStats {
  int appearances;
  int minutesPlayed;
  int goals;
  int assists;
  int cleanSheets;         // For GK/defenders
  int yellowCards;
  int redCards;
  int manOfTheMatch;
  double averageRating;
  int passAccuracy;        // Average %
  int tacklesWon;
  int interceptions;
  int shotsOnTarget;
  int keyPasses;
  int dribbleSuccessRate;
}
```

---

## 5. Injury System

### 5.1 Injury Generation
```dart
InjuryEvent? checkForInjury(Player player, int minute, MatchState state) {
  // Base chance per minute: 0.1%
  double chance = 0.001;

  // Modifiers
  chance *= (1 + player.injuryProneness / 20);   // Prone players up to 2x
  chance *= (1 + (100 - player.fitness) / 100);   // Low fitness increases risk
  chance *= (minute > 75) ? 1.5 : 1.0;            // More injuries late in match
  chance *= (player.age > 32) ? 1.3 : 1.0;        // Older players more at risk
  chance *= state.isWetPitch ? 1.2 : 1.0;         // Weather factor

  if (rng.nextDouble() < chance) {
    return _generateInjury(player);
  }
  return null;
}
```

### 5.2 Injury Types & Recovery
```
Injury Type          │ Recovery (days) │ Severity
─────────────────────┼─────────────────┼──────────
Minor knock          │ 1-3             │ Trivial
Muscle strain        │ 7-14            │ Minor
Hamstring pull       │ 14-28           │ Moderate
Ankle sprain         │ 14-21           │ Moderate
Groin injury         │ 21-42           │ Moderate
Calf tear            │ 28-56           │ Serious
Knee ligament (MCL)  │ 42-84           │ Serious
Knee ligament (ACL)  │ 180-270         │ Severe
Broken bone          │ 56-120          │ Severe
Achilles rupture     │ 180-300         │ Severe
```

---

## 6. Card System

```dart
CardEvent? checkForCard(Player player, ActionType action, MatchState state) {
  if (action != ActionType.tackle && action != ActionType.foul) return null;

  double foulChance = player.aggression / 200 + player.dirtiness / 150;

  // Context modifiers
  if (state.ballZone == Zone.defenseBox) foulChance *= 1.5;  // Desperate tackle
  if (state.isRival) foulChance *= 1.2;                       // Derby aggression

  if (rng.nextDouble() < foulChance) {
    // Was it a card-worthy foul?
    double cardChance = 0.4 + (player.aggression / 200);
    if (rng.nextDouble() < cardChance) {
      // Yellow or red?
      bool isRed = rng.nextDouble() < 0.08; // ~8% of cards are straight red
      if (player.hasYellowCard) isRed = true; // Second yellow = red

      return CardEvent(
        playerId: player.id,
        minute: state.minute,
        type: isRed ? CardType.red : CardType.yellow,
      );
    }
  }
  return null;
}
```
