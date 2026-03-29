import 'package:shared_preferences/shared_preferences.dart';

class GameState {
  static final GameState _instance = GameState._();
  factory GameState() => _instance;
  GameState._();

  // Player stats
  int score = 0;
  int crystalsCollected = 0;
  int totalCrystals = 7;
  int xp = 0;
  int playerLevel = 1;
  int enemiesKilled = 0;
  int currentFloor = 1;

  // Difficulty: 0=Easy, 1=Normal, 2=Hard
  int difficulty = 1;

  // High score
  int highScore = 0;

  // Sound
  bool soundEnabled = true;

  // Damage/speed multipliers based on difficulty
  double get enemyDamageMultiplier {
    switch (difficulty) {
      case 0: return 0.5;
      case 2: return 1.5;
      default: return 1.0;
    }
  }

  double get enemySpeedMultiplier {
    switch (difficulty) {
      case 0: return 0.7;
      case 2: return 1.3;
      default: return 1.0;
    }
  }

  String get difficultyName {
    switch (difficulty) {
      case 0: return 'Easy';
      case 2: return 'Hard';
      default: return 'Normal';
    }
  }

  // XP needed for next level
  int get xpForNextLevel => playerLevel * 100;

  // Player derived stats
  double get maxHp => 100.0 + (playerLevel - 1) * 10.0;
  double get attackDamage => 20.0 + (playerLevel - 1) * 5.0;

  // Crystal scoring by rarity
  static int crystalScore(String crystalType) {
    switch (crystalType) {
      case 'blue':
      case 'green':
        return 10; // Common
      case 'yellow':
      case 'pink':
        return 25; // Uncommon
      case 'red':
      case 'violet':
      case 'dark_red':
        return 50; // Rare
      case 'yellow_green':
        return 35; // Special (speed boost)
      default:
        return 10;
    }
  }

  static String crystalRarity(String crystalType) {
    switch (crystalType) {
      case 'blue':
      case 'green':
        return 'Common';
      case 'yellow':
      case 'pink':
        return 'Uncommon';
      case 'red':
      case 'violet':
      case 'dark_red':
        return 'Rare';
      case 'yellow_green':
        return 'Special';
      default:
        return 'Common';
    }
  }

  void addScore(int points) {
    score += points;
  }

  void collectCrystal(String type) {
    crystalsCollected++;
    addScore(crystalScore(type));
  }

  void addXp(int amount) {
    xp += amount;
    while (xp >= xpForNextLevel) {
      xp -= xpForNextLevel;
      playerLevel++;
    }
  }

  void killEnemy() {
    enemiesKilled++;
  }

  void reset() {
    score = 0;
    crystalsCollected = 0;
    xp = 0;
    playerLevel = 1;
    enemiesKilled = 0;
    currentFloor = 1;
  }

  // Persistence
  Future<void> loadHighScore() async {
    final prefs = await SharedPreferences.getInstance();
    highScore = prefs.getInt('dungeon_high_score') ?? 0;
    soundEnabled = prefs.getBool('dungeon_sound') ?? true;
    difficulty = prefs.getInt('dungeon_difficulty') ?? 1;
  }

  Future<void> saveHighScore() async {
    if (score > highScore) {
      highScore = score;
      final prefs = await SharedPreferences.getInstance();
      await prefs.setInt('dungeon_high_score', highScore);
    }
  }

  Future<void> saveSoundSetting() async {
    final prefs = await SharedPreferences.getInstance();
    await prefs.setBool('dungeon_sound', soundEnabled);
  }

  Future<void> saveDifficulty() async {
    final prefs = await SharedPreferences.getInstance();
    await prefs.setInt('dungeon_difficulty', difficulty);
  }
}
