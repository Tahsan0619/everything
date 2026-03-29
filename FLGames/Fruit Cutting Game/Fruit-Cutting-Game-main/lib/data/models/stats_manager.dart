import 'package:shared_preferences/shared_preferences.dart';

class StatsManager {
  static const _keyTotalFruitsCut = 'totalFruitsCut';
  static const _keyTotalGamesPlayed = 'totalGamesPlayed';
  static const _keyBestScoreEasy = 'bestScoreEasy';
  static const _keyBestScoreMedium = 'bestScoreMedium';
  static const _keyBestScoreHard = 'bestScoreHard';
  static const _keyBestScoreEndless = 'bestScoreEndless';
  static const _keyBestCombo = 'bestCombo';
  static const _keyTotalBombsHit = 'totalBombsHit';

  SharedPreferences? _prefs;

  Future<void> init() async {
    _prefs = await SharedPreferences.getInstance();
  }

  int get totalFruitsCut => _prefs?.getInt(_keyTotalFruitsCut) ?? 0;
  int get totalGamesPlayed => _prefs?.getInt(_keyTotalGamesPlayed) ?? 0;
  int get bestCombo => _prefs?.getInt(_keyBestCombo) ?? 0;
  int get totalBombsHit => _prefs?.getInt(_keyTotalBombsHit) ?? 0;

  int bestScoreForMode(int mode) {
    switch (mode) {
      case 0:
        return _prefs?.getInt(_keyBestScoreEasy) ?? 0;
      case 1:
        return _prefs?.getInt(_keyBestScoreMedium) ?? 0;
      case 2:
        return _prefs?.getInt(_keyBestScoreHard) ?? 0;
      case 3:
        return _prefs?.getInt(_keyBestScoreEndless) ?? 0;
      default:
        return 0;
    }
  }

  Future<void> incrementGamesPlayed() async {
    await _prefs?.setInt(_keyTotalGamesPlayed, totalGamesPlayed + 1);
  }

  Future<void> addFruitsCut(int count) async {
    await _prefs?.setInt(_keyTotalFruitsCut, totalFruitsCut + count);
  }

  Future<void> addBombHit() async {
    await _prefs?.setInt(_keyTotalBombsHit, totalBombsHit + 1);
  }

  Future<bool> updateBestScore(int mode, int score) async {
    final current = bestScoreForMode(mode);
    if (score > current) {
      String key;
      switch (mode) {
        case 0:
          key = _keyBestScoreEasy;
          break;
        case 1:
          key = _keyBestScoreMedium;
          break;
        case 2:
          key = _keyBestScoreHard;
          break;
        case 3:
          key = _keyBestScoreEndless;
          break;
        default:
          return false;
      }
      await _prefs?.setInt(key, score);
      return true;
    }
    return false;
  }

  Future<bool> updateBestCombo(int combo) async {
    if (combo > bestCombo) {
      await _prefs?.setInt(_keyBestCombo, combo);
      return true;
    }
    return false;
  }
}
