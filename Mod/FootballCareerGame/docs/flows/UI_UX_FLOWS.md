# UI/UX Flow Design

## 1. Screen Map (Complete Navigation)

```
┌──────────────────────────────────────────────────────────────────┐
│                         SPLASH SCREEN                            │
│                    (Load assets, check saves)                    │
└──────────────────────┬───────────────────────────────────────────┘
                       ▼
┌──────────────────────────────────────────────────────────────────┐
│                         MAIN MENU                                │
│  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌─────────┐ ┌────────┐ │
│  │ New Game │ │ Continue │ │ Game     │ │Settings │ │Credits │ │
│  │          │ │          │ │ Modes    │ │         │ │        │ │
│  └────┬─────┘ └────┬─────┘ └────┬─────┘ └────┬────┘ └───┬────┘ │
└───────┼────────────┼────────────┼────────────┼──────────┼───────┘
        ▼            ▼            ▼            ▼          ▼
   Game Setup    Load Save    Mode Select  Settings   Credits
     Flow        Screen       Screen       Screen     Screen
        │            │            │
        ▼            ▼            ▼
   ┌─────────────────────────────────────────────────────────────┐
   │                    MANAGER HUB (Home Dashboard)              │
   │                                                              │
   │  ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐    │
   │  │Squad │ │Match │ │Trans-│ │Train-│ │Finan-│ │Calen-│    │
   │  │      │ │Center│ │fers  │ │ing   │ │ces   │ │dar   │    │
   │  └──┬───┘ └──┬───┘ └──┬───┘ └──┬───┘ └──┬───┘ └──┬───┘    │
   │     │        │        │        │        │        │          │
   │  ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐    │
   │  │Tacti-│ │Stand-│ │Scout-│ │Youth │ │Staff │ │News/ │    │
   │  │cs    │ │ings  │ │ing   │ │Acad. │ │      │ │Inbox │    │
   │  └──────┘ └──────┘ └──────┘ └──────┘ └──────┘ └──────┘    │
   └─────────────────────────────────────────────────────────────┘
```

---

## 2. Game Setup Flow (New Game)

```
Step 1: Choose Game Mode
  ├── Club Career
  ├── National Team
  ├── AI Manager
  ├── Challenge
  └── Legends

Step 2: Manager Profile
  ├── Enter first name
  ├── Enter last name
  ├── Select nationality (dropdown with flag icons)
  └── Optional: Select manager avatar/appearance

Step 3: Select Country (for league)
  ├── Show country cards with flag, league name, difficulty indicator
  ├── Each country shows: number of divisions, top teams preview
  └── Tap to expand and see all leagues in that country

Step 4: Select Team
  ├── Show all teams in selected league
  ├── Each team card shows: badge, name, division, star rating, budget
  ├── Tap team for detailed preview (squad, stadium, history)
  └── "Confirm Selection" button

Step 5: Game Settings
  ├── Difficulty: Beginner / Amateur / Semi-Pro / Professional / Legendary
  ├── Match Simulation Speed: Slow / Normal / Fast / Instant
  ├── Auto-save frequency: Every day / Every week / Manual only
  ├── Currency display format
  └── Half-length for detailed match viewing (e.g., 6/10/15 min)

Step 6: Confirmation
  ├── Summary of all selections
  ├── "Start Career" button
  └── Loading screen (generating fixtures, initializing data)
      → Transition to Hub Screen
```

---

## 3. Manager Hub (Home Dashboard)

This is the central screen the player returns to after every action.

### 3.1 Layout
```
┌─────────────────────────────────────────────────────────┐
│  [Menu ☰]  FOOTY CAREER    [💰 $24.5M]  [📅 Week 12]  │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌─ NEXT MATCH ──────────────────────────────────────┐  │
│  │  🏟️  League - Matchday 12                         │  │
│  │  Home FC  vs  Away United    │  Saturday, Oct 5   │  │
│  │  [View Match]  [Pre-Match]                        │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ LEAGUE POSITION ────┐  ┌─ RECENT FORM ───────────┐ │
│  │  📊 3rd / 20         │  │  W W D L W (11 pts)     │ │
│  │  Points: 25  GD: +12 │  │  Last: 2-0 vs Rival FC  │ │
│  └──────────────────────┘  └─────────────────────────┘  │
│                                                         │
│  ┌─ QUICK ACTIONS ───────────────────────────────────┐  │
│  │  [📋 Squad]  [⚽ Tactics]  [💱 Transfers]         │  │
│  │  [🏃 Training]  [📰 News (3)]  [📊 Standings]    │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ LATEST NEWS ─────────────────────────────────────┐  │
│  │  🔴 BREAKING: Star Player injured in training     │  │
│  │  🟡 Transfer bid received for John Smith          │  │
│  │  🟢 Youth player Alex Jones promoted to 1st team  │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ ADVANCE TIME ────────────────────────────────────┐  │
│  │  [▶ Next Day]  [▶▶ Next Match]  [⏩ Skip Week]   │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
├─────────────────────────────────────────────────────────┤
│  [🏠 Hub] [👥 Squad] [⚽ Match] [💱 Market] [📊 More] │
└─────────────────────────────────────────────────────────┘
```

### 3.2 Bottom Navigation Bar (5 tabs)
```
Tab 1: Hub (Home)          → Dashboard overview
Tab 2: Squad               → Squad list, lineup selection
Tab 3: Match (center, big) → Match center, upcoming/recent
Tab 4: Market              → Transfer market, negotiations
Tab 5: More                → Settings, standings, stats, save, etc.
```

---

## 4. Squad Management Screen

### 4.1 Squad List View
```
┌─────────────────────────────────────────────────────────┐
│  SQUAD  [First Team ▾]  Sort: [Overall ▾]  Filter: [All]│
├─────────────────────────────────────────────────────────┤
│  GOALKEEPERS                                            │
│  ┌──────────────────────────────────────────────────┐   │
│  │ 🟢 #1  D. Martinez    GK   86 OVR   $12.5M     │   │
│  │ 🟢 #13 A. Henderson   GK   74 OVR   $2.1M      │   │
│  └──────────────────────────────────────────────────┘   │
│                                                         │
│  DEFENDERS                                              │
│  ┌──────────────────────────────────────────────────┐   │
│  │ 🟢 #4  R. Johnson     CB   82 OVR   $18.0M     │   │
│  │ 🔴 #5  M. Williams    CB   79 OVR   INJ (3w)   │   │
│  │ 🟢 #2  T. Alexander   RB   78 OVR   $8.5M      │   │
│  │ 🟡 #3  L. Chen        LB   76 OVR   TIRED      │   │
│  └──────────────────────────────────────────────────┘   │
│  ... (MIDFIELDERS, FORWARDS)                            │
├─────────────────────────────────────────────────────────┤
│  Squad: 25/30  │  Avg Age: 26.3  │  Avg OVR: 77       │
└─────────────────────────────────────────────────────────┘

Status indicators:
🟢 Fit and available
🟡 Low fitness / tired
🔴 Injured (shows duration)
🟠 Suspended
⚪ On loan (away)
```

### 4.2 Player Detail Screen (tap a player)
```
┌─────────────────────────────────────────────────────────┐
│  ← Back          PLAYER PROFILE                         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌─ HEADER ──────────────────────────────────────────┐  │
│  │  [Player    ]  D. MARTINEZ          🇦🇷 Argentina │  │
│  │  [Image     ]  Goalkeeper           Age: 28       │  │
│  │  [Silhouette]  Overall: 86          Value: $12.5M │  │
│  │              Contract until: Jun 2029              │  │
│  │              Weekly Wage: $85K                     │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ ATTRIBUTES (tab 1 of 4) ─────────────────────────┐  │
│  │  [Attributes] [Stats] [History] [Contract]         │  │
│  │                                                    │  │
│  │  Diving       ████████████░░░ 85                   │  │
│  │  Handling     █████████████░░ 88                    │  │
│  │  Kicking      ████████░░░░░░ 68                    │  │
│  │  Reflexes     █████████████░░ 87                    │  │
│  │  Positioning  ████████████░░░ 84                    │  │
│  │                                                    │  │
│  │  Composure    █████████████░░ 86                    │  │
│  │  Vision       ████████░░░░░░ 65                    │  │
│  │  Decisions    ████████████░░░ 82                    │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  [List for Transfer]  [Offer Contract]  [Loan Out]      │
└─────────────────────────────────────────────────────────┘
```

---

## 5. Tactics Screen

### 5.1 Formation Editor
```
┌─────────────────────────────────────────────────────────┐
│  TACTICS      Formation: [4-2-3-1 ▾]                    │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌─ PITCH VIEW ──────────────────────────────────────┐  │
│  │                                                    │  │
│  │              [ ST ]                                │  │
│  │                                                    │  │
│  │     [ LW ]   [ CAM ]   [ RW ]                     │  │
│  │                                                    │  │
│  │         [ CDM ]   [ CDM ]                          │  │
│  │                                                    │  │
│  │  [ LB ]  [ CB ]   [ CB ]  [ RB ]                  │  │
│  │                                                    │  │
│  │              [ GK ]                                │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  Drag players to swap positions.                        │
│  Tap player to set individual instructions.             │
│                                                         │
│  ┌─ TEAM INSTRUCTIONS ───────────────────────────────┐  │
│  │  Mentality:    ◀ [═══●══════] ▶  Balanced         │  │
│  │  Tempo:        ◀ [══════●═══] ▶  Fast             │  │
│  │  Passing:      ◀ [═══●══════] ▶  Mixed            │  │
│  │  Defensive:    ◀ [══════●═══] ▶  High Line        │  │
│  │  Pressing:     ◀ [═══════●══] ▶  High             │  │
│  │  Width:        ◀ [═════●════] ▶  Normal           │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ SET PIECES ──────────────────────────────────────┐  │
│  │  Corners: J. Smith    Free Kicks: L. Davis        │  │
│  │  Penalties: K. Wilson Captain: R. Johnson          │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  [Save Tactic]  [Load Preset]  [Reset]                  │
└─────────────────────────────────────────────────────────┘
```

---

## 6. Match Day Flow

### 6.1 Pre-Match Screen
```
┌─────────────────────────────────────────────────────────┐
│  PRE-MATCH            League - Matchday 12              │
├─────────────────────────────────────────────────────────┤
│                                                         │
│     Home FC           VS          Away United           │
│     ⭐⭐⭐⭐             ⭐⭐⭐                      │
│     Form: WWDLW                   Form: LDWWL           │
│     League: 3rd                   League: 8th            │
│                                                         │
│  ┌─ YOUR LINEUP ─────────────────────────────────────┐  │
│  │  (Interactive formation view)                      │  │
│  │  Tap to swap players, drag to adjust positions     │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  SUBSTITUTES: [P1] [P2] [P3] [P4] [P5] [P6] [P7]     │
│                                                         │
│  ┌─ KEY MATCHUP ─────────────────────────────────────┐  │
│  │  Their top scorer vs your best defender            │  │
│  │  J. Santos (15 goals) vs R. Johnson (82 DEF)      │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  [⚙️ Tactics]  [📋 Team Sheet]  [▶️ START MATCH]       │
└─────────────────────────────────────────────────────────┘
```

### 6.2 Live Match Simulation
```
┌─────────────────────────────────────────────────────────┐
│  LIVE   Home FC  2 - 1  Away United     ⏱️ 67:23      │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌─ MATCH TIMELINE ──────────────────────────────────┐  │
│  │  ⚽ 12' - J. Smith (Header from corner)           │  │
│  │  🟨 23' - T. Brown (Reckless tackle)              │  │
│  │  ⚽ 38' - K. Wilson (Penalty) [2-0]               │  │
│  │  ── HALF TIME ──                                   │  │
│  │  ⚽ 52' - M. Rodriguez (Away) (Counter) [2-1]     │  │
│  │  🔄 60' - A.Jones ↔ B.Lee (Tactical)             │  │
│  │  ⏱️ Current: Attacking, ball in their half...      │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ LIVE STATS ──────────────────────────────────────┐  │
│  │  Possession:  58% ████████░░  42%                 │  │
│  │  Shots:       8   ████░░░░░   5                   │  │
│  │  On Target:   5   ███░░░░░░   3                   │  │
│  │  Corners:     4   ██░░░░░░░   2                   │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ ACTIONS ─────────────────────────────────────────┐  │
│  │  [🔄 Substitute]  [📋 Tactics]  [⏩ Speed: 2x]   │  │
│  │  [⏸️ Pause]                                       │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  Sim Speed: [1x] [2x] [5x] [Instant]                   │
└─────────────────────────────────────────────────────────┘
```

### 6.3 Post-Match Screen
```
┌─────────────────────────────────────────────────────────┐
│  FULL TIME         Home FC  2 - 1  Away United          │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ⭐ MAN OF THE MATCH: K. Wilson (8.2 rating)           │
│                                                         │
│  [Match Stats]  [Player Ratings]  [Events]              │
│                                                         │
│  ┌─ PLAYER RATINGS ─────────────────────────────────┐   │
│  │  K. Wilson    ST    8.2  ⚽🅰️                    │   │
│  │  J. Smith     CM    7.8  ⚽                       │   │
│  │  D. Martinez  GK    7.5  4 saves                  │   │
│  │  R. Johnson   CB    7.3                           │   │
│  │  T. Brown     CDM   6.1  🟨                       │   │
│  │  ...                                              │   │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ LEAGUE UPDATE ───────────────────────────────────┐  │
│  │  Position: 3rd → 2nd (+1)  Points: 28             │   │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  [View Full Report]  [Continue →]                        │
└─────────────────────────────────────────────────────────┘
```

---

## 7. Transfer Market Screen

```
┌─────────────────────────────────────────────────────────┐
│  TRANSFER MARKET    Budget: $14.2M   Wage: $280K/$350K │
├─────────────────────────────────────────────────────────┤
│  [🔍 Search]  [My Transfers]  [Shortlist]  [Loan]      │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  Search Filters:                                        │
│  Position: [Any ▾]  Age: [16-40]  OVR: [60-99]        │
│  Price: [$0 - $50M]  Nationality: [Any ▾]              │
│  [Apply Filters]                                        │
│                                                         │
│  RESULTS (47 players found)                             │
│  ┌──────────────────────────────────────────────────┐   │
│  │  L. Fernandez   ST  24  83 OVR  $22M   🇧🇷      │   │
│  │  Club: Rival FC  │  Goals: 12  │  Contract: 2yr  │   │
│  │  [View] [Scout] [Make Bid] [⭐ Shortlist]        │   │
│  ├──────────────────────────────────────────────────┤   │
│  │  A. Müller      CM  21  78 OVR  $8.5M  🇩🇪      │   │
│  │  Club: German FC │  Assists: 8 │  Contract: 4yr  │   │
│  │  [View] [Scout] [Make Bid] [⭐ Shortlist]        │   │
│  ├──────────────────────────────────────────────────┤   │
│  │  ...more results...                               │   │
│  └──────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────┘
```

### 7.1 Transfer Negotiation Flow
```
Make Bid → Set offer amount, add-ons, clauses
  → Wait for response (advance time)
    → ACCEPTED: Negotiate personal terms with player
      → Set wage, contract length, bonuses
        → Player accepts → Deal complete! 🎉
        → Player rejects → Improve offer or walk away
    → REJECTED: Increase bid or walk away
    → COUNTERED: Accept counter or re-negotiate
```

---

## 8. Training Screen

```
┌─────────────────────────────────────────────────────────┐
│  TRAINING SCHEDULE       Facility Level: ★★★☆☆         │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌─ WEEKLY SCHEDULE ─────────────────────────────────┐  │
│  │  MON    TUE    WED    THU    FRI    SAT    SUN    │  │
│  │  ⚽     🛡️     🏟️     🏃     ⚽     🎮     😴    │  │
│  │  ATK    DEF    MATCH  PHY    TECH   MATCH  REST   │  │
│  │  Med    High   ----   Med    Med    ----   ----   │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  Tap a day to change focus & intensity.                  │
│  Match days and day after are automatically rest.        │
│                                                         │
│  ┌─ TRAINING REPORT (Last Week) ─────────────────────┐  │
│  │  Top performers:                                   │  │
│  │  ⬆️ J. Smith:    +0.3 Shooting, +0.2 Finishing    │  │
│  │  ⬆️ A. Jones:    +0.4 Pace, +0.1 Stamina         │  │
│  │  ⬇️ T. Brown:    Poor training (-0.1 Passing)     │  │
│  │  Overall squad training rating: 7.2/10             │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ INDIVIDUAL TRAINING ─────────────────────────────┐  │
│  │  Assign specific players to focused individual      │  │
│  │  programs (max 3 players at a time):               │  │
│  │  Slot 1: [K. Wilson → Finishing Focus]             │  │
│  │  Slot 2: [A. Jones → Pace Development]             │  │
│  │  Slot 3: [Empty - Assign Player]                   │  │
│  └───────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
```

---

## 9. Financial Overview Screen

```
┌─────────────────────────────────────────────────────────┐
│  FINANCES            Balance: $24.5M  Status: HEALTHY   │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌─ SEASON SUMMARY ──────────────────────────────────┐  │
│  │  Revenue:  $42.3M  ████████████████░░ (+15% YoY)  │  │
│  │  Expenses: $38.1M  ██████████████░░░░             │  │
│  │  Profit:   +$4.2M  ✅                             │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ REVENUE BREAKDOWN ───────────────────────────────┐  │
│  │  [Pie chart or bar chart]                          │  │
│  │  TV Money:      $18.0M (42%)                      │  │
│  │  Matchday:      $8.5M  (20%)                      │  │
│  │  Sponsorship:   $7.2M  (17%)                      │  │
│  │  Transfers:     $5.0M  (12%)                      │  │
│  │  Prize Money:   $2.1M  (5%)                       │  │
│  │  Other:         $1.5M  (4%)                       │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  ┌─ WAGE BILL ───────────────────────────────────────┐  │
│  │  Weekly wages: $280K / $350K budget               │  │
│  │  ████████████████████░░░░░ 80% utilized           │  │
│  │  Top earners:                                     │  │
│  │  1. K. Wilson   $55K/wk                           │  │
│  │  2. R. Johnson  $45K/wk                           │  │
│  │  3. D. Martinez $42K/wk                           │  │
│  └───────────────────────────────────────────────────┘  │
│                                                         │
│  [Upgrade Stadium]  [Upgrade Facilities]  [View History]│
└─────────────────────────────────────────────────────────┘
```

---

## 10. Calendar/Fixture Screen

```
┌─────────────────────────────────────────────────────────┐
│  CALENDAR          Season 2026/27       [Month ▾]       │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ◀ OCTOBER 2026 ▶                                      │
│  ┌───┬───┬───┬───┬───┬───┬───┐                         │
│  │Mon│Tue│Wed│Thu│Fri│Sat│Sun│                          │
│  ├───┼───┼───┼───┼───┼───┼───┤                         │
│  │   │   │ 1 │ 2 │ 3 │⚽4│ 5 │  ← Oct 4: League match │
│  │ 6 │ 7 │⚽8│ 9 │10 │⚽11│12│  ← Cup match + League  │
│  │13 │14 │15 │16 │17 │⚽18│19│  ← League match        │
│  │🌍 │🌍 │🌍 │23 │24 │⚽25│26│  ← Intl break + match │
│  │27 │28 │⚽29│30 │31 │   │   │  ← Cup match          │
│  └───┴───┴───┴───┴───┴───┴───┘                         │
│                                                         │
│  UPCOMING FIXTURES:                                     │
│  ┌──────────────────────────────────────────────────┐   │
│  │  Oct 4  │ League   │ Home FC vs Rival FC    (H) │   │
│  │  Oct 8  │ Cup R3   │ Home FC vs Lower FC    (A) │   │
│  │  Oct 11 │ League   │ City FC  vs Home FC    (A) │   │
│  │  Oct 18 │ League   │ Home FC vs United FC   (H) │   │
│  │  Oct 25 │ League   │ Town FC  vs Home FC    (A) │   │
│  │  Oct 29 │ Cup R4   │ TBD (draw pending)         │   │
│  └──────────────────────────────────────────────────┘   │
│                                                         │
│  RECENT RESULTS:                                        │
│  ┌──────────────────────────────────────────────────┐   │
│  │  Sep 28 │ League │ Home FC 2-1 Away Utd    ✅   │   │
│  │  Sep 21 │ League │ Big FC  3-2 Home FC     ❌   │   │
│  └──────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────┘
```

---

## 11. Standings Screen

```
┌─────────────────────────────────────────────────────────┐
│  STANDINGS          [League ▾]  [Full Table ▾]          │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  Premier League - Season 2026/27                        │
│  ┌────┬──────────────┬──┬──┬──┬──┬────┬───┬──────────┐ │
│  │ #  │ Team         │P │W │D │L │GD  │Pts│ Form     │ │
│  ├────┼──────────────┼──┼──┼──┼──┼────┼───┼──────────┤ │
│  │ 1  │ Champions FC │12│9 │2 │1 │+18 │29 │ WWWDW    │ │
│  │ 2  │🔵 Home FC   │12│8 │3 │1 │+14 │27 │ WWDLW    │ │
│  │ 3  │ Big Club FC  │12│8 │2 │2 │+12 │26 │ WLWWW    │ │
│  │ ...│ ...          │  │  │  │  │    │   │          │ │
│  │ 17 │ Struggling FC│12│3 │2 │7 │-8  │11 │ LLDLL    │ │
│  │ 18 │ ↓ Bottom FC  │12│2 │4 │6 │-12 │10 │ DLLDL    │ │
│  │ 19 │ ↓ Weak FC    │12│2 │3 │7 │-15 │ 9 │ LLLWL    │ │
│  │ 20 │ ↓ Last FC    │12│1 │3 │8 │-20 │ 6 │ LLLDL    │ │
│  └────┴──────────────┴──┴──┴──┴──┴────┴───┴──────────┘ │
│                                                         │
│  🟢 Continental spots  🟡 Playoff  🔴 Relegation       │
│  🔵 Your team                                           │
│                                                         │
│  [Top Scorers]  [Top Assists]  [Clean Sheets]           │
└─────────────────────────────────────────────────────────┘
```

---

## 12. Design System Guidelines

### 12.1 Color Palette
```
Primary:      #1A237E (Deep blue — authority, professionalism)
Secondary:    #00C853 (Green — success, money, pitch)
Accent:       #FFD600 (Gold — trophies, premium)
Background:   #F5F5F5 (Light gray)
Surface:      #FFFFFF (White cards)
Dark BG:      #121212 (For dark mode)
Error:        #D32F2F (Red — injuries, losses)
Warning:      #FFA000 (Amber — suspensions, caution)
```

### 12.2 Typography
```
Headlines:    Bold, 20-28sp (team names, scores, headers)
Body:         Regular, 14-16sp (descriptions, news text)
Caption:      Light, 12sp (dates, secondary info)
Numbers:      Monospace/Tabular (stats, standings — for alignment)
```

### 12.3 Component Library (Build These First)
```
1. PlayerCard — compact player info row (name, pos, ovr, status)
2. TeamBadge — circular team logo with optional size variants
3. StatBar — horizontal bar with label + value (for attributes)
4. ScoreCard — match score display (team vs team)
5. FormIndicator — WWDLW colored circles
6. RatingBadge — circular badge with 6.0-10.0 rating, color-coded
7. PositionTag — colored chip showing position abbreviation
8. CurrencyDisplay — formatted money display with icon
9. CountdownTimer — for transfer deadlines, match time
10. NewsCard — headline + category icon + priority indicator
11. FormationPitch — interactive pitch with player dots
12. StandingsRow — league table row with all columns
13. CalendarDay — day cell with event indicators
14. NegotiationSlider — for setting bid amounts
15. ConfirmationDialog — reusable confirm/cancel modal
```

### 12.4 Animation Guidelines
```
- Screen transitions: Slide left/right (300ms, easeInOut)
- Card expansion: Expand/collapse (200ms)
- Goal celebration: Shake + scale pulse on score update
- Tab switching: Fade crossfade (200ms)
- Loading: Skeleton shimmer on list items
- Match events: Slide in from right with brief flash
- Number changes: Count-up animation for stats
```
