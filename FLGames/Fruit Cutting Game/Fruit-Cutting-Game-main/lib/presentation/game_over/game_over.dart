/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'dart:async';

import 'package:flame/components.dart';
import 'package:flame/effects.dart';
import 'package:flame/events.dart';
import 'package:flame/game.dart';
import 'package:flame/rendering.dart';
import 'package:flame/text.dart';
import 'package:fruit_cutting_game/common/widgets/button/rounded_button.dart';
import 'package:fruit_cutting_game/core/configs/constants/app_router.dart';
import 'package:fruit_cutting_game/core/configs/theme/app_colors.dart';
import 'package:fruit_cutting_game/main_router_game.dart';
import 'package:fruit_cutting_game/presentation/game/game.dart';

class GameOverRoute extends Route {
  GameOverRoute() : super(GameOverPage.new, transparent: true);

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
    final routeChildren = nextRoute.children.whereType<GamePage>();
    if (routeChildren.isNotEmpty) {
      final gamePage = routeChildren.first;
      gamePage.removeAll(gamePage.children);
    }
    nextRoute
      ..resumeTime()
      ..removeRenderEffect();
  }
}

class GameOverPage extends Component with TapCallbacks, HasGameReference<MainRouterGame> {
  late TextComponent _titleComponent;
  late TextComponent _scoreComponent;
  late TextComponent _statsComponent;
  late TextComponent _bestScoreComponent;
  late TextComponent _tapToRestartComponent;
  late RoundedButton _newGameButton;

  @override
  FutureOr<void> onLoad() {
    final titlePaint = TextPaint(
      style: const TextStyle(
        fontSize: 60,
        color: AppColors.darkOrange,
        fontFamily: 'Insan',
        letterSpacing: 2.0,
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
        fontSize: 20,
        color: AppColors.comboYellow,
        fontFamily: 'Marshmallow',
        letterSpacing: 2.0,
      ),
    );

    final tapPaint = TextPaint(
      style: TextStyle(
        fontSize: game.isDesktop ? 16 : 12,
        color: AppColors.lightGray,
        fontFamily: 'Insan',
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
        text: 'GAME OVER',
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
      _tapToRestartComponent = TextComponent(
        text: 'Tap anywhere or press New Game',
        position: game.size / 2,
        anchor: Anchor.center,
        textRenderer: tapPaint,
      ),
      _newGameButton,
    ]);

    _layout();
  }

  void _layout() {
    final cx = game.size.x / 2;
    final cy = game.size.y / 2;
    _titleComponent.position = Vector2(cx, cy - 90);
    _scoreComponent.position = Vector2(cx, cy - 20);
    _bestScoreComponent.position = Vector2(cx, cy + 25);
    _statsComponent.position = Vector2(cx, cy + 60);
    _newGameButton.position = Vector2(cx, cy + 110);
    _tapToRestartComponent.position = Vector2(cx, game.size.y - 20);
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
