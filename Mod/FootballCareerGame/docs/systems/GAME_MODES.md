# Game Modes Design

## 1. Overview of Modes

This game features **6 distinct game modes**, each offering a unique perspective
on football management. All modes share the same core engine (match simulation,
player system, competition system) but differ in scope, objectives, and constraints.

---

## 2. Mode 1: Club Career Mode (Primary Mode)

### 2.1 Description
The player manages a single club across multiple seasons. Build a dynasty,
win trophies, develop youth, manage finances, and navigate the transfer market.

### 2.2 Setup Flow
```
Choose Difficulty → Select Country → Select League/Division
  → Select Team (or create custom team)
    → Set Manager Name & Nationality
      → Optional: Customize starting preferences
        → Season begins (Pre-season phase)
```

### 2.3 Player Responsibilities
- Select starting XI and substitutes
- Set tactics and formation
- Make transfer decisions (buy/sell/loan)
- Manage training schedules
- Handle contract renewals
- Set youth academy priorities
- Press conferences (affects morale)
- Board objectives (must meet or face sacking)

### 2.4 Board Objectives Examples
```dart
class BoardObjective {
  final String description;
  final ObjectiveType type;
  final ObjectiveDifficulty difficulty;
  final int seasonDeadline;
  bool completed;
}

// Examples by team tier:
// Top Club: "Win the league", "Reach continental semi-final"
// Mid Club: "Finish top half", "Reach cup quarter-final"
// Small Club: "Avoid relegation", "Develop 2 youth players to first team"
// Newly Promoted: "Survive in the league", "Increase revenue by 10%"
```

### 2.5 Manager Reputation System
```
Reputation: 0 - 100 scale

Gains:
  +5  Win a trophy
  +3  Exceed board expectations
  +2  Win a big match (top rival)
  +1  Each month of good form

Losses:
  -5  Get sacked
  -3  Miss board objectives
  -2  Losing streak (5+ games)
  -1  Fan dissatisfaction

Higher reputation unlocks:
  - Job offers from bigger clubs
  - Better players willing to sign
  - Higher salary offers
  - Media/press influence
```

### 2.6 Sacking Conditions
```
Manager gets sacked if:
  - Board confidence drops below 20%
  - Relegated (unless board expected relegation battle)
  - Massive underperformance (predicted 3rd, finishing 18th)
  - Financial ruin (overspending beyond budget)

After sacking:
  - Apply for new jobs (limited by reputation)
  - Take a break (advance time, wait for opportunities)
  - Accept lower-tier job to rebuild reputation
```

---

## 3. Mode 2: National Team Manager Mode

### 3.1 Description
Manage a national team through international competitions (World Cup, Continental
Championship). Limited interaction — you select squads from available players
but don't control their club training or transfers.

### 3.2 Key Differences from Club Mode
| Aspect | Club Mode | National Mode |
|--------|-----------|---------------|
| Squad | You build via transfers | You select from country's pool |
| Training | Full control | Cannot train, only set tactics |
| Matches | Weekly | Monthly (international breaks) |
| Budget | Full finance management | Only negotiating your salary |
| Duration | Year-round | Concentrated periods |
| Squad size | 25-30 registered | 23-26 per tournament |

### 3.3 National Team Flow
```
Year Cycle:
  Sep-Nov  → World Cup Qualifiers (2-3 matchdays per window)
  Mar      → Friendlies / Qualifier Playoffs
  Jun      → Continental Championship / World Cup (if qualified)
  Sep      → New qualification cycle begins

Between windows:
  - Scout players performing well at clubs
  - Review player form and fitness (read-only)
  - Plan tactical approach for next matches
  - Call-up squad for next window
```

### 3.4 Squad Selection System
```dart
class NationalSquadSelection {
  final String nationId;
  final List<Player> eligiblePool;     // All players with this nationality
  final List<Player> calledUpSquad;    // 23-26 selected

  // Eligibility rules:
  // - Must hold nationality
  // - Must be at least 16 years old
  // - Not banned/suspended from international duty
  // - Can switch nationality before earning 3 senior caps (one-time)

  // Selection UI shows:
  // - Player club form (recent match ratings)
  // - Injury status
  // - Previous international caps/goals
  // - Position coverage (need minimum per position)
}
```

### 3.5 Dual Career Option
Advanced players can manage a club AND a national team simultaneously.
National team duties happen during international breaks; club duties continue
otherwise.

---

## 4. Mode 3: AI Manager Mode

### 4.1 Description
An innovative mode where the player sets high-level strategy and the AI
executes. Think of it as being a "Director of Football" — you set the vision,
budget priorities, and playing philosophy, then watch as an AI manager makes
day-to-day decisions.

### 4.2 Player Controls
```
Strategic Decisions (set once per season, adjustable):
  ├── Playing Philosophy: Possession / Counter / Balanced / Physical
  ├── Transfer Policy: Buy Young / Buy Stars / Balanced / Academy Focus
  ├── Financial Priority: Invest in Squad / Invest in Facilities / Save Money
  ├── Youth Policy: Promote Aggressively / Develop Slowly / Ignore
  ├── Risk Tolerance: Conservative / Moderate / Aggressive
  └── Target: Win Everything / Build Gradually / Survive

The AI Manager then:
  ├── Selects starting XI each match based on philosophy
  ├── Makes transfer decisions within budget policy
  ├── Sets training based on philosophy
  ├── Handles contract renewals  
  └── Adjusts tactics match-by-match
```

### 4.3 Player Interventions
The player can override AI decisions with limited "intervention points":
```
Intervention Points: 10 per season (refreshed at start)
  - Override starting XI for a match: 1 point
  - Block a transfer: 1 point
  - Force a transfer target: 2 points
  - Change formation for a match: 1 point
  - Sack/hire coaching staff: 2 points
  - Adjust budget allocation: 1 point
```

### 4.4 Why This Mode is Fun
- Watch your club evolve over decades without micromanagement
- Set long-term vision and see it unfold
- Great for players who want lighter gameplay sessions
- Interesting to compare AI decisions with what you'd do
- Simulate years quickly to see long-term outcomes

---

## 5. Mode 4: Challenge Mode

### 5.1 Description
Pre-designed scenarios with specific win conditions and constraints.
Great for short play sessions.

### 5.2 Challenge Types
```
1. GREAT ESCAPE
   "Your team is bottom of the league with 10 games remaining.
    Win condition: Avoid relegation."
   
2. TITLE RACE
   "You're 5 points behind the leader with 8 games to go.
    Win condition: Win the league."

3. CUP RUN
   "Take a lower-league team through the cup.
    Win condition: Win the Cup Final."

4. YOUTH ONLY
   "No transfers allowed. Only youth academy players.
    Win condition: Finish in top half after 3 seasons."

5. ZERO TO HERO
   "Start in the lowest division with minimal budget.
    Win condition: Reach the top division."

6. CONTINENTAL GLORY
   "Win the continental championship.
    Constraint: Limited transfer budget."

7. UNBEATEN SEASON
   "Go an entire season without losing.
    Fail condition: Any league loss."

8. REBUILD
   "Star players sold. Squad in disarray.
    Win condition: Reach top 4 in 2 seasons."
```

### 5.3 Challenge Data Model
```dart
class Challenge {
  final String id;
  final String name;
  final String description;
  final String teamId;
  final int startGameWeek;
  final int endGameWeek;
  final ChallengeWinCondition winCondition;
  final List<ChallengeConstraint> constraints;
  final ChallengeDifficulty difficulty;   // 1-5 stars
  final int rewardCoins;
}
```

---

## 6. Mode 5: Legends Mode (Historical)

### 6.1 Description
Relive or rewrite historical football moments. Manage a famous team
from a specific era with historically-inspired player attributes.

### 6.2 Approach
- Pre-built teams with fictional player names inspired by real eras
- Historically accurate league compositions for that era
- Objective: Replicate or exceed historical achievements
- Example: "Manage a dominant Spanish club in 2009-era football"

### 6.3 Implementation
```dart
class LegendScenario {
  final String id;
  final String title;
  final String era;              // "2009-2012"
  final String description;
  final TeamSetup startingTeam;
  final LeagueSetup leagueSetup;
  final List<Objective> objectives;
  final int seasons;             // How many seasons this scenario spans
}
```

---

## 7. Mode 6: Online Seasons (Future / Optional)

### 7.1 Description
Asynchronous multiplayer where players manage teams in the same league.
Each player logs in and makes their decisions; matches simulate when
both teams have submitted lineups.

### 7.2 Flow
```
Create/Join League (invite code) → Draft Players → Set Lineup
  → Matches simulate daily at set time → Check results
  → Adjust squad → Repeat for season (30-day real-time season)
```

### 7.3 Technical Requirements
- Backend server for league state
- Push notifications for match results
- Anti-cheat validation
- Turn timer so games progress even if someone doesn't log in

*Note: This mode requires online infrastructure. Can be Phase 2.*

---

## 8. Mode Selection Screen Flow

```
Main Menu
  └── Game Modes
       ├── 🏟️ Club Career      → "Build your dynasty from the dugout"
       ├── 🌍 National Team    → "Lead your country to glory"
       ├── 🤖 AI Manager       → "Set the vision, watch it unfold"
       ├── ⚡ Challenges        → "Test your skills in unique scenarios"
       ├── 🏆 Legends          → "Rewrite football history"
       └── 🌐 Online Seasons   → "Compete against other managers" (Phase 2)
```

---

## 9. Shared Systems Across All Modes

All modes share these systems (no duplication):
- Match Engine (same simulation for all modes)
- Player Attribute System
- Competition Structure (leagues, cups)
- Standings & Statistics
- Calendar System
- Save/Load System
- Settings (difficulty, sim speed)
- News Generation

Mode-specific code should be isolated in feature modules that plug
into the shared engine.
