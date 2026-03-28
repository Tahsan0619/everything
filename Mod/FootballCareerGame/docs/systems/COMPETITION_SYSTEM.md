# Competition System Design

## 1. Overview

The competition system manages all organized football events: leagues, cups, continental
tournaments, and international competitions. It owns the calendar, fixtures, standings,
and progression rules.

---

## 2. Competition Types

### 2.1 Domestic League
- Round-robin format (home & away against every team)
- Points system: Win = 3, Draw = 1, Loss = 0
- Tiebreakers: Goal Difference → Goals Scored → Head-to-Head → Fair Play
- Promotion/Relegation between divisions
- Typical: 18–20 teams, 34–38 matchdays

### 2.2 Domestic Cup
- Single-elimination (knockout) tournament
- Optional: Two-legged ties (home & away) for later rounds
- Extra time + Penalty shootout for draws
- Lower-division teams enter in early rounds
- Seeded draws (pots based on division/ranking)

### 2.3 Continental Club Competition (e.g., Champions League equivalent)
- **Group Stage**: 4–8 groups of 4 teams, round-robin (home & away)
- **Knockout Stage**: Two-legged ties, away goals rule (optional)
- **Final**: Single match at neutral venue
- Qualification based on domestic league finish

### 2.4 International Competition (World Cup equivalent)
- **Qualification**: Groups by confederation, home & away
- **Finals Tournament**: Group stage → Knockout rounds
- Squad selection from national pool (23–26 players)
- Only available in National Manager mode

### 2.5 Super Cup / Charity Shield
- Single match between league winner and cup winner
- Season opener

---

## 3. Calendar System

### 3.1 Season Structure
```
Season Timeline (Example):
──────────────────────────────────────────────────────
Jul     Aug    Sep    Oct    Nov    Dec    Jan    Feb    Mar    Apr    May    Jun
│       │      │      │      │      │      │      │      │      │      │      │
├─Pre───┤      │      │      │      │      │      │      │      │      ├─Off──┤
│Season │◄─────────── League Season (34-38 matchdays) ──────────────►│Season │
│       │      ├──Continental Group──┤      │      ├──Continental KO──────┤   │
│       ├──Cup Early Rounds──┤       │      │      ├─Cup Late Rounds─┤    │   │
│       │      │      │      ├─Intl Break──┤│      ├─Intl Break─┤    │    │   │
│Transfer Window│      │      │      │      │Transfer│  │      │      │    │   │
└───────┘       │      │      │      │      └Window─┘  │      │      │    │   │
```

### 3.2 Calendar Data Model
```dart
class SeasonCalendar {
  final int seasonYear;          // e.g., 2026
  final DateTime seasonStart;    // e.g., Aug 1
  final DateTime seasonEnd;      // e.g., May 31
  final List<GameWeek> gameWeeks;
  final List<TransferWindow> transferWindows;
  final List<InternationalBreak> intlBreaks;
}

class GameWeek {
  final int weekNumber;
  final DateTime startDate;
  final DateTime endDate;
  final List<Fixture> fixtures;
  final List<CompetitionEvent> events;
}
```

### 3.3 Fixture Scheduling Rules
1. No team plays more than 2 matches per game week
2. Minimum 2-day gap between matches for same team
3. International breaks pause domestic competitions
4. Cup matches scheduled midweek when possible
5. Continental matches on Tuesday/Wednesday
6. Derby matches spread across season (not consecutive weeks)

---

## 4. Standings & Tables

### 4.1 League Table
```dart
class LeagueStanding {
  final String teamId;
  int played;
  int won;
  int drawn;
  int lost;
  int goalsFor;
  int goalsAgainst;
  int points;
  List<String> recentForm;    // ["W", "W", "D", "L", "W"]
  int homeWins, homeLosses;
  int awayWins, awayLosses;

  int get goalDifference => goalsFor - goalsAgainst;
}
```

### 4.2 Sorting Algorithm
```
Primary:   Points (descending)
Secondary: Goal Difference (descending)
Tertiary:  Goals Scored (descending)
4th:       Head-to-Head points
5th:       Head-to-Head goal difference
6th:       Fair Play score (fewer cards = higher)
7th:       Random draw (extremely rare)
```

### 4.3 Table Zones
```
Position 1       → Champions / Continental Qualification
Position 2-3     → Continental Qualification
Position 4       → Continental Playoff
Position 15-17   → Relegation Playoff
Position 18-20   → Automatic Relegation
```

---

## 5. Draw System

### 5.1 Cup Draw Algorithm
```
Input:  List<Team> qualified teams
        int numberOfPots (for seeding)

Steps:
1. Sort teams by coefficient/ranking
2. Divide into pots (Pot 1 = top seeds, etc.)
3. For groups: Draw one team per pot into each group
   - Constraint: No two teams from same country (continental)
   - Constraint: No two teams from same pot in one group
4. For knockout: Draw Pot 1 vs Pot 2 pairs
   - Constraint: Group winners vs runners-up
   - Constraint: Cannot face own group opponent
```

### 5.2 Group Draw Example
```dart
class DrawEngine {
  final Random _rng;

  DrawEngine(int seed) : _rng = Random(seed);

  List<Group> drawGroups({
    required List<List<Team>> pots,
    required int groupCount,
    List<DrawConstraint> constraints = const [],
  }) {
    // Initialize empty groups
    // For each pot, shuffle and assign one team per group
    // Validate constraints after each assignment
    // If constraint violated, re-draw that team
  }
}
```

---

## 6. Progression & Qualification

### 6.1 End-of-Season Processing
```
processEndOfSeason(League league):
  1. Finalize standings
  2. Award champion title + trophy
  3. Assign continental qualification spots
  4. Process promotion candidates
  5. Process relegation candidates
  6. Run promotion/relegation playoffs if applicable
  7. Generate next season fixture list
  8. Reset all team stats
  9. Trigger transfer window
  10. Age all players +1 year
  11. Process retirements
  12. Generate youth intake (new young players)
```

### 6.2 Continental Qualification Matrix
```
League Position → Competition Slot:
  Champion         → Continental Cup Group Stage
  Runner-up        → Continental Cup Group Stage
  3rd Place        → Continental Cup Qualifier
  4th Place        → Secondary Continental Cup Group Stage
  5th Place        → Secondary Continental Cup Qualifier
  Cup Winner       → Secondary Continental Cup Group Stage
  (If cup winner already qualified, slot goes to next league position)
```

---

## 7. Match Day Flow (Competition Perspective)

```
OnMatchDay(gameWeek):
  1. Get all fixtures for this gameWeek
  2. For each fixture:
     a. Determine competition context (league/cup/continental)
     b. Load both team squads + tactics
     c. Apply home/away advantage modifiers
     d. Run MatchEngine.simulate(homeTeam, awayTeam, context)
     e. Collect result (goals, scorers, cards, injuries, ratings)
     f. If knockout + draw → run extraTime → run penalties if needed
     g. Update standings / bracket
     h. Update player stats (season totals)
     i. Generate match report
  3. Update league table
  4. Check if round is complete
  5. If cup round complete → schedule next round draw
  6. Generate news items (results, surprises, records)
```

---

## 8. Multi-Season Continuity

- Historical data preserved: past champions, top scorers, records
- Player career history tracks competition appearances
- Team coefficient evolves based on continental performance
- Promotion/relegation changes team composition each season
- Youth players move through age groups
- Regens (regenerated players) replace retiring players
- Stadium expansions unlock over time
