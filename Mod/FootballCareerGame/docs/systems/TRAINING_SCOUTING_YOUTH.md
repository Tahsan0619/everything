# Training, Scouting & Youth Academy System

## 1. Training System

### 1.1 Weekly Training Schedule
Each day of the week can be assigned a training focus and intensity.
Match days and the day after a match are automatically set to rest/recovery.

```dart
enum TrainingFocus {
  attacking,     // → shooting, finishing, positioning, crossing
  defending,     // → tackling, marking, interceptions, heading
  physical,      // → pace, stamina, physical, strength
  technical,     // → dribbling, passing, first touch, ball control
  tactical,      // → vision, decisions, positioning, teamwork, composure
  setPieces,     // → freeKicks, penalties, corners
  matchPrep,     // → prepares for next opponent's style
  rest,          // → recovery, fitness restoration
}

enum TrainingIntensity {
  light,         // Low injury risk, slow development, fast recovery
  moderate,      // Balanced
  intense,       // High development, higher injury risk, slower recovery
}
```

### 1.2 Training Effect Calculation
```dart
double calculateTrainingGain({
  required Player player,
  required TrainingFocus focus,
  required TrainingIntensity intensity,
  required int facilityLevel,       // 1-5
  required int coachAbility,        // 0-100
  required int playerDetermination, // 0-100
}) {
  // Base gain per session
  double base = switch (intensity) {
    TrainingIntensity.light    => 0.05,
    TrainingIntensity.moderate => 0.10,
    TrainingIntensity.intense  => 0.18,
  };

  // Age factor (young players gain more)
  double ageFactor = switch (player.age) {
    < 18 => 1.5,
    < 21 => 1.3,
    < 24 => 1.1,
    < 28 => 0.8,
    < 31 => 0.5,
    < 34 => 0.2,
    _    => 0.05,  // Very slow gain / maintenance
  };

  // Facility bonus
  double facilityMod = 0.7 + (facilityLevel * 0.15); // 0.85 to 1.45

  // Coach quality
  double coachMod = 0.5 + (coachAbility / 200); // 0.5 to 1.0

  // Player effort
  double effortMod = 0.6 + (playerDetermination / 250); // 0.6 to 1.0

  // Diminishing returns near attribute ceiling
  // If attribute is already near player's potential, gains slow down
  double ceilingMod = 1.0; // Reduced when attribute approaches potential

  return base * ageFactor * facilityMod * coachMod * effortMod * ceilingMod;
}
```

### 1.3 Training Injury Risk
```dart
double calculateTrainingInjuryRisk({
  required TrainingIntensity intensity,
  required int playerFitness,
  required int playerAge,
  required int playerInjuryProneness,
  required int facilityLevel,
}) {
  double base = switch (intensity) {
    TrainingIntensity.light    => 0.001,  // 0.1% per session
    TrainingIntensity.moderate => 0.005,  // 0.5%
    TrainingIntensity.intense  => 0.015,  // 1.5%
  };

  // Modifiers
  if (playerFitness < 60) base *= 1.5;
  if (playerAge > 32) base *= 1.3;
  base *= (1 + playerInjuryProneness / 40);
  base *= (1.3 - facilityLevel * 0.1); // Better facilities reduce risk

  return base.clamp(0.0001, 0.05); // Max 5% per session
}
```

---

## 2. Scouting System

### 2.1 Scout Staff
```dart
class Scout {
  String name;
  String nationality;
  int scoutingAbility;       // 0-100 (accuracy of reports)
  int judgingAbility;         // 0-100 (accuracy of potential assessment)
  List<String> specializations; // Countries/regions they know best
  double weeklyWage;
  ScoutAssignment? currentAssignment;
}
```

### 2.2 Scout Assignments
```dart
class ScoutAssignment {
  String scoutId;
  ScoutMission mission;
  String? targetRegion;       // Country or "South America", etc.
  String? targetPlayerId;     // If scouting specific player
  Position? positionFilter;
  int? maxAge;
  int? minOverall;
  DateTime startDate;
  int durationWeeks;          // 1-8 weeks
  List<ScoutReport> reports;  // Generated as weeks pass
}

enum ScoutMission {
  fullReport,       // Detailed report on specific player
  regionSearch,     // Find best players in a region
  positionSearch,   // Find best players for a position globally
  youthSearch,      // Find promising young players
  nextOpponent,     // Analyze next match opponent
}
```

### 2.3 Scout Reports
```dart
class ScoutReport {
  String playerId;
  String scoutId;
  DateTime reportDate;

  // Known with certainty
  String playerName;
  int age;
  Position position;
  String club;
  String nationality;

  // Estimated (accuracy depends on scout ability)
  int estimatedOverall;       // May be +/- 3-8 from real value
  IntRange estimatedPotential; // e.g., "78-85" range
  double estimatedValue;

  // Qualitative assessment
  String strengthSummary;     // "Excellent pace, strong in the air"
  String weaknessSummary;     // "Poor left foot, inconsistent"
  ScoutRecommendation recommendation; // SIGN, MONITOR, AVOID

  // Scouting accuracy
  double confidenceLevel;     // 0.0-1.0 (higher = more reliable)
  // Confidence increases with:
  // - More weeks spent scouting
  // - Higher scout ability
  // - Scout familiarity with region
}
```

### 2.4 Scouting Flow
```
Hub → Scouting → Assign Scout
  → Select Mission Type
  → Set filters (region, position, age, budget)
  → Send scout (costs: scout wages + travel expenses)
  → Wait 1-4 weeks for reports to come in
  → Reports appear in Scouting Inbox
  → Review report → Add to shortlist / Make bid / Dismiss
```

---

## 3. Youth Academy

### 3.1 Youth Intake
Once per season (typically March), the youth academy produces a batch
of new young players (ages 15-17).

```dart
class YouthIntake {
  final int season;
  final DateTime intakeDate;
  final List<Player> newYouthPlayers;

  // Number and quality of players depends on:
  // - Youth academy level (1-5)
  // - Youth coach ability
  // - Country talent pool
  // - Random factor (occasionally a "golden generation")
}

Player generateYouthPlayer({
  required int academyLevel,
  required int youthCoachAbility,
  required String country,
  required Random rng,
}) {
  // Age: 15-17
  int age = 15 + rng.nextInt(3);

  // Base overall: depends on academy level
  int baseOvr = switch (academyLevel) {
    1 => 35 + rng.nextInt(20),   // 35-54
    2 => 40 + rng.nextInt(22),   // 40-61
    3 => 45 + rng.nextInt(22),   // 45-66
    4 => 50 + rng.nextInt(22),   // 50-71
    5 => 55 + rng.nextInt(25),   // 55-79 (rare gems)
    _ => 40,
  };

  // Potential ceiling: always higher than current
  int potential = baseOvr + 10 + rng.nextInt(20); // +10 to +29 growth room
  potential = potential.clamp(50, 95);

  // Generate attributes based on position affinity
  // Generate name based on country name pool

  return Player(
    age: age,
    overallRating: baseOvr,
    potentialCeiling: potential,
    // ... fill other attributes
  );
}
```

### 3.2 Youth Development Path
```
Youth Intake (age 15-17)
  → Youth Squad (train for 1-3 seasons)
    → Options:
      a) Promote to First Team (if good enough)
      b) Loan out for experience (if promising but not ready)
      c) Sell (if not meeting potential, cash in on value)
      d) Release (if clearly not good enough, free up slot)
```

### 3.3 Youth Squad Interface
```
┌─────────────────────────────────────────────────────────┐
│  YOUTH ACADEMY         Level: ★★★★☆                    │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  YOUTH SQUAD (14 players)                               │
│  ┌──────────────────────────────────────────────────┐   │
│  │ ⭐ A. Torres   CM  16  68 OVR  Pot: ████░ 82-88 │   │
│  │    Status: Developing well. Consider promotion.   │   │
│  │    [Promote] [Loan] [Sell] [View]                 │   │
│  ├──────────────────────────────────────────────────┤   │
│  │    B. Kim       LW  17  62 OVR  Pot: ███░░ 72-78 │   │
│  │    Status: Needs more playing time.               │   │
│  │    [Promote] [Loan] [Sell] [View]                 │   │
│  ├──────────────────────────────────────────────────┤   │
│  │    C. Santos    ST  15  55 OVR  Pot: ████░ 80-90 │   │
│  │    Status: Raw talent. Long-term project.         │   │
│  │    [Train] [View]                                 │   │
│  └──────────────────────────────────────────────────┘   │
│                                                         │
│  Next youth intake: March 2027 (estimated 4-6 players)  │
│                                                         │
│  [Upgrade Academy ($15M)]  [Hire Better Youth Coach]    │
└─────────────────────────────────────────────────────────┘
```

---

## 4. Morale & Player Happiness

### 4.1 Morale Factors
```dart
class PlayerMorale {
  int morale;  // 0-100

  // Positive influences:
  // +5  Playing regularly (starts 3+ of last 5 matches)
  // +3  Team winning
  // +2  Personal good performance (rating > 7.5)
  // +2  Contract renewed / improved
  // +1  Won trophy
  // +1  Manager praise (press conference)
  // +3  Playing in preferred position

  // Negative influences:
  // -5  Not playing (benched 3+ matches in a row)
  // -4  Transfer request denied
  // -3  Team on losing streak (3+ losses)
  // -3  Playing out of position
  // -2  Criticized in press conference
  // -2  Passed over for captaincy
  // -1  Low wage relative to squad average
  // -1  Club in relegation zone
}
```

### 4.2 Morale Effects on Performance
```
Morale Level    │ Rating   │ Effect
────────────────┼──────────┼──────────────────
90-100 Ecstatic │ +5-8%    │ Plays above rating, fewer errors
70-89  Happy    │ +2-4%    │ Performs at or slightly above level
50-69  Content  │  0%      │ Baseline performance
30-49  Unhappy  │ -3-6%    │ Below par, may request transfer
0-29   Furious  │ -8-15%   │ Poor performance, demands transfer
```

### 4.3 Player Interactions
```
When a player is unhappy, you receive a message:
  → "K. Wilson is unhappy about lack of playing time"

Response options:
  a) "You'll get your chance soon" (may temporarily satisfy)
  b) "I'll try to play you more" (creates expectation)
  c) "You need to earn your place" (may upset further)
  d) "I understand, you're free to leave" (player listed)

Each response has different morale/relationship outcomes
based on the player's personality traits.
```

---

## 5. Press Conference System

### 5.1 When Press Conferences Happen
- Before big matches (rivalry, cup final, continental)
- After significant results (big win, shock loss)
- During transfer window (player linked with club)
- When player is unhappy (media asks about it)

### 5.2 Press Conference Format
```
Question: "Your team has lost 3 in a row. Are you worried about relegation?"

Response options:
  a) Confident: "We have the quality to turn this around." 
     → +morale if team wins next, -morale if lose again
  b) Honest: "It's a tough period but we're working hard."
     → Neutral impact
  c) Deflect: "I don't want to discuss our position right now."
     → Media relationship decreases
  d) Aggressive: "That's a ridiculous question."
     → Possible fine, media antagonized, players may rally

Effects apply to: team morale, media relationship, board confidence,
specific player morale (if question was about a player).
```

---

## 6. Award System

### 6.1 End-of-Season Awards
```
Player of the Season     → Highest average rating across all competitions
Young Player of the Year → Best player under 21
Top Scorer               → Most league goals
Top Assists              → Most league assists
Best Goalkeeper          → Highest average GK rating (min 15 appearances)
Manager of the Year      → You (if you exceeded expectations by large margin)
Team of the Season       → Best XI by average ratings
Goal of the Season       → Random selection from spectacular goals (long shots, volleys)
```

### 6.2 Monthly Awards
```
Player of the Month → Best performing player in your squad
Manager of the Month → Awarded if your team had the best form this month
```

### 6.3 Records & Milestones
```
Tracked records:
  - Most goals in a season (by any player)
  - Most assists in a season
  - Longest winning streak
  - Longest unbeaten run
  - Biggest win
  - Most clean sheets
  - Youngest scorer
  - Most appearances (career)
  - Most goals (career)

When a record is broken → news item + trophy notification
```
