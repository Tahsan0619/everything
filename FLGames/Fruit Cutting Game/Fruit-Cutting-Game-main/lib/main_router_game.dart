/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'dart:math';

import 'package:flame/components.dart';
import 'package:flame/events.dart';
import 'package:flame/game.dart';
import 'package:flame/parallax.dart';
import 'package:flame_audio/flame_audio.dart';

import 'package:fruit_cutting_game/core/configs/assets/app_images.dart';
import 'package:fruit_cutting_game/core/configs/assets/app_sfx.dart';
import 'package:fruit_cutting_game/core/configs/constants/app_configs.dart';
import 'package:fruit_cutting_game/core/configs/constants/app_router.dart';
import 'package:fruit_cutting_game/data/models/fruit_model.dart';
import 'package:fruit_cutting_game/data/models/stats_manager.dart';
import 'package:fruit_cutting_game/presentation/game/game.dart';
import 'package:fruit_cutting_game/presentation/game_over/game_over.dart';
import 'package:fruit_cutting_game/presentation/game_pause/game_pause.dart';
import 'package:fruit_cutting_game/presentation/game_victory/game_victory.dart';
import 'package:fruit_cutting_game/presentation/home/home.dart';

/// Main game class that extends FlameGame
class MainRouterGame extends FlameGame with KeyboardEvents {
  final Random random = Random();
  late final RouterComponent router;
  late double maxVerticalVelocity;

  final StatsManager statsManager = StatsManager();

  // List of available fruits in the game with scoring and sizing
  final List<FruitModel> fruits = [
    FruitModel(image: AppImages.apple, basePoints: 1, sizeMultiplier: 1.0),
    FruitModel(image: AppImages.banana, basePoints: 1, sizeMultiplier: 1.0),
    FruitModel(image: AppImages.kiwi, basePoints: 2, sizeMultiplier: 0.9),
    FruitModel(image: AppImages.orange, basePoints: 1, sizeMultiplier: 1.0),
    FruitModel(image: AppImages.peach, basePoints: 1, sizeMultiplier: 1.0),
    FruitModel(image: AppImages.pineapple, basePoints: 2, sizeMultiplier: 1.2),
    FruitModel(image: AppImages.watermelon, basePoints: 4, sizeMultiplier: 1.4),
    FruitModel(image: AppImages.cherry, basePoints: 3, sizeMultiplier: 0.7),
    FruitModel(image: AppImages.bomb, isBomb: true),
    FruitModel(image: AppImages.flame, isBomb: true),
    FruitModel(image: AppImages.flutter, isBomb: true),
  ];

  // Non-bomb fruits for weighted selection
  List<FruitModel> get editableFruits => fruits.where((f) => !f.isBomb).toList();
  List<FruitModel> get bombFruits => fruits.where((f) => f.isBomb).toList();

  void startBgmMusic() {
    FlameAudio.bgm.initialize();
    FlameAudio.bgm.play(AppSfx.musicBG, volume: 0.3);
  }

  bool isDesktop = false;
  int score = 0;
  int mode = 0; // 0=Easy, 1=Medium, 2=Hard, 3=Endless

  // Post-game data for game over / victory screens
  int lastComboMax = 0;
  int lastFruitsCut = 0;
  int lastTotalSpawned = 0;
  double lastGameTime = 0;
  bool lastIsNewBest = false;

  int getScore() => score;

  void saveScore(int scoreInput) {
    score = scoreInput;
  }

  int getMode() => mode;

  void saveMode(int modeInput) {
    mode = modeInput;
  }

  String getModeName() {
    switch (mode) {
      case 0:
        return 'Easy';
      case 1:
        return 'Medium';
      case 2:
        return 'Hard';
      case 3:
        return 'Endless';
      default:
        return 'Easy';
    }
  }

  @override
  void onLoad() async {
    super.onLoad();

    await statsManager.init();

    for (final fruit in fruits) {
      await images.load(fruit.image);
    }

    await images.load(AppImages.homeBG);

    addAll(
      [
        ParallaxComponent(
          parallax: Parallax(
            [
              await ParallaxLayer.load(
                ParallaxImageData(AppImages.homeBG),
              ),
            ],
          ),
        ),
        router = RouterComponent(
          initialRoute: AppRouter.homePage,
          routes: {
            AppRouter.homePage: Route(HomePage.new),
            AppRouter.gamePage: Route(GamePage.new),
            AppRouter.gameVictory: VictoryRoute(),
            AppRouter.gameOver: GameOverRoute(),
            AppRouter.gamePause: PauseRoute(),
          },
        )
      ],
    );
  }

  @override
  void onGameResize(Vector2 size) {
    super.onGameResize(size);
    getMaxVerticalVelocity(size);
  }

  void getMaxVerticalVelocity(Vector2 size) {
    maxVerticalVelocity = sqrt(2 *
        (AppConfig.gravity.abs() + AppConfig.acceleration.abs()) *
        (size.y - AppConfig.objSize * 2));
  }
}
