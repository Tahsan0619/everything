/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'dart:async';

import 'package:flame/components.dart';
import 'package:flame/effects.dart';
import 'package:flame/events.dart';
import 'package:flame/game.dart' hide Game;
import 'package:flame/rendering.dart';
import 'package:flame/text.dart';
import 'package:fruit_cutting_game/common/widgets/button/rounded_button.dart';
import 'package:fruit_cutting_game/core/configs/constants/app_router.dart';
import 'package:fruit_cutting_game/core/configs/theme/app_colors.dart';
import 'package:fruit_cutting_game/main_router_game.dart';

class VictoryRoute extends Route {
  VictoryRoute() : super(GameVictoryPage.new, transparent: true);

  @override
  void onPush(Route? previousRoute) {
    previousRoute!
      ..stopTime()
      ..addRenderEffect(
        PaintDecorator.grayscale(opacity: 0.5)..addBlur(3.0),
      );
  }

  @override
  void onPop(Route nextRoute) {
    nextRoute
      ..resumeTime()
      ..removeRenderEffect();
  }
}

class GameVictoryPage extends Component with TapCallbacks, HasGameReference<MainRouterGame> {
  late TextComponent _titleComponent;
  late TextComponent _scoreComponent;
  late TextComponent _statsComponent;
  late TextComponent _bestScoreComponent;
  late RoundedButton _newGameButton;

  @override
  Future<void> onLoad() async {
    final titlePaint = TextPaint(
      style: const TextStyle(
        fontSize: 80,
        color: AppColors.comboYellow,
        fontFamily: 'Marshmallow',
        letterSpacing: 3.0,
      ),
    );

    final scorePaint = TextPaint(
      style: const TextStyle(
        fontSize: 35,
        color: AppColors.white,
        fontFamily: 'Insan',
        letterSpacing: 2.0,
      ),
    );

    final statsPaint = TextPaint(
      style: TextStyle(
        fontSize: game.isDesktop ? 18 : 14,
        color: AppColors.lightGray,
        fontFamily: 'Insan',
        letterSpacing: 1.5,
      ),
    );

    final bestPaint = TextPaint(
      style: const TextStyle(
        fontSize: 22,
        color: AppColors.comboYellow,
        fontFamily: 'Marshmallow',
        letterSpacing: 2.0,
      ),
    );

    final bestScoreForMode = game.statsManager.bestScoreForMode(game.mode);
    final timeStr = '${game.lastGameTime.toInt()}s';
    final accuracy = game.lastTotalSpawned > 0
        ? '${(game.lastFruitsCut / game.lastTotalSpawned * 100).toInt()}%'
        : '0%';

    _newGameButton = RoundedButton(
      text: 'New Game',
      bgColor: AppColors.blue,
      borderColor: AppColors.white,
      onPressed: () {
        game.router
          ..pop()
          ..pushNamed(AppRouter.homePage, replace: true);
      },
    );

    addAll([
      _titleComponent = TextComponent(
        text: 'VICTORY',
        position: game.size / 2,
        anchor: Anchor.center,
        children: [
          ScaleEffect.to(
            Vector2.all(1.1),
            EffectController(duration: 0.3, alternate: true, infinite: true),
          ),
        ],
        textRenderer: titlePaint,
      ),
      _scoreComponent = TextComponent(
        text: 'Score: ${game.getScore()}',
        position: game.size / 2,
        anchor: Anchor.center,
        textRenderer: scorePaint,
      ),
      _statsComponent = TextComponent(
        text: 'Mode: ${game.getModeName()}  |  Fruits: ${game.lastFruitsCut}  |  Combo: ${game.lastComboMax}x  |  Time: $timeStr  |  Accuracy: $accuracy',
        position: game.size / 2,
        anchor: Anchor.center,
        textRenderer: statsPaint,
      ),
      _bestScoreComponent = TextComponent(
        text: game.lastIsNewBest ? '*** NEW BEST! ***' : 'Best: $bestScoreForMode',
        position: game.size / 2,
        anchor: Anchor.center,
        textRenderer: bestPaint,
      ),
      _newGameButton,
    ]);

    _layout();
  }

  void _layout() {
    final cx = game.size.x / 2;
    final cy = game.size.y / 2;
    _titleComponent.position = Vector2(cx, cy - 90);
    _scoreComponent.position = Vector2(cx, cy - 10);
    _bestScoreComponent.position = Vector2(cx, cy + 30);
    _statsComponent.position = Vector2(cx, cy + 65);
    _newGameButton.position = Vector2(cx, cy + 120);
  }

  @override
  void onGameResize(Vector2 size) {
    super.onGameResize(size);
    _layout();
  }

  @override
  bool containsLocalPoint(Vector2 point) => true;

  @override
  void onTapUp(TapUpEvent event) {
    game.router
      ..pop()
      ..pushNamed(AppRouter.homePage, replace: true);
  }
}
