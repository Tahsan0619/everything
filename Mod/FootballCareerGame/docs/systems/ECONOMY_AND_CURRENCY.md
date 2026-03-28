# Economy & Currency System Design

## 1. Overview

The game economy simulates realistic football club finances. Revenue flows in
from multiple sources, expenses drain the budget, and the player must balance
short-term competitiveness with long-term financial health.

---

## 2. Currency Model

### 2.1 Primary Currency: In-Game Money
```dart
class ClubFinances {
  double balance;              // Current bank balance
  double transferBudget;       // Allocated for transfers (subset of balance)
  double wageBudget;           // Weekly wage cap set by board
  double currentWeeklyWages;   // Actual weekly wage commitments
  double seasonRevenue;        // Total income this season
  double seasonExpenses;       // Total spending this season
}
```

### 2.2 Optional Premium Currency (Coins / Gems)
If the game has a free-to-play model, a secondary currency can accelerate
certain actions. This is **entirely optional** and the game must be fully
playable without it.

```dart
class PremiumCurrency {
  int coins;

  // What coins can buy (convenience, NOT power):
  // - Speed up injury recovery (50% faster)
  // - Unlock additional scout reports
  // - Unlock cosmetic stadium themes
  // - Skip to next match (instead of advancing day by day)
  // - Extra save slots
  // - Cosmetic manager outfits

  // What coins CANNOT buy (no pay-to-win):
  // - Player stat boosts
  // - Match result manipulation
  // - Free transfers of top players
  // - Unlimited budget
}
```

---

## 3. Revenue Streams

### 3.1 Revenue Sources
```
Revenue Type          │ Frequency   │ Amount Range        │ Factors
──────────────────────┼─────────────┼─────────────────────┼───────────────
Match Day Revenue     │ Per match   │ $50K - $2M          │ Stadium size, ticket prices, opponent
Season Tickets        │ Per season  │ $1M - $30M          │ Stadium size, fan loyalty, team success
TV Broadcasting       │ Per season  │ $5M - $100M         │ League level, final position, matches aired
Prize Money (League)  │ End season  │ $2M - $50M          │ Final league position
Prize Money (Cup)     │ Per round   │ $500K - $20M        │ Round reached, competition prestige
Prize Money (Cont.)   │ Per round   │ $2M - $80M          │ Group/KO stage reached
Sponsorship           │ Per season  │ $3M - $60M          │ Team reputation, league level, results
Merchandise           │ Per season  │ $1M - $40M          │ Fan base size, star players, trophies
Player Sales          │ On transfer │ Variable             │ Player value, negotiation
Loan Fees             │ Per loan    │ $100K - $5M/season  │ Player quality, loan type
Youth Academy Sales   │ On transfer │ $500K - $20M        │ Youth quality, reputation
Sell-on Clauses       │ On trigger  │ % of future sale     │ Negotiated at sale time
```

### 3.2 Revenue Calculation
```dart
double calculateMatchDayRevenue(Match match, Club club) {
  int attendance = _calculateAttendance(match, club);
  double ticketPrice = club.ticketPricePolicy; // Set by manager

  double baseRevenue = attendance * ticketPrice;

  // Modifiers
  if (match.competition.type == CompType.continental) baseRevenue *= 1.3;
  if (match.isDerby) baseRevenue *= 1.15;
  if (match.isCupFinal) baseRevenue *= 2.0;

  // Concessions (food, merch at stadium)
  baseRevenue *= 1.15;

  return baseRevenue;
}

int _calculateAttendance(Match match, Club club) {
  double fillRate = 0.6; // Base 60% capacity

  fillRate += club.fanLoyalty / 200;            // +0 to +0.50
  fillRate += club.recentForm.average / 200;    // +0 to +0.50 based on form
  if (match.opponent.isRival) fillRate += 0.15;
  if (match.competition.prestige > 80) fillRate += 0.10;

  fillRate = fillRate.clamp(0.3, 1.0);
  return (club.stadiumCapacity * fillRate).round();
}
```

### 3.3 TV Money Distribution
```dart
Map<int, double> tvMoneyByPosition(League league) {
  double totalPool = league.tvDeal; // e.g., $500M for top league

  // 50% shared equally
  // 25% based on final position (merit)
  // 25% based on TV appearances

  final equalShare = totalPool * 0.50 / league.teamCount;

  return {
    for (int pos = 1; pos <= league.teamCount; pos++)
      pos: equalShare +
           (totalPool * 0.25 * (league.teamCount - pos + 1) / _triangleSum(league.teamCount)) +
           _tvAppearanceMoney(pos, totalPool * 0.25),
  };
}
```

---

## 4. Expense Categories

### 4.1 Expense Types
```
Expense Type          │ Frequency   │ Amount Range        │ Notes
──────────────────────┼─────────────┼─────────────────────┼───────────────
Player Wages          │ Weekly      │ $5K - $500K/week    │ Biggest expense, per player
Staff Wages           │ Weekly      │ $20K - $200K total  │ Coaches, scouts, medical
Transfer Fees         │ On purchase │ $100K - $200M       │ Negotiated per deal
Agent Fees            │ On signing  │ 5-15% of transfer   │ Mandatory in transfers
Signing Bonuses       │ On signing  │ $50K - $10M         │ Part of contract negotiation
Stadium Maintenance   │ Monthly     │ $100K - $1M         │ Based on stadium size
Training Facility     │ Monthly     │ $50K - $500K        │ Based on facility level
Youth Academy         │ Monthly     │ $100K - $1M         │ Based on academy level
Loan Wages (paying)   │ Weekly      │ Varies              │ When you loan in a player
Compensation (sacked) │ One-time    │ Remaining contract  │ When releasing a player
Taxes & Levies        │ Quarterly   │ 5-15% of revenue    │ Based on country
Travel Costs          │ Per away match │ $10K - $200K     │ Continental = higher
```

### 4.2 Wage Structure
```dart
class PlayerContract {
  final String playerId;
  double weeklyWage;              // Base weekly salary
  double signingBonus;            // One-time payment
  int contractLengthYears;        // 1-5 years typical
  DateTime contractStart;
  DateTime contractEnd;

  // Bonuses
  double goalBonus;               // Per goal scored
  double assistBonus;             // Per assist
  double cleanSheetBonus;         // Per clean sheet (defenders/GK)
  double appearanceBonus;         // Per match started
  double winBonus;                // Per match won
  double trophyBonus;             // Per trophy won

  // Clauses
  double? releaseClause;          // If met, player MUST be sold
  double? minimumFeeRelease;      // Player can leave if fee met
  double? sellOnPercentage;       // % of future sale goes to previous club
  bool? optionToExtend;           // Club can extend by 1 year
  double? loyaltyBonus;           // Paid if player stays full contract
  double? relegationWageReduction; // Wage cut if team relegated
}
```

---

## 5. Transfer Market

### 5.1 Player Valuation
```dart
double calculatePlayerValue(Player player) {
  // Base value from overall rating
  double base = _ratingToValue(player.overallRating);
  // Rating 60 → $500K, 70 → $5M, 80 → $30M, 85 → $60M, 90 → $120M

  // Age modifier (peak value at 25-27)
  double ageMod = _ageValueCurve(player.age);
  // 18 → 0.6x, 22 → 0.9x, 25 → 1.0x, 28 → 0.85x, 32 → 0.5x, 36 → 0.15x

  // Potential modifier (young high-potential = premium)
  if (player.age < 24) {
    double potentialPremium = (player.potentialCeiling - player.overallRating) / 100;
    ageMod += potentialPremium * 0.5;
  }

  // Contract modifier (less time = less value)
  double contractMod = _contractLengthModifier(player.contract.remainingYears);
  // 4+ years → 1.0x, 2 years → 0.8x, 1 year → 0.5x, <6 months → 0.2x

  // Reputation modifier (famous players = premium)
  double repMod = 1.0 + (player.internationalCaps / 200); // Max +0.5x

  // Position scarcity (strikers/GKs worth more)
  double posMod = _positionValueModifier(player.primaryPosition);

  return (base * ageMod * contractMod * repMod * posMod).roundToDouble();
}
```

### 5.2 Transfer Negotiation Flow
```
Scout Report → Identify Target → Make Enquiry
  → Club responds (accept/reject/counter)
    → If accepted: Negotiate personal terms with player
      → Player responds (accept/reject/counter)
        → If accepted: Deal complete, pay fee
        → If rejected: Improve offer or walk away
    → If rejected: Increase offer or walk away
    → If countered: Accept counter or negotiate further (max 3 rounds)

Loan Negotiation:
  Same flow but negotiating:
  - Loan fee (one-time)
  - Wage split (what % each club pays)
  - Option/obligation to buy
  - Recall clause
```

### 5.3 Transfer Window Rules
```
Summer Window:  Jun 1 - Aug 31 (configurable by league)
Winter Window:  Jan 1 - Jan 31

During windows:
  - Can buy/sell/loan players
  - Free agents can sign anytime (no window restriction)
  - Players on expiring contracts can pre-agree to join from Jan 1

Outside windows:
  - Can only sign free agents
  - Can release players (compensation required)
  - Can negotiate future deals
```

### 5.4 Free Agency
```dart
class FreeAgentMarket {
  List<Player> freeAgents; // Players without contracts

  // Types of free agents:
  // - Released players (contract terminated)
  // - Expired contracts (didn't renew)
  // - Youth players not given pro contract
  // - Retired players who came back

  // Signing a free agent:
  // - No transfer fee
  // - Still need to agree personal terms
  // - Agent fee applies (~$100K - $5M)
  // - Signing bonus often higher (incentive to join)
}
```

---

## 6. Financial Health System

### 6.1 Financial Status Levels
```
Status          │ Condition                     │ Consequences
────────────────┼───────────────────────────────┼──────────────────
Wealthy         │ Balance > 3x annual expenses  │ Board gives bigger budget
Healthy         │ Balance > annual expenses      │ Normal operations
Stable          │ Balance > 0                    │ Tight but manageable
Struggling      │ Balance < 0, < 6 months debt  │ Board restricts transfers
In Debt         │ Balance < 0, > 6 months        │ Must sell players, wage cap reduced
Financial Crisis│ Debt > 50% of revenue          │ Points deduction risk, forced sales
Administration  │ Debt > 100% of revenue          │ -10 points, transfer embargo
```

### 6.2 Board Interference
```
When finances are bad, the board may:
  - Reject transfer bids (too expensive)
  - Force you to sell a star player
  - Reduce wage budget
  - Cancel stadium expansion
  - Demand you sell before buying
  - Threaten sacking for financial mismanagement
```

---

## 7. Stadium & Facilities

### 7.1 Stadium Upgrades
```
Level │ Capacity  │ Cost      │ Build Time │ Revenue Impact
──────┼───────────┼───────────┼────────────┼──────────────
1     │ 5,000     │ Default   │ -          │ Baseline
2     │ 10,000    │ $5M       │ 6 months   │ +80% matchday
3     │ 20,000    │ $15M      │ 9 months   │ +150% matchday
4     │ 35,000    │ $40M      │ 12 months  │ +250% matchday
5     │ 50,000    │ $80M      │ 18 months  │ +400% matchday
6     │ 75,000    │ $150M     │ 24 months  │ +600% matchday
```

### 7.2 Training Facilities
```
Level │ Cost   │ Effect
──────┼────────┼──────────────────────────────
1     │ Free   │ Base training effectiveness
2     │ $2M    │ +15% training gain
3     │ $5M    │ +30% training gain, -10% injury risk
4     │ $10M   │ +45% training gain, -20% injury risk
5     │ $25M   │ +60% training gain, -30% injury risk, faster recovery
```

### 7.3 Youth Academy
```
Level │ Cost   │ Effect
──────┼────────┼──────────────────────────────
1     │ Free   │ 2-3 youth players per year, rating 40-55
2     │ $3M    │ 3-4 youth players per year, rating 45-60
3     │ $8M    │ 4-5 youth players per year, rating 50-65
4     │ $15M   │ 5-6 youth players per year, rating 55-70
5     │ $30M   │ 6-8 youth players per year, rating 60-78, occasional gem
```

---

## 8. Sponsorship System

```dart
class SponsorshipDeal {
  final String sponsorName;       // Generated company name
  final SponsorType type;         // SHIRT, SLEEVE, STADIUM, TRAINING_KIT
  final double annualPayment;
  final int durationYears;
  final List<SponsorBonus> bonuses;

  // Bonuses:
  // +$1M for winning the league
  // +$500K for continental qualification
  // +$200K per TV appearance
}

// Sponsor offers depend on:
// - Team reputation
// - League prestige
// - Current standings
// - Stadium size
// - Social media following (abstracted metric)
```
