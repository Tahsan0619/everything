import 'dart:async';
import 'dart:convert';

import 'package:flutter/material.dart';
import 'package:tetris/gamer/block.dart';
import 'package:tetris/main.dart';
import 'package:tetris/material/audios.dart';
import 'package:shared_preferences/shared_preferences.dart';

///the height of game pad
const gamePadMatrixH = 20;

///the width of game pad
const gamePadMatrixW = 10;

/// Game modes
enum GameMode { marathon, sprint, ultra }

///state of [GameControl]
enum GameStates {
  ///Ready to start a new game
  none,

  ///Game is paused, blocks stop falling
  paused,

  ///Game is running, blocks are falling
  ///Keys are interactive
  running,

  ///Game is resetting
  ///After reset completes, [GameController] state transitions to [none]
  reset,

  ///Falling block has reached the bottom, currently fixing block into the game matrix
  ///After fixing completes, the next block will immediately start falling
  mixing,

  ///Currently clearing lines
  ///After clearing completes, the next block will immediately start falling
  clear,

  ///Block drops quickly to the bottom
  drop,
}

/// Clear type for display overlay
enum ClearType { none, single, double_, triple, tetris, tSpin, tSpinSingle, tSpinDouble, tSpinTriple }

class Game extends StatefulWidget {
  final Widget child;

  const Game({super.key, required this.child});

  @override
  State<StatefulWidget> createState() {
    return GameControl();
  }

  static GameControl of(BuildContext context) {
    final state = context.findAncestorStateOfType<GameControl>();
    assert(state != null, "must wrap this context with [Game]");
    return state!;
  }
}

///duration for show a line when reset
const restLineDuration = Duration(milliseconds: 50);

const levelMax = 6;

const levelMin = 1;

const speed = [
  Duration(milliseconds: 800),
  Duration(milliseconds: 650),
  Duration(milliseconds: 500),
  Duration(milliseconds: 370),
  Duration(milliseconds: 250),
  Duration(milliseconds: 160),
];

/// Persistent game statistics
class GameStats {
  int bestScoreMarathon;
  int bestSprintTimeMs;
  int bestScoreUltra;
  int totalLinesCleared;
  int totalTetris;
  int totalTSpins;
  int bestCombo;
  int totalGamesPlayed;
  int totalPiecesPlaced;

  GameStats({
    this.bestScoreMarathon = 0,
    this.bestSprintTimeMs = 0,
    this.bestScoreUltra = 0,
    this.totalLinesCleared = 0,
    this.totalTetris = 0,
    this.totalTSpins = 0,
    this.bestCombo = 0,
    this.totalGamesPlayed = 0,
    this.totalPiecesPlaced = 0,
  });

  Map<String, dynamic> toJson() => {
        'bestScoreMarathon': bestScoreMarathon,
        'bestSprintTimeMs': bestSprintTimeMs,
        'bestScoreUltra': bestScoreUltra,
        'totalLinesCleared': totalLinesCleared,
        'totalTetris': totalTetris,
        'totalTSpins': totalTSpins,
        'bestCombo': bestCombo,
        'totalGamesPlayed': totalGamesPlayed,
        'totalPiecesPlaced': totalPiecesPlaced,
      };

  factory GameStats.fromJson(Map<String, dynamic> json) => GameStats(
        bestScoreMarathon: json['bestScoreMarathon'] ?? 0,
        bestSprintTimeMs: json['bestSprintTimeMs'] ?? 0,
        bestScoreUltra: json['bestScoreUltra'] ?? 0,
        totalLinesCleared: json['totalLinesCleared'] ?? 0,
        totalTetris: json['totalTetris'] ?? 0,
        totalTSpins: json['totalTSpins'] ?? 0,
        bestCombo: json['bestCombo'] ?? 0,
        totalGamesPlayed: json['totalGamesPlayed'] ?? 0,
        totalPiecesPlaced: json['totalPiecesPlaced'] ?? 0,
      );

  static Future<GameStats> load() async {
    try {
      final prefs = await SharedPreferences.getInstance();
      final str = prefs.getString('tetris_stats');
      if (str != null) {
        return GameStats.fromJson(jsonDecode(str));
      }
    } catch (_) {}
    return GameStats();
  }

  Future<void> save() async {
    try {
      final prefs = await SharedPreferences.getInstance();
      await prefs.setString('tetris_stats', jsonEncode(toJson()));
    } catch (_) {}
  }
}

class GameControl extends State<Game> with RouteAware {
  GameControl() {
    //inflate game pad data
    for (int i = 0; i < gamePadMatrixH; i++) {
      _data.add(List.filled(gamePadMatrixW, 0));
      _mask.add(List.filled(gamePadMatrixW, 0));
    }
    _loadStats();
  }

  @override
  void didChangeDependencies() {
    super.didChangeDependencies();
    routeObserver.subscribe(this, ModalRoute.of(context)!);
  }

  @override
  void dispose() {
    routeObserver.unsubscribe(this);
    _ultraTimer?.cancel();
    super.dispose();
  }

  @override
  void didPushNext() {
    //pause when screen is at background
    pause();
  }

  ///the gamer data
  final List<List<int>> _data = [];

  ///Mixed with [_data] in the [build] method to form a new matrix
  final List<List<int>> _mask = [];

  ///from 1-6
  int _level = 1;

  int _points = 0;

  int _cleared = 0;

  Block? _current;

  Block _next = Block.getRandom();

  /// Hold piece
  Block? _hold;
  bool _canHold = true;

  /// Combo tracking
  int _comboCount = -1; // -1 means no active combo

  /// Clear type display
  ClearType _lastClearType = ClearType.none;

  /// Back-to-back: last clear was "difficult" (Tetris or T-Spin)
  bool _lastClearWasDifficult = false;

  /// Game mode
  GameMode _gameMode = GameMode.marathon;

  /// Sprint: lines remaining to clear
  int _sprintLinesLeft = 40;

  /// Ultra: seconds remaining
  int _ultraSecondsLeft = 120;
  Timer? _ultraTimer;

  /// Game elapsed time in seconds (for sprint timing)
  int _elapsedSeconds = 0;
  Timer? _elapsedTimer;

  /// Whether the game just ended (for Sprint/Ultra completion display)
  bool _gameCompleted = false;

  /// Stats
  GameStats _stats = GameStats();
  bool _isNewBest = false;

  /// Whether to show stats overlay
  bool _showStats = false;

  GameStates _states = GameStates.none;

  // Getters for UI
  Block? get hold => _hold;
  int get comboCount => _comboCount;
  ClearType get lastClearType => _lastClearType;
  GameMode get gameMode => _gameMode;
  int get sprintLinesLeft => _sprintLinesLeft;
  int get ultraSecondsLeft => _ultraSecondsLeft;
  int get elapsedSeconds => _elapsedSeconds;
  bool get gameCompleted => _gameCompleted;
  GameStats get stats => _stats;
  bool get isNewBest => _isNewBest;
  bool get showStats => _showStats;

  void _loadStats() async {
    _stats = await GameStats.load();
  }

  Block _getNext() {
    final next = _next;
    _next = Block.getRandom();
    _canHold = true; // reset hold ability for new piece
    return next;
  }

  SoundState get _sound => Sound.of(context);

  /// Hold current piece
  void holdPiece() {
    if (_states != GameStates.running || !_canHold || _current == null) return;

    _canHold = false;
    if (_hold == null) {
      _hold = Block.fromType(_current!.type);
      _current = _getNext();
    } else {
      final oldHold = _hold!;
      _hold = Block.fromType(_current!.type);
      _current = Block.fromType(oldHold.type);
    }
    _sound.move();
    setState(() {});
  }

  /// Toggle stats overlay
  void toggleStats() {
    if (_states == GameStates.none || _states == GameStates.paused) {
      _showStats = !_showStats;
      setState(() {});
    }
  }

  /// Cycle game mode
  void cycleMode() {
    if (_states == GameStates.none) {
      final modes = GameMode.values;
      final idx = (modes.indexOf(_gameMode) + 1) % modes.length;
      _gameMode = modes[idx];
      setState(() {});
    }
  }

  void rotate() {
    if (_states == GameStates.running && _current != null) {
      // Try wall kick rotation first
      final kicked = _current!.rotateWithKick(_data);
      if (kicked != null) {
        _current = kicked;
        _sound.rotate();
      }
    }
    setState(() {});
  }

  void right() {
    if (_states == GameStates.none && _level < levelMax) {
      _level++;
    } else if (_states == GameStates.running) {
      final next = _current?.right();
      if (next != null && next.isValidInMatrix(_data)) {
        _current = next;
        _sound.move();
      }
    }
    setState(() {});
  }

  void left() {
    if (_states == GameStates.none && _level > levelMin) {
      _level--;
    } else if (_states == GameStates.running) {
      final next = _current?.left();
      if (next != null && next.isValidInMatrix(_data)) {
        _current = next;
        _sound.move();
      }
    }
    setState(() {});
  }

  void drop() async {
    if (_states == GameStates.running) {
      for (int i = 0; i < gamePadMatrixH; i++) {
        final fall = _current?.fall(step: i + 1);
        if (fall != null && !fall.isValidInMatrix(_data)) {
          _current = _current?.fall(step: i);
          _states = GameStates.drop;
          setState(() {});
          await Future.delayed(const Duration(milliseconds: 100));
          _mixCurrentIntoData(mixSound: _sound.fall);
          break;
        }
      }
      setState(() {});
    } else if (_states == GameStates.paused || _states == GameStates.none) {
      _startGame();
    }
  }

  void down({bool enableSounds = true}) {
    if (_states == GameStates.running) {
      final next = _current?.fall();
      if (next != null && next.isValidInMatrix(_data)) {
        _current = next;
        if (enableSounds) {
          _sound.move();
        }
      } else {
        _mixCurrentIntoData();
      }
    }
    setState(() {});
  }

  Timer? _autoFallTimer;

  /// Calculate score for cleared lines with bonuses
  int _calculateScore(int lineCount, bool isTSpin) {
    int base;
    ClearType clearType;

    if (isTSpin) {
      switch (lineCount) {
        case 0:
          base = 4;
          clearType = ClearType.tSpin;
          break;
        case 1:
          base = 8;
          clearType = ClearType.tSpinSingle;
          break;
        case 2:
          base = 12;
          clearType = ClearType.tSpinDouble;
          break;
        case 3:
          base = 16;
          clearType = ClearType.tSpinTriple;
          break;
        default:
          base = lineCount * 5;
          clearType = ClearType.single;
      }
    } else {
      switch (lineCount) {
        case 1:
          base = 1;
          clearType = ClearType.single;
          break;
        case 2:
          base = 3;
          clearType = ClearType.double_;
          break;
        case 3:
          base = 5;
          clearType = ClearType.triple;
          break;
        case 4:
          base = 8;
          clearType = ClearType.tetris;
          _stats.totalTetris++;
          break;
        default:
          base = lineCount;
          clearType = ClearType.single;
      }
    }

    _lastClearType = clearType;

    int score = base * _level * 5;

    // Back-to-back bonus
    bool isDifficult = lineCount >= 4 || isTSpin;
    if (isDifficult && _lastClearWasDifficult) {
      score = (score * 1.5).round();
    }
    _lastClearWasDifficult = isDifficult;

    // Combo bonus
    if (lineCount > 0) {
      _comboCount++;
      if (_comboCount > 0) {
        score += _comboCount * _level * 2;
      }
      if (_comboCount > _stats.bestCombo) {
        _stats.bestCombo = _comboCount;
      }
      if (_comboCount >= 3) {
        _sound.explosion();
      }
    } else {
      _comboCount = -1;
    }

    return score;
  }

  ///mix current into [_data]
  Future<void> _mixCurrentIntoData({VoidCallback? mixSound}) async {
    if (_current == null) {
      return;
    }
    //cancel the auto falling task
    _autoFall(false);

    // T-Spin detection before merging
    final isTSpin = _current!.isTSpin(_data);
    if (isTSpin) {
      _stats.totalTSpins++;
    }

    _forTable((i, j) => _data[i][j] = _current?.get(j, i) ?? _data[i][j]);

    // Track pieces placed
    _stats.totalPiecesPlaced++;

    //Clear lines
    final clearLines = [];
    for (int i = 0; i < gamePadMatrixH; i++) {
      if (_data[i].every((d) => d == 1)) {
        clearLines.add(i);
      }
    }

    if (clearLines.isNotEmpty) {
      setState(() => _states = GameStates.clear);

      _sound.clear();

      ///Line clear animation effect
      for (int count = 0; count < 5; count++) {
        for (var line in clearLines) {
          _mask[line].fillRange(0, gamePadMatrixW, count % 2 == 0 ? -1 : 1);
        }
        setState(() {});
        await Future.delayed(const Duration(milliseconds: 100));
      }
      for (var line in clearLines) {
        _mask[line].fillRange(0, gamePadMatrixW, 0);
      }

      //Remove all cleared lines
      for (var line in clearLines) {
        _data.setRange(1, line + 1, _data);
        _data[0] = List.filled(gamePadMatrixW, 0);
      }
      debugPrint("clear lines : $clearLines");

      _cleared += clearLines.length;
      _stats.totalLinesCleared += clearLines.length;

      _points += _calculateScore(clearLines.length, isTSpin);

      // Clear the display after a moment
      Future.delayed(const Duration(seconds: 1), () {
        if (mounted) {
          setState(() {
            _lastClearType = ClearType.none;
          });
        }
      });

      //up level possible when cleared (Marathon only)
      if (_gameMode == GameMode.marathon) {
        int level = (_cleared ~/ 50) + levelMin;
        _level = level <= levelMax && level > _level ? level : _level;
      }

      // Sprint mode: check if done
      if (_gameMode == GameMode.sprint) {
        _sprintLinesLeft -= clearLines.length;
        if (_sprintLinesLeft <= 0) {
          _sprintLinesLeft = 0;
          _completeGame();
          return;
        }
      }
    } else {
      // No lines cleared
      _comboCount = -1;
      _lastClearType = ClearType.none;

      // T-Spin with no lines still gets points
      if (isTSpin) {
        _points += _calculateScore(0, true);
      }

      _states = GameStates.mixing;
      mixSound?.call();
      _forTable((i, j) => _mask[i][j] = _current?.get(j, i) ?? _mask[i][j]);
      setState(() {});
      await Future.delayed(const Duration(milliseconds: 200));
      _forTable((i, j) => _mask[i][j] = 0);
      setState(() {});
    }

    //_current has been merged into _data, no longer needed
    _current = null;

    //Check if game is over (first row has element equal to 1)
    if (_data[0].contains(1)) {
      _endGame();
      return;
    } else {
      //Game is not over, start next block falling
      _startGame();
    }
  }

  void _completeGame() {
    _autoFall(false);
    _elapsedTimer?.cancel();
    _ultraTimer?.cancel();
    _gameCompleted = true;
    _checkNewBest();
    _stats.save();
    setState(() {
      _states = GameStates.none;
    });
  }

  void _endGame() {
    _elapsedTimer?.cancel();
    _ultraTimer?.cancel();
    _checkNewBest();
    _stats.totalGamesPlayed++;
    _stats.save();
    reset();
  }

  void _checkNewBest() {
    _isNewBest = false;
    switch (_gameMode) {
      case GameMode.marathon:
        if (_points > _stats.bestScoreMarathon) {
          _stats.bestScoreMarathon = _points;
          _isNewBest = true;
        }
        break;
      case GameMode.sprint:
        if (_sprintLinesLeft <= 0) {
          final ms = _elapsedSeconds * 1000;
          if (_stats.bestSprintTimeMs == 0 || ms < _stats.bestSprintTimeMs) {
            _stats.bestSprintTimeMs = ms;
            _isNewBest = true;
          }
        }
        break;
      case GameMode.ultra:
        if (_points > _stats.bestScoreUltra) {
          _stats.bestScoreUltra = _points;
          _isNewBest = true;
        }
        break;
    }
  }

  ///Traverse the table
  static void _forTable(dynamic Function(int row, int column) callback) {
    for (int i = 0; i < gamePadMatrixH; i++) {
      for (int j = 0; j < gamePadMatrixW; j++) {
        final b = callback(i, j);
        if (b is bool && b) {
          break;
        }
      }
    }
  }

  void _autoFall(bool enable) {
    if (!enable) {
      _autoFallTimer?.cancel();
      _autoFallTimer = null;
    } else if (enable) {
      _autoFallTimer?.cancel();
      _current = _current ?? _getNext();
      _autoFallTimer = Timer.periodic(speed[_level - 1], (t) {
        down(enableSounds: false);
      });
    }
  }

  void pause() {
    if (_states == GameStates.running) {
      _states = GameStates.paused;
      _elapsedTimer?.cancel();
      _ultraTimer?.cancel();
    }
    setState(() {});
  }

  void pauseOrResume() {
    if (_states == GameStates.running) {
      pause();
    } else if (_states == GameStates.paused || _states == GameStates.none) {
      _startGame();
    }
  }

  void reset() {
    if (_states == GameStates.none) {
      //Can start game
      _startGame();
      return;
    }
    if (_states == GameStates.reset) {
      return;
    }
    _sound.start();
    _states = GameStates.reset;
    _elapsedTimer?.cancel();
    _ultraTimer?.cancel();
    () async {
      int line = gamePadMatrixH;
      await Future.doWhile(() async {
        line--;
        for (int i = 0; i < gamePadMatrixW; i++) {
          _data[line][i] = 1;
        }
        setState(() {});
        await Future.delayed(restLineDuration);
        return line != 0;
      });
      _current = null;
      _getNext();
      _points = 0;
      _cleared = 0;
      _hold = null;
      _canHold = true;
      _comboCount = -1;
      _lastClearType = ClearType.none;
      _lastClearWasDifficult = false;
      _sprintLinesLeft = 40;
      _ultraSecondsLeft = 120;
      _elapsedSeconds = 0;
      _gameCompleted = false;
      _isNewBest = false;
      _showStats = false;
      await Future.doWhile(() async {
        for (int i = 0; i < gamePadMatrixW; i++) {
          _data[line][i] = 0;
        }
        setState(() {});
        line++;
        await Future.delayed(restLineDuration);
        return line != gamePadMatrixH;
      });
      setState(() {
        _states = GameStates.none;
      });
    }();
  }

  void _startGame() {
    if (_states == GameStates.running && _autoFallTimer?.isActive == false) {
      return;
    }
    _showStats = false;
    _gameCompleted = false;
    _states = GameStates.running;
    _autoFall(true);

    // Start elapsed timer if not running
    if (_elapsedTimer == null || !_elapsedTimer!.isActive) {
      if (_gameMode != GameMode.marathon || _elapsedSeconds == 0) {
        // Only reset timer on fresh start
      }
      _elapsedTimer?.cancel();
      _elapsedTimer = Timer.periodic(const Duration(seconds: 1), (t) {
        if (_states == GameStates.running) {
          _elapsedSeconds++;
          // Ultra countdown
          if (_gameMode == GameMode.ultra) {
            _ultraSecondsLeft = 120 - _elapsedSeconds;
            if (_ultraSecondsLeft <= 0) {
              _ultraSecondsLeft = 0;
              _completeGame();
              return;
            }
          }
          setState(() {});
        }
      });
    }

    // Increment games played on first start
    if (_current == null && _cleared == 0 && _points == 0) {
      _stats.totalGamesPlayed++;
    }

    setState(() {});
  }

  @override
  Widget build(BuildContext context) {
    List<List<int>> mixed = [];
    // Calculate ghost position
    Block? ghostBlock;
    if (_current != null && _states == GameStates.running) {
      ghostBlock = _current!.ghost(_data);
    }

    for (var i = 0; i < gamePadMatrixH; i++) {
      mixed.add(List.filled(gamePadMatrixW, 0));
      for (var j = 0; j < gamePadMatrixW; j++) {
        int value = _data[i][j];

        // Render ghost piece (value 3 = ghost)
        if (ghostBlock != null && ghostBlock.get(j, i) == 1) {
          if (value == 0) {
            value = 3; // ghost
          }
        }

        // Render current piece on top
        if (_current?.get(j, i) == 1) {
          value = 1;
        }

        if (_mask[i][j] == -1) {
          value = 0;
        } else if (_mask[i][j] == 1) {
          value = 2;
        }
        mixed[i][j] = value;
      }
    }
    debugPrint("game states : $_states");
    return GameState(
      mixed,
      _states,
      _level,
      _sound.mute,
      _points,
      _cleared,
      _next,
      hold: _hold,
      comboCount: _comboCount,
      lastClearType: _lastClearType,
      gameMode: _gameMode,
      sprintLinesLeft: _sprintLinesLeft,
      ultraSecondsLeft: _ultraSecondsLeft,
      elapsedSeconds: _elapsedSeconds,
      gameCompleted: _gameCompleted,
      stats: _stats,
      isNewBest: _isNewBest,
      showStats: _showStats,
      child: widget.child,
    );
  }

  void soundSwitch() {
    setState(() {
      _sound.mute = !_sound.mute;
    });
  }
}

class GameState extends InheritedWidget {
  const GameState(
    this.data,
    this.states,
    this.level,
    this.muted,
    this.points,
    this.cleared,
    this.next, {
    super.key,
    required super.child,
    this.hold,
    this.comboCount = -1,
    this.lastClearType = ClearType.none,
    this.gameMode = GameMode.marathon,
    this.sprintLinesLeft = 40,
    this.ultraSecondsLeft = 120,
    this.elapsedSeconds = 0,
    this.gameCompleted = false,
    this.stats,
    this.isNewBest = false,
    this.showStats = false,
  });

  /// Brick data: 0=empty, 1=normal, 2=highlight, 3=ghost
  final List<List<int>> data;

  final GameStates states;

  final int level;

  final bool muted;

  final int points;

  final int cleared;

  final Block next;

  final Block? hold;

  final int comboCount;

  final ClearType lastClearType;

  final GameMode gameMode;

  final int sprintLinesLeft;

  final int ultraSecondsLeft;

  final int elapsedSeconds;

  final bool gameCompleted;

  final GameStats? stats;

  final bool isNewBest;

  final bool showStats;

  static GameState of(BuildContext context) {
    return context.dependOnInheritedWidgetOfExactType<GameState>()!;
  }

  @override
  bool updateShouldNotify(GameState oldWidget) {
    return true;
  }
}
