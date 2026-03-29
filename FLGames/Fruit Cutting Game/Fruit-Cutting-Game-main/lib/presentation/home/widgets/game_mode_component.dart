/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'package:flame/components.dart';
import 'package:flame/events.dart';
import 'package:flame/flame.dart';
import 'package:flutter/material.dart';
import 'package:fruit_cutting_game/core/configs/assets/app_images.dart';
import 'package:fruit_cutting_game/core/configs/theme/app_colors.dart';
import 'package:fruit_cutting_game/main_router_game.dart';

class InteractiveButtonComponent extends PositionComponent
    with TapCallbacks, HasGameReference<MainRouterGame> {
  final List<String> texts = [
    'easy',
    'medium',
    'hard',
    'endless',
  ];

  final List<String> imagePaths = [
    AppImages.cherry,
    AppImages.banana,
    AppImages.kiwi,
    AppImages.flame,
  ];

  late SpriteComponent spriteComponent;
  late TextComponent textComponent;

  InteractiveButtonComponent({
    super.position,
    super.size,
  });

  @override
  Future<void> onLoad() async {
    super.onLoad();

    final textPaint = TextPaint(
      style: const TextStyle(
        fontSize: 22,
        color: AppColors.white,
        fontFamily: 'Marshmallow',
        letterSpacing: 3.0,
      ),
    );

    final initialImage = await Flame.images.load(imagePaths[game.mode]);
    spriteComponent = SpriteComponent(
      sprite: Sprite(initialImage),
      size: size,
    );

    textComponent = TextComponent(
      text: texts[game.mode],
      position: Vector2(size.x / 2, size.y + 10),
      anchor: Anchor.topCenter,
      textRenderer: textPaint,
    );

    add(spriteComponent);
    add(textComponent);
  }

  @override
  void onTapDown(TapDownEvent event) {
    _nextState();
  }

  void _nextState() async {
    game.saveMode((game.mode + 1) % texts.length);
    textComponent.text = texts[game.mode];
    final newImage = await Flame.images.load(imagePaths[game.mode]);
    spriteComponent.sprite = Sprite(newImage);
  }
}
