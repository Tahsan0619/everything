# Flutter Project Structure

## 1. Recommended Folder Layout

```
football_career_game/
├── android/                          # Android platform files
├── ios/                              # iOS platform files
├── assets/                           # Game assets (YOUR OWN original assets)
│   ├── images/
│   │   ├── logos/                    # Team logos (generated/original)
│   │   ├── kits/                     # Team kit templates
│   │   ├── flags/                    # Country flags (public domain)
│   │   ├── ui/                       # UI icons, backgrounds, buttons
│   │   ├── stadiums/                 # Stadium illustrations
│   │   └── players/                  # Player silhouettes / generated faces
│   ├── animations/
│   │   ├── match/                    # Match event animations (Rive/Lottie)
│   │   └── ui/                       # UI transition animations
│   ├── audio/
│   │   ├── sfx/                      # Sound effects (whistle, crowd, goal)
│   │   └── music/                    # Background music tracks
│   ├── data/
│   │   ├── teams/                    # JSON: team definitions per country
│   │   │   ├── england.json
│   │   │   ├── spain.json
│   │   │   ├── germany.json
│   │   │   └── ...
│   │   ├── players/                  # JSON: generated player databases
│   │   │   ├── england_players.json
│   │   │   └── ...
│   │   ├── competitions/             # JSON: competition structures
│   │   │   ├── leagues.json
│   │   │   ├── cups.json
│   │   │   └── continental.json
│   │   ├── national_teams.json       # National team data
│   │   ├── names/                    # Name generation pools per nationality
│   │   │   ├── english_names.json
│   │   │   ├── spanish_names.json
│   │   │   └── ...
│   │   └── config/
│   │       ├── game_config.json      # Difficulty settings, default values
│   │       ├── training_config.json  # Training effect tables
│   │       └── economy_config.json   # Financial baseline values
│   └── fonts/                        # Custom fonts
│       └── ...
├── lib/                              # ALL DART CODE
│   ├── main.dart                     # App entry point
│   ├── app.dart                      # MaterialApp / Router setup
│   │
│   ├── core/                         # Shared utilities, no dependencies on features
│   │   ├── constants/
│   │   │   ├── app_constants.dart
│   │   │   ├── game_constants.dart   # Max squad size, season length, etc.
│   │   │   └── colors.dart
│   │   ├── enums/
│   │   │   └── enums.dart            # All game enums
│   │   ├── extensions/
│   │   │   ├── date_extensions.dart
│   │   │   ├── list_extensions.dart
│   │   │   └── string_extensions.dart
│   │   ├── utils/
│   │   │   ├── random_utils.dart     # Seeded RNG helper
│   │   │   ├── math_utils.dart       # Weighted averages, clamp, etc.
│   │   │   ├── name_generator.dart   # Generate player/staff names
│   │   │   └── id_generator.dart     # UUID generation
│   │   └── errors/
│   │       └── app_exceptions.dart
│   │
│   ├── models/                       # Pure Dart data models (no Flutter imports)
│   │   ├── player.dart
│   │   ├── club.dart
│   │   ├── national_team.dart
│   │   ├── manager.dart
│   │   ├── league.dart
│   │   ├── cup_competition.dart
│   │   ├── fixture.dart
│   │   ├── match_result.dart
│   │   ├── match_events.dart         # Goal, Card, Sub, Injury events
│   │   ├── player_match_stats.dart
│   │   ├── season_stats.dart
│   │   ├── contract.dart
│   │   ├── transfer.dart
│   │   ├── training.dart
│   │   ├── finances.dart
│   │   ├── calendar.dart
│   │   ├── news.dart
│   │   ├── save_game.dart
│   │   └── tactics.dart
│   │
│   ├── engine/                       # Pure Dart game logic (NO Flutter!)
│   │   ├── match_engine/
│   │   │   ├── match_engine.dart       # Main simulation entry point
│   │   │   ├── match_state.dart        # Mutable state during simulation
│   │   │   ├── action_resolver.dart    # Resolves each minute's action
│   │   │   ├── probability_calc.dart   # Probability calculations
│   │   │   ├── goal_calculator.dart    # Goal scoring probabilities
│   │   │   ├── possession_model.dart   # Possession calculation
│   │   │   ├── injury_processor.dart   # In-match injury generation
│   │   │   ├── card_processor.dart     # Card/foul logic
│   │   │   ├── substitution_ai.dart    # AI substitution decisions
│   │   │   ├── penalty_shootout.dart   # Shootout simulation
│   │   │   └── match_report.dart       # Post-match report generation
│   │   ├── ai/
│   │   │   ├── team_ai.dart            # AI manager decision-making
│   │   │   ├── transfer_ai.dart        # AI transfer decisions
│   │   │   ├── lineup_ai.dart          # AI lineup selection
│   │   │   └── tactics_ai.dart         # AI tactical adjustments
│   │   ├── competition/
│   │   │   ├── league_engine.dart      # League scheduling, standings
│   │   │   ├── cup_engine.dart         # Cup draws, bracket progression
│   │   │   ├── continental_engine.dart # Continental group + KO
│   │   │   ├── international_engine.dart # International qualifiers
│   │   │   ├── draw_engine.dart        # Draw algorithms
│   │   │   └── calendar_engine.dart    # Season calendar generation
│   │   ├── transfer/
│   │   │   ├── transfer_engine.dart    # Transfer market simulation
│   │   │   ├── valuation_engine.dart   # Player value calculations
│   │   │   ├── negotiation_engine.dart # Bid/counter-bid logic
│   │   │   └── free_agent_market.dart  # Free agent pool
│   │   ├── training/
│   │   │   ├── training_engine.dart    # Training session processing
│   │   │   └── development_engine.dart # Long-term player growth/decline
│   │   ├── finance/
│   │   │   ├── finance_engine.dart     # Revenue/expense processing
│   │   │   ├── sponsorship_engine.dart # Sponsor deal generation
│   │   │   └── wage_engine.dart        # Wage calculations
│   │   ├── player/
│   │   │   ├── player_generator.dart   # Generate new players (youth, regens)
│   │   │   ├── rating_calculator.dart  # Overall rating calculation
│   │   │   ├── morale_engine.dart      # Player morale changes
│   │   │   └── retirement_engine.dart  # Retirement decisions
│   │   ├── news/
│   │   │   └── news_generator.dart     # Generate news/events
│   │   └── game_loop/
│   │       ├── game_loop.dart          # Main advanceDay() / advanceWeek()
│   │       ├── season_processor.dart   # End-of-season logic
│   │       └── save_manager.dart       # Save/load orchestration
│   │
│   ├── data/                         # Data access layer
│   │   ├── database/
│   │   │   ├── app_database.dart       # Drift database definition
│   │   │   ├── tables/                 # Drift table definitions
│   │   │   │   ├── players_table.dart
│   │   │   │   ├── clubs_table.dart
│   │   │   │   ├── fixtures_table.dart
│   │   │   │   └── ...
│   │   │   └── daos/                   # Data Access Objects
│   │   │       ├── player_dao.dart
│   │   │       ├── club_dao.dart
│   │   │       ├── fixture_dao.dart
│   │   │       └── ...
│   │   ├── repositories/
│   │   │   ├── player_repository.dart
│   │   │   ├── club_repository.dart
│   │   │   ├── competition_repository.dart
│   │   │   ├── transfer_repository.dart
│   │   │   ├── save_repository.dart
│   │   │   └── settings_repository.dart
│   │   ├── asset_loaders/
│   │   │   ├── team_data_loader.dart   # Load initial team data from JSON
│   │   │   ├── player_data_loader.dart
│   │   │   └── competition_loader.dart
│   │   └── local/
│   │       └── preferences_service.dart # SharedPreferences wrapper
│   │
│   ├── state/                        # State management (Riverpod or Bloc)
│   │   ├── providers/                # If using Riverpod
│   │   │   ├── game_state_provider.dart
│   │   │   ├── match_provider.dart
│   │   │   ├── squad_provider.dart
│   │   │   ├── transfer_provider.dart
│   │   │   ├── calendar_provider.dart
│   │   │   ├── finance_provider.dart
│   │   │   └── settings_provider.dart
│   │   └── notifiers/
│   │       └── game_state_notifier.dart
│   │
│   ├── ui/                           # All Flutter UI code
│   │   ├── theme/
│   │   │   ├── app_theme.dart
│   │   │   ├── text_styles.dart
│   │   │   └── app_colors.dart
│   │   ├── widgets/                  # Reusable widgets
│   │   │   ├── player_card.dart
│   │   │   ├── team_badge.dart
│   │   │   ├── stat_bar.dart
│   │   │   ├── match_score_card.dart
│   │   │   ├── league_table_widget.dart
│   │   │   ├── formation_display.dart
│   │   │   ├── calendar_widget.dart
│   │   │   ├── news_card.dart
│   │   │   ├── currency_display.dart
│   │   │   └── confirmation_dialog.dart
│   │   ├── screens/                  # Full screens
│   │   │   ├── splash/               # Splash / loading screen
│   │   │   ├── main_menu/            # Main menu (new game, continue, settings)
│   │   │   ├── game_setup/           # New game setup flow
│   │   │   ├── hub/                  # Manager hub (home dashboard)
│   │   │   ├── squad/                # Squad management, lineup selection
│   │   │   ├── tactics/              # Tactics / formation editor
│   │   │   ├── match/                # Match day (pre-match, live sim, post-match)
│   │   │   ├── transfers/            # Transfer market, negotiations
│   │   │   ├── training/             # Training schedule setup
│   │   │   ├── finances/             # Financial overview
│   │   │   ├── calendar/             # Season calendar view
│   │   │   ├── standings/            # League table, cup bracket
│   │   │   ├── player_detail/        # Individual player profile
│   │   │   ├── club_detail/          # Club information
│   │   │   ├── news/                 # News feed / inbox
│   │   │   ├── statistics/           # Season stats, charts
│   │   │   ├── scouting/             # Scout reports
│   │   │   ├── youth_academy/        # Youth academy management
│   │   │   ├── staff/                # Staff management
│   │   │   ├── national_team/        # National team management screens
│   │   │   ├── ai_manager/           # AI Manager mode controls
│   │   │   ├── challenges/           # Challenge mode browser
│   │   │   ├── legends/              # Legends mode selection
│   │   │   ├── awards/               # End of season awards
│   │   │   ├── settings/             # Settings screen
│   │   │   └── save_load/            # Save/load game screens
│   │   └── navigation/
│   │       ├── app_router.dart       # GoRouter / auto_route configuration
│   │       └── route_names.dart
│   │
│   └── services/                     # Platform services
│       ├── audio_service.dart
│       ├── notification_service.dart
│       ├── analytics_service.dart    # Optional: usage analytics
│       └── cloud_save_service.dart   # Optional: cloud backup
│
├── test/                             # Tests
│   ├── engine/                       # Unit tests for game engine
│   │   ├── match_engine_test.dart
│   │   ├── transfer_engine_test.dart
│   │   ├── competition_engine_test.dart
│   │   └── ...
│   ├── models/                       # Model serialization tests
│   │   └── ...
│   ├── data/                         # Repository tests
│   │   └── ...
│   └── ui/                           # Widget tests
│       └── ...
│
├── pubspec.yaml                      # Dependencies
├── analysis_options.yaml             # Lint rules
└── README.md
```

---

## 2. Key Dependencies (pubspec.yaml)

```yaml
name: football_career_game
description: A football management simulation game
version: 1.0.0

environment:
  sdk: ">=3.0.0 <4.0.0"
  flutter: ">=3.10.0"

dependencies:
  flutter:
    sdk: flutter

  # State Management (pick one)
  flutter_riverpod: ^2.4.0
  # OR: flutter_bloc: ^8.1.0

  # Database
  drift: ^2.14.0
  sqlite3_flutter_libs: ^0.5.0

  # Key-Value Storage
  shared_preferences: ^2.2.0
  # OR: hive_flutter: ^1.1.0

  # Navigation
  go_router: ^13.0.0

  # Serialization
  json_annotation: ^4.8.0
  freezed_annotation: ^2.4.0

  # UI Utilities
  fl_chart: ^0.66.0            # Charts for statistics
  flutter_svg: ^2.0.0          # SVG icons
  cached_network_image: ^3.3.0 # If any online images
  auto_size_text: ^3.0.0

  # Animations
  rive: ^0.12.0                # Rive animations
  # OR: lottie: ^3.0.0         # Lottie animations

  # Audio
  audioplayers: ^5.2.0

  # Utilities
  uuid: ^4.2.0                 # ID generation
  intl: ^0.19.0                # Date formatting, i18n
  collection: ^1.18.0          # Enhanced collections
  equatable: ^2.0.5            # Value equality
  path: ^1.9.0

  # Notifications
  flutter_local_notifications: ^17.0.0

dev_dependencies:
  flutter_test:
    sdk: flutter
  flutter_lints: ^3.0.0
  build_runner: ^2.4.0
  drift_dev: ^2.14.0
  json_serializable: ^6.7.0
  freezed: ^2.4.0
  mockito: ^5.4.0
  test: ^1.25.0
```

---

## 3. Architecture Pattern: Clean Architecture Layers

```
┌─────────────────────────────────────────────┐
│  UI Layer (Flutter)                         │
│  - Screens, Widgets, Navigation             │
│  - Depends on: State Layer                  │
├─────────────────────────────────────────────┤
│  State Layer (Riverpod/Bloc)                │
│  - Providers, Notifiers, Cubits             │
│  - Depends on: Engine + Data Layers         │
├─────────────────────────────────────────────┤
│  Engine Layer (Pure Dart)                   │
│  - Game simulation, AI, calculations        │
│  - Depends on: Models only                  │
│  - NO Flutter imports allowed               │
├─────────────────────────────────────────────┤
│  Data Layer                                 │
│  - Repositories, Database, Asset Loaders    │
│  - Depends on: Models only                  │
├─────────────────────────────────────────────┤
│  Models Layer (Pure Dart)                   │
│  - Data classes, Enums, Constants           │
│  - ZERO dependencies on other layers        │
└─────────────────────────────────────────────┘

Rule: Dependencies only flow DOWNWARD. Never upward.
```

---

## 4. Initialization Sequence

```dart
// main.dart
void main() async {
  WidgetsFlutterBinding.ensureInitialized();

  // 1. Initialize database
  final database = AppDatabase();

  // 2. Initialize preferences
  final prefs = await SharedPreferences.getInstance();

  // 3. Initialize audio service
  final audioService = AudioService();
  await audioService.initialize();

  // 4. Initialize notification service
  final notificationService = NotificationService();
  await notificationService.initialize();

  // 5. Run app with dependency injection
  runApp(
    ProviderScope(
      overrides: [
        databaseProvider.overrideWithValue(database),
        preferencesProvider.overrideWithValue(prefs),
        audioServiceProvider.overrideWithValue(audioService),
      ],
      child: const FootballCareerApp(),
    ),
  );
}
```

---

## 5. New Game Initialization Flow

```dart
Future<void> startNewGame({
  required String managerName,
  required String nationality,
  required String selectedClubId,
  required Difficulty difficulty,
  required GameMode mode,
}) async {
  // 1. Load base data from JSON assets
  final teams = await TeamDataLoader.loadCountryTeams(country);
  final players = await PlayerDataLoader.loadPlayers(country);
  final competitions = await CompetitionLoader.loadCompetitions(country);

  // 2. Generate additional random players to fill squads
  final generator = PlayerGenerator(seed: DateTime.now().millisecondsSinceEpoch);
  final generatedPlayers = generator.fillSquads(teams, players);

  // 3. Initialize game state
  final gameState = GameState(
    manager: Manager(name: managerName, nationality: nationality),
    currentClubId: selectedClubId,
    season: SeasonCalendar.generate(startYear: 2026),
    difficulty: difficulty,
    mode: mode,
  );

  // 4. Generate season fixtures
  final calendar = CalendarEngine.generateSeason(
    leagues: competitions.leagues,
    cups: competitions.cups,
  );

  // 5. Save initial state to database
  await saveRepository.createNewSave(gameState, teams, players, calendar);

  // 6. Navigate to hub screen
  router.go('/hub');
}
```

---

## 6. Testing Strategy

```
Priority order for testing:

1. Match Engine (CRITICAL — must be balanced and bug-free)
   - Test that matches produce realistic scorelines
   - Test stat distributions
   - Test edge cases (red cards, injuries, penalties)
   - Test determinism (same seed = same result)

2. Competition Engine
   - Test standings calculations
   - Test fixture scheduling (no conflicts)
   - Test promotion/relegation
   - Test cup draw fairness

3. Transfer Engine
   - Test player valuations are sensible
   - Test AI transfer decisions
   - Test negotiation flow

4. Finance Engine
   - Test revenue calculations
   - Test bankruptcy detection
   - Test wage budget enforcement

5. Player Development
   - Test growth curves
   - Test training effects
   - Test age-related decline

6. UI Tests
   - Widget tests for key components
   - Integration tests for main flows
   - Golden tests for visual regressions
```
