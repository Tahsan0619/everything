/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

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
import 'package:fruit_cutting_game/presentation/game/game.dart';

class PauseRoute extends Route {
  PauseRoute() : super(GamePausePage.new, transparent: true);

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

class GamePausePage extends Component with TapCallbacks, HasGameReference<MainRouterGame> {
  late TextComponent _textComponent;
  late RoundedButton _resumeButton;
  late RoundedButton _restartButton;
  late RoundedButton _homeButton;

  @override
  Future<void> onLoad() async {
    final textTitlePaint = TextPaint(
      style: const TextStyle(
        fontSize: 60,
        color: AppColors.white,
        fontFamily: 'Insan',
        letterSpacing: 2.0,
      ),
    );

    _resumeButton = RoundedButton(
      text: 'Resume',
      bgColor: AppColors.blue,
      borderColor: AppColors.white,
      onPressed: () {
        game.router.pop();
      },
    );

    _restartButton = RoundedButton(
      text: 'Restart',
      bgColor: AppColors.lightDark,
      borderColor: AppColors.strokeGray,
      onPressed: () {
        // Pop pause, then pop game, then push fresh game
        final routeBelow = game.router.currentRoute;
        final routeChildren = routeBelow.children.whereType<GamePage>();
        if (routeChildren.isNotEmpty) {
          final gamePage = routeChildren.first;
          gamePage.removeAll(gamePage.children);
        }
        game.router.pop(); // pop pause
        game.router.pop(); // pop game
        game.startBgmMusic();
        game.router.pushNamed(AppRouter.gamePage);
      },
    );

    _homeButton = RoundedButton(
      text: 'Home',
      bgColor: AppColors.lightDark,
      borderColor: AppColors.strokeGray,
      onPressed: () {
        final routeBelow = game.router.currentRoute;
        final routeChildren = routeBelow.children.whereType<GamePage>();
        if (routeChildren.isNotEmpty) {
          final gamePage = routeChildren.first;
          gamePage.removeAll(gamePage.children);
        }
        game.router
          ..pop()
          ..pushNamed(AppRouter.homePage, replace: true);
      },
    );

    addAll([
      _textComponent = TextComponent(
        text: 'PAUSED',
        position: game.size / 2,
        anchor: Anchor.center,
        children: [
          ScaleEffect.to(
            Vector2.all(1.1),
            EffectController(duration: 0.3, alternate: true, infinite: true),
          ),
        ],
        textRenderer: textTitlePaint,
      ),
      _resumeButton,
      _restartButton,
      _homeButton,
    ]);

    _layoutButtons();
  }

  void _layoutButtons() {
    final cx = game.size.x / 2;
    final cy = game.size.y / 2;

    _textComponent.position = Vector2(cx, cy - 80);
    _resumeButton.position = Vector2(cx, cy + 10);
    _restartButton.position = Vector2(cx, cy + 65);
    _homeButton.position = Vector2(cx, cy + 120);
  }

  @override
  void onGameResize(Vector2 size) {
    super.onGameResize(size);
    _layoutButtons();
  }

  @override
  bool containsLocalPoint(Vector2 point) => true;

  @override
  void onTapUp(TapUpEvent event) {
    // Only resume if tapping outside buttons (buttons handle their own taps)
  }
}
