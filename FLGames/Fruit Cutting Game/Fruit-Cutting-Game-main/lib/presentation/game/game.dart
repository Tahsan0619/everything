/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'dart:math';
import 'dart:ui';

import 'package:flame/components.dart';
import 'package:flame/events.dart';
import 'package:flame/extensions.dart';
import 'package:flame/particles.dart';
import 'package:flame/text.dart';
import 'package:flame_audio/flame_audio.dart';
import 'package:flutter/painting.dart' show TextPainter, TextSpan;
import 'package:fruit_cutting_game/common/widgets/button/back_button.dart';
import 'package:fruit_cutting_game/common/widgets/button/pause_button.dart';
import 'package:fruit_cutting_game/core/configs/assets/app_images.dart';
import 'package:fruit_cutting_game/core/configs/assets/app_sfx.dart';
import 'package:fruit_cutting_game/core/configs/theme/app_colors.dart';
import 'package:fruit_cutting_game/data/models/fruit_model.dart';
import 'package:fruit_cutting_game/presentation/game/widgets/fruit_component.dart';
import 'package:fruit_cutting_game/core/configs/constants/app_configs.dart';
import 'package:fruit_cutting_game/core/configs/constants/app_router.dart';
import 'package:fruit_cutting_game/main_router_game.dart';
import 'package:fruit_cutting_game/presentation/game/widgets/fruit_slice_component.dart';
import 'package:fruit_cutting_game/presentation/game/widgets/slice_component.dart';

/// The main game page where the game play happens.
class GamePage extends Component with DragCallbacks, HasGameReference<MainRouterGame> {
  final Random random = Random();
  late List<double> fruitsTime;

  // Timing
  late double time;
  late double countDown;
  double finishCountDown = 2.0;
  double _gameElapsed = 0;

  // Game state
  late int level;
  late int mistakeCount;
  late int score;
  bool _countdownFinished = false;

  // Combo system
  int _comboCount = 0;
  double _comboTimer = 0;
  int _comboMultiplier = 1;
  int _maxCombo = 0;

  // Stats tracking
  int _fruitsCut = 0;
  int _totalSpawned = 0;

  // Power-ups
  bool _freezeActive = false;
  double _freezeTimer = 0;
  int _shieldCount = 0; // extra miss forgiveness

  // Endless mode
  double _endlessInterval = 1.5;
  double _endlessSpawnTimer = 0;
  double _endlessBombChance = 0.10;
  int _endlessFruitsSpawned = 0;

  // Animated score
  double _displayScore = 0;

  // UI Components
  TextComponent? _countdownTextComponent;
  TextComponent? _scoreTextComponent;

  late SliceTrailComponent sliceTrail;
  final List<String> sliceSounds = [AppSfx.sfxChopping, AppSfx.sfxCut];

  @override
  void onMount() {
    super.onMount();

    fruitsTime = [];
    countDown = 5;
    mistakeCount = 0;
    score = 0;
    time = 0;
    _gameElapsed = 0;
    _countdownFinished = false;
    level = 1;
    _comboCount = 0;
    _comboTimer = 0;
    _comboMultiplier = 1;
    _maxCombo = 0;
    _fruitsCut = 0;
    _totalSpawned = 0;
    _freezeActive = false;
    _freezeTimer = 0;
    _shieldCount = 0;
    _displayScore = 0;
    _endlessInterval = 1.5;
    _endlessSpawnTimer = 0;
    _endlessBombChance = 0.10;
    _endlessFruitsSpawned = 0;

    if (game.mode != 3) {
      generateFruitTimings();
    }

    initializeTextComponents();

    sliceTrail = SliceTrailComponent();
    add(sliceTrail);

    game.statsManager.incrementGamesPlayed();
  }

  void initializeTextComponents() {
    final countdownTextPaint = TextPaint(
      style: const TextStyle(
        fontSize: 45,
        color: AppColors.white,
        fontFamily: 'Insan',
        letterSpacing: 2.0,
      ),
    );

    final scoreTextPaint = TextPaint(
      style: TextStyle(
        fontSize: game.isDesktop ? 32 : 25,
        color: AppColors.white,
        fontWeight: FontWeight.w100,
        fontFamily: 'Insan',
        letterSpacing: 2.0,
      ),
    );

    addAll([
      BackButtonCustom(
        onPressed: () {
          removeAll(children);
          game.router.pop();
        },
      ),
      PauseButtonCustom(),
      _countdownTextComponent = TextComponent(
        text: "- Level 1 -",
        size: Vector2.all(50),
        position: Vector2(game.size.x / 2, game.size.y / 2 - 10),
        anchor: Anchor.center,
        textRenderer: countdownTextPaint,
      ),
      _scoreTextComponent = TextComponent(
        text: 'Score: 0',
        position: Vector2(game.size.x - 15, 10),
        anchor: Anchor.topRight,
        textRenderer: scoreTextPaint,
      ),
    ]);
  }

  @override
  void render(Canvas canvas) {
    super.render(canvas);
    _renderHUD(canvas);
  }

  void _renderHUD(Canvas canvas) {
    final sz = game.size;

    // Life hearts (top right, below score)
    _renderHearts(canvas, sz);

    // Progress bar (top)
    if (game.mode != 3) {
      _renderProgressBar(canvas, sz);
    }

    // Mode badge (bottom right)
    _renderModeBadge(canvas, sz);

    // Combo display (top center)
    if (_comboCount >= 2) {
      _renderComboDisplay(canvas, sz);
    }

    // Freeze overlay
    if (_freezeActive) {
      _renderFreezeOverlay(canvas, sz);
    }

    // Shield indicator
    if (_shieldCount > 0) {
      _renderShieldIndicator(canvas, sz);
    }
  }

  void _renderHearts(Canvas canvas, Vector2 sz) {
    final heartSize = game.isDesktop ? 22.0 : 16.0;
    final startX = sz.x - 15;
    final startY = (_scoreTextComponent?.position.y ?? 10) + (game.isDesktop ? 40 : 32);

    for (int i = 0; i < 3; i++) {
      final x = startX - (i * (heartSize + 4)) - heartSize;
      final y = startY;
      final isAlive = i >= mistakeCount;

      final paint = Paint()
        ..color = isAlive ? AppColors.heartRed : AppColors.heartRed.withOpacity(0.2)
        ..style = isAlive ? PaintingStyle.fill : PaintingStyle.stroke
        ..strokeWidth = 1.5;

      // Draw heart shape
      final path = Path();
      final cx = x + heartSize / 2;
      final cy = y + heartSize / 2;
      final r = heartSize / 2;

      path.moveTo(cx, cy + r * 0.3);
      path.cubicTo(cx - r * 1.2, cy - r * 0.5, cx - r * 0.6, cy - r * 1.0, cx, cy - r * 0.3);
      path.cubicTo(cx + r * 0.6, cy - r * 1.0, cx + r * 1.2, cy - r * 0.5, cx, cy + r * 0.3);
      path.close();

      canvas.drawPath(path, paint);
    }
  }

  void _renderProgressBar(Canvas canvas, Vector2 sz) {
    if (!_countdownFinished) return;

    final barHeight = 4.0;
    final totalFruits = getFruitCount(level, game.mode);
    final spawned = totalFruits - fruitsTime.length;
    final progress = (spawned / totalFruits).clamp(0.0, 1.0);

    // Background
    canvas.drawRRect(
      RRect.fromLTRBR(0, 0, sz.x, barHeight, const Radius.circular(2)),
      Paint()..color = const Color(0x33FFFFFF),
    );

    // Fill
    canvas.drawRRect(
      RRect.fromLTRBR(0, 0, sz.x * progress, barHeight, const Radius.circular(2)),
      Paint()..color = AppColors.easyGreen,
    );
  }

  void _renderModeBadge(Canvas canvas, Vector2 sz) {
    final modeName = game.getModeName();
    Color badgeColor;
    switch (game.mode) {
      case 0:
        badgeColor = AppColors.easyGreen;
        break;
      case 1:
        badgeColor = AppColors.mediumYellow;
        break;
      case 2:
        badgeColor = AppColors.hardRed;
        break;
      case 3:
        badgeColor = AppColors.endlessOrange;
        break;
      default:
        badgeColor = AppColors.easyGreen;
    }

    final badgeW = 80.0;
    final badgeH = 24.0;
    final bx = sz.x - 15 - badgeW;
    final by = sz.y - 15 - badgeH;

    canvas.drawRRect(
      RRect.fromLTRBR(bx, by, bx + badgeW, by + badgeH, const Radius.circular(12)),
      Paint()..color = badgeColor.withOpacity(0.8),
    );

    // Level indicator for non-endless
    String label = game.mode == 3 ? modeName : '$modeName L$level';

    final tp = TextPainter(
      text: TextSpan(
        text: label,
        style: const TextStyle(color: AppColors.white, fontSize: 13, fontFamily: 'Insan'),
      ),
      textDirection: TextDirection.ltr,
    )..layout();
    tp.paint(canvas, Offset(bx + (badgeW - tp.width) / 2, by + (badgeH - tp.height) / 2));
  }

  void _renderComboDisplay(Canvas canvas, Vector2 sz) {
    Color comboColor;
    if (_comboMultiplier >= 8) {
      comboColor = AppColors.comboMagenta;
    } else if (_comboMultiplier >= 5) {
      comboColor = AppColors.comboRed;
    } else if (_comboMultiplier >= 3) {
      comboColor = AppColors.comboOrange;
    } else if (_comboMultiplier >= 2) {
      comboColor = AppColors.comboYellow;
    } else {
      comboColor = AppColors.white;
    }

    final text = '${_comboCount}x COMBO!';
    final tp = TextPainter(
      text: TextSpan(
        text: text,
        style: TextStyle(
          color: comboColor,
          fontSize: game.isDesktop ? 28 : 20,
          fontFamily: 'Marshmallow',
          letterSpacing: 2,
        ),
      ),
      textDirection: TextDirection.ltr,
    )..layout();

    tp.paint(canvas, Offset((sz.x - tp.width) / 2, game.isDesktop ? 50 : 40));

    // Combo timer arc
    if (_comboTimer > 0) {
      final arcRect = Rect.fromCircle(
        center: Offset(sz.x / 2, (game.isDesktop ? 50 : 40) + tp.height + 10),
        radius: 8,
      );
      canvas.drawArc(
        arcRect,
        -pi / 2,
        2 * pi * (_comboTimer / 2.0),
        false,
        Paint()
          ..color = comboColor
          ..style = PaintingStyle.stroke
          ..strokeWidth = 2.5,
      );
    }

    // Multiplier badge
    if (_comboMultiplier > 1) {
      final multText = 'x${_comboMultiplier}';
      final mtp = TextPainter(
        text: TextSpan(
          text: multText,
          style: TextStyle(
            color: comboColor,
            fontSize: game.isDesktop ? 18 : 14,
            fontFamily: 'Insan',
            fontWeight: FontWeight.bold,
          ),
        ),
        textDirection: TextDirection.ltr,
      )..layout();
      mtp.paint(canvas, Offset((sz.x + tp.width) / 2 + 8, game.isDesktop ? 54 : 44));
    }
  }

  void _renderFreezeOverlay(Canvas canvas, Vector2 sz) {
    canvas.drawRect(
      Rect.fromLTWH(0, 0, sz.x, sz.y),
      Paint()..color = const Color(0x1100BFFF),
    );
  }

  void _renderShieldIndicator(Canvas canvas, Vector2 sz) {
    final tp = TextPainter(
      text: TextSpan(
        text: '🛡 $_shieldCount',
        style: TextStyle(
          fontSize: game.isDesktop ? 20 : 16,
          color: AppColors.shieldGreen,
        ),
      ),
      textDirection: TextDirection.ltr,
    )..layout();
    tp.paint(canvas, Offset(15, sz.y - 45));
  }

  @override
  void update(double dt) {
    super.update(dt);

    // Combo timer countdown
    if (_comboTimer > 0) {
      _comboTimer -= dt;
      if (_comboTimer <= 0) {
        _comboCount = 0;
        _comboMultiplier = 1;
      }
    }

    // Freeze timer
    if (_freezeActive) {
      _freezeTimer -= dt;
      if (_freezeTimer <= 0) {
        _freezeActive = false;
        _setFruitSpeed(1.0);
      }
    }

    // Animated score display
    if (_displayScore < score) {
      _displayScore += (score - _displayScore) * dt * 8;
      if ((_displayScore - score).abs() < 1) _displayScore = score.toDouble();
      _scoreTextComponent?.text = 'Score: ${_displayScore.toInt()}';
    }

    if (game.mode == 3) {
      _updateEndlessMode(dt);
    } else {
      _updateLevelMode(dt);
    }

    _gameElapsed += dt;
  }

  void _updateLevelMode(double dt) {
    if (!_countdownFinished) {
      countDown -= dt;

      if (countDown < 2) {
        _countdownTextComponent?.text = (countDown.toInt() + 1).toString();
      }

      if (countDown < 0) {
        _countdownFinished = true;
      }
    } else if (fruitsTime.isEmpty && !hasFruits()) {
      if (_countdownTextComponent != null && !_countdownTextComponent!.isMounted) {
        _countdownTextComponent?.addToParent(this);
      }

      if (level == 3) {
        _countdownTextComponent?.text = (finishCountDown.toInt() + 1).toString();
      } else {
        _countdownTextComponent?.text = "- Level ${level + 1} -";
      }

      if (finishCountDown <= 0) {
        gameWin();
      }

      finishCountDown -= dt;
      if (finishCountDown < 0) finishCountDown = 0;
    } else {
      _countdownTextComponent?.removeFromParent();
      time += dt;

      fruitsTime.where((element) => element < time).toList().forEach((element) {
        spawnFruit();
        fruitsTime.remove(element);
      });
    }
  }

  void _updateEndlessMode(double dt) {
    if (!_countdownFinished) {
      countDown -= dt;
      if (countDown < 2) {
        _countdownTextComponent?.text = (countDown.toInt() + 1).toString();
      }
      if (countDown < 0) {
        _countdownFinished = true;
        _countdownTextComponent?.removeFromParent();
      }
    } else {
      _endlessSpawnTimer += dt;
      if (_endlessSpawnTimer >= _endlessInterval) {
        _endlessSpawnTimer = 0;
        spawnFruit();
      }
    }
  }

  void spawnFruit() {
    _totalSpawned++;
    final gameSize = game.size;
    double posX = random.nextInt(gameSize.x.toInt()).toDouble();
    Vector2 fruitPosition = Vector2(posX, gameSize.y);
    Vector2 velocity = Vector2(0, game.maxVerticalVelocity);

    FruitModel selectedFruit = _selectFruit();

    // Power-up chance (level 2+ only, non-bomb fruits)
    if (!selectedFruit.isBomb && (game.mode == 3 ? _endlessFruitsSpawned > 10 : level >= 2)) {
      selectedFruit = _tryMakePowerUp(selectedFruit);
    }

    final fruitSize = AppConfig.shapeSize * selectedFruit.sizeMultiplier;

    add(
      FruitComponent(
        this,
        fruitPosition,
        acceleration: AppConfig.acceleration,
        fruit: selectedFruit,
        size: fruitSize,
        image: game.images.fromCache(selectedFruit.image),
        pageSize: gameSize,
        velocity: velocity,
        isFrozen: _freezeActive,
      ),
    );
  }

  FruitModel _selectFruit() {
    if (game.mode == 3) {
      return _selectEndlessFruit();
    }

    // Weighted selection for level modes
    double bombChance = _getBombChance();
    if (random.nextDouble() < bombChance) {
      return game.bombFruits[random.nextInt(game.bombFruits.length)];
    }

    // Weighted fruit selection
    final edibles = game.editableFruits;
    final weights = _getFruitWeights();
    double totalWeight = weights.fold(0.0, (a, b) => a + b);
    double roll = random.nextDouble() * totalWeight;

    for (int i = 0; i < edibles.length; i++) {
      roll -= weights[i];
      if (roll <= 0) return edibles[i];
    }
    return edibles.last;
  }

  FruitModel _selectEndlessFruit() {
    _endlessFruitsSpawned++;

    // Increase bomb chance over time: 10% → 30%
    _endlessBombChance = (0.10 + (_endlessFruitsSpawned / 500) * 0.20).clamp(0.10, 0.30);

    // Decrease spawn interval over time
    if (_endlessFruitsSpawned % 10 == 0) {
      _endlessInterval = (_endlessInterval - 0.02).clamp(0.3, 1.5);
    }

    if (random.nextDouble() < _endlessBombChance) {
      return game.bombFruits[random.nextInt(game.bombFruits.length)];
    }

    final edibles = game.editableFruits;
    return edibles[random.nextInt(edibles.length)];
  }

  double _getBombChance() {
    // Base bomb chance + 5% per 10 spawned fruits
    double base = 0.10 + (game.mode * 0.03);
    double dynamic = (_totalSpawned / 10) * 0.05;
    return (base + dynamic).clamp(0.05, 0.35);
  }

  List<double> _getFruitWeights() {
    // [apple, banana, kiwi, orange, peach, pineapple, watermelon, cherry]
    if (level == 1) {
      return [3.0, 3.0, 1.5, 3.0, 3.0, 1.0, 0.5, 1.0];
    } else if (level == 2) {
      return [2.5, 2.5, 2.0, 2.5, 2.5, 1.5, 1.0, 1.5];
    } else {
      return [2.0, 2.0, 2.5, 2.0, 2.0, 2.0, 1.5, 2.0];
    }
  }

  FruitModel _tryMakePowerUp(FruitModel fruit) {
    if (fruit.image == AppImages.watermelon && random.nextDouble() < 0.15) {
      return fruit.copyWith(isPowerUp: true, powerUpType: PowerUpType.freeze);
    }
    if (fruit.image == AppImages.pineapple && random.nextDouble() < 0.10) {
      return fruit.copyWith(isPowerUp: true, powerUpType: PowerUpType.scoreBurst);
    }
    if (fruit.image == AppImages.cherry && random.nextDouble() < 0.10) {
      return fruit.copyWith(isPowerUp: true, powerUpType: PowerUpType.shield);
    }
    return fruit;
  }

  @override
  bool containsLocalPoint(Vector2 point) => true;

  @override
  void onDragUpdate(DragUpdateEvent event) {
    super.onDragUpdate(event);
    sliceTrail.addPoint(event.canvasStartPosition);

    componentsAtPoint(event.canvasStartPosition).forEach((element) {
      if (element is FruitComponent) {
        if (element.canDragOnShape) {
          game.isDesktop ? onFruitSliced(sliceTrail) : null;
          element.touchAtPoint(event.canvasStartPosition);
          game.isDesktop ? game.add(FruitSliceComponent(event.canvasStartPosition, element.fruit.image)) : null;
          game.isDesktop ? playRandomSliceSound() : null;
        }
      }
    });
  }

  @override
  void onDragEnd(DragEndEvent event) {
    super.onDragEnd(event);
    sliceTrail.clear();
  }

  @override
  void onGameResize(Vector2 size) {
    super.onGameResize(size);
    _countdownTextComponent?.position = game.size / 2;
    _scoreTextComponent?.position = Vector2(game.size.x - 15, 10);
  }

  bool hasFruits() {
    return children.any((component) => component is FruitComponent);
  }

  void gameOver() {
    FlameAudio.bgm.stop();
    _saveGameStats();
    game.saveScore(score);
    game.router.pushNamed(AppRouter.gameOver);
  }

  void gameWin() {
    if (level < 3) {
      level++;
      resetLevel();
    } else {
      FlameAudio.bgm.stop();
      _saveGameStats();
      game.saveScore(score);
      game.router.pushNamed(AppRouter.gameVictory);
    }
  }

  void _saveGameStats() {
    game.lastComboMax = _maxCombo;
    game.lastFruitsCut = _fruitsCut;
    game.lastTotalSpawned = _totalSpawned;
    game.lastGameTime = _gameElapsed;

    game.statsManager.addFruitsCut(_fruitsCut);
    game.statsManager.updateBestCombo(_maxCombo);
    game.statsManager.updateBestScore(game.mode, score).then((isNew) {
      game.lastIsNewBest = isNew;
    });
  }

  void resetLevel() {
    fruitsTime.clear();
    time = 0;
    countDown = 3;
    finishCountDown = 2.0;
    _countdownFinished = false;
    generateFruitTimings();
  }

  /// Called when a fruit is cut. Handles combo, scoring, power-ups.
  void addScore(FruitModel fruit, Vector2 position) {
    _fruitsCut++;

    // Update combo
    _comboCount++;
    _comboTimer = 2.0;
    _updateComboMultiplier();

    if (_comboCount > _maxCombo) _maxCombo = _comboCount;

    // Calculate points
    int points = fruit.basePoints * _comboMultiplier;
    score += points;

    // Floating score text
    _showFloatingScore(points, position);

    // Handle power-up activation
    if (fruit.isPowerUp) {
      _activatePowerUp(fruit, position);
    }

    _scoreTextComponent?.text = 'Score: $score';
  }

  void _updateComboMultiplier() {
    if (_comboCount >= 20) {
      _comboMultiplier = 8;
    } else if (_comboCount >= 15) {
      _comboMultiplier = 5;
    } else if (_comboCount >= 10) {
      _comboMultiplier = 3;
    } else if (_comboCount >= 5) {
      _comboMultiplier = 2;
    } else {
      _comboMultiplier = 1;
    }
  }

  void _showFloatingScore(int points, Vector2 pos) {
    Color textColor;
    if (_comboMultiplier >= 8) {
      textColor = AppColors.comboMagenta;
    } else if (_comboMultiplier >= 5) {
      textColor = AppColors.comboRed;
    } else if (_comboMultiplier >= 3) {
      textColor = AppColors.comboOrange;
    } else if (_comboMultiplier >= 2) {
      textColor = AppColors.comboYellow;
    } else {
      textColor = AppColors.white;
    }

    final floatingText = TextComponent(
      text: '+$points',
      position: pos.clone(),
      anchor: Anchor.center,
      textRenderer: TextPaint(
        style: TextStyle(
          fontSize: 18 + (_comboMultiplier * 2).toDouble(),
          color: textColor,
          fontFamily: 'Insan',
          fontWeight: FontWeight.bold,
        ),
      ),
    );

    add(floatingText);

    // Remove after 0.6s with upward drift
    Future.delayed(const Duration(milliseconds: 600), () {
      floatingText.removeFromParent();
    });
  }

  void _activatePowerUp(FruitModel fruit, Vector2 position) {
    switch (fruit.powerUpType) {
      case PowerUpType.freeze:
        _freezeActive = true;
        _freezeTimer = 3.0;
        _setFruitSpeed(0.3);
        break;
      case PowerUpType.scoreBurst:
        score += 10;
        _showFloatingScore(10, position + Vector2(0, -30));
        // Spawn gold particles
        game.add(ParticleSystemComponent(
          position: position,
          particle: Particle.generate(
            count: 20,
            lifespan: 0.6,
            generator: (i) {
              final r = Random();
              return AcceleratedParticle(
                acceleration: Vector2(0, 50),
                speed: Vector2((r.nextDouble() - 0.5) * 100, (r.nextDouble() - 0.5) * 100),
                child: CircleParticle(
                  radius: 2 + r.nextDouble() * 3,
                  paint: Paint()..color = AppColors.comboYellow.withOpacity(0.8),
                ),
              );
            },
          ),
        ));
        break;
      case PowerUpType.shield:
        _shieldCount++;
        break;
      case PowerUpType.none:
        break;
    }
  }

  void _setFruitSpeed(double multiplier) {
    for (final child in children) {
      if (child is FruitComponent) {
        child.speedMultiplier = multiplier;
      }
    }
  }

  void addMistake() {
    if (_shieldCount > 0) {
      _shieldCount--;
      return;
    }

    mistakeCount++;
    if (mistakeCount >= 3) {
      gameOver();
    }
  }

  void onBombHit() {
    game.statsManager.addBombHit();
    gameOver();
  }

  void onFruitSliced(SliceTrailComponent sliceTrailComponent) {
    sliceTrailComponent.changeColor();
  }

  void playRandomSliceSound() {
    String selectedSound = sliceSounds[random.nextInt(sliceSounds.length)];
    FlameAudio.play(selectedSound, volume: 0.5);
  }

  void generateFruitTimings() {
    fruitsTime.clear();
    double initTime = 0;

    int fruitCount = getFruitCount(level, game.mode);
    double minInterval = getMinInterval(level, game.mode);

    for (int i = 0; i < fruitCount; i++) {
      if (i != 0) initTime = fruitsTime.last;

      double milliSecondTime = random.nextInt(100) / 100;
      double componentTime = random.nextInt(1) * minInterval + milliSecondTime + initTime;

      fruitsTime.add(componentTime);
    }
  }

  int getFruitCount(int level, int mode) {
    const List<List<int>> fruitCounts = [
      [15, 20, 30],
      [20, 30, 40],
      [30, 40, 60],
    ];
    if (mode >= 3) return 999; // Endless: unused
    return fruitCounts[level - 1][mode];
  }

  double getMinInterval(int level, int mode) {
    const List<List<double>> minIntervals = [
      [1.5, 1.5, 1.2],
      [1.2, 1.0, 0.8],
      [0.8, 0.6, 0.5],
    ];
    if (mode >= 3) return 1.5; // Endless: handled separately
    return minIntervals[level - 1][mode];
  }
}
