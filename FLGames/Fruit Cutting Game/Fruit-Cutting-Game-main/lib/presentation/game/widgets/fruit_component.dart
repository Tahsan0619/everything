/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'dart:math';
import 'dart:ui';

import 'package:flame/components.dart';
import 'package:flame/image_composition.dart' as composition;
import 'package:flutter/foundation.dart';
import 'package:fruit_cutting_game/common/helpers/app_utils.dart';
import 'package:fruit_cutting_game/core/configs/constants/app_configs.dart';
import 'package:fruit_cutting_game/core/configs/theme/app_colors.dart';
import 'package:fruit_cutting_game/data/models/fruit_model.dart';
import 'package:fruit_cutting_game/main_router_game.dart';
import 'package:fruit_cutting_game/presentation/game/game.dart';

class FruitComponent extends SpriteComponent with HasGameReference<MainRouterGame> {
  Vector2 velocity;
  final Vector2 pageSize;
  final double acceleration;
  final FruitModel fruit;
  final composition.Image image;
  late Vector2 _initPosition;
  bool canDragOnShape = false;
  GamePage parentComponent;
  bool divided;
  double speedMultiplier;
  bool isFrozen;
  double _pulseTimer = 0;

  FruitComponent(
    this.parentComponent,
    Vector2 p, {
    super.size,
    required this.velocity,
    required this.acceleration,
    required this.pageSize,
    required this.image,
    required this.fruit,
    super.angle,
    Anchor? anchor,
    this.divided = false,
    this.speedMultiplier = 1.0,
    this.isFrozen = false,
  }) : super(
          sprite: Sprite(image),
          position: p,
          anchor: anchor ?? Anchor.center,
        ) {
    _initPosition = p;
    canDragOnShape = false;
    if (isFrozen) speedMultiplier = 0.3;
  }

  @override
  void render(Canvas canvas) {
    if (fruit.isPowerUp && !divided) {
      super.render(canvas);
      final tintColor = _getPowerUpTintColor();
      canvas.drawRect(
        Rect.fromLTWH(0, 0, size.x, size.y),
        Paint()..color = tintColor..blendMode = BlendMode.srcATop,
      );
      if (fruit.powerUpType == PowerUpType.scoreBurst) {
        canvas.drawCircle(
          Offset(size.x / 2, size.y / 2),
          size.x * 0.7,
          Paint()..color = AppColors.scoreBurstGold.withOpacity(0.3)..maskFilter = const MaskFilter.blur(BlurStyle.normal, 8),
        );
      }
    } else {
      super.render(canvas);
    }
  }

  Color _getPowerUpTintColor() {
    switch (fruit.powerUpType) {
      case PowerUpType.freeze: return AppColors.freezeBlue;
      case PowerUpType.scoreBurst: return AppColors.scoreBurstGold;
      case PowerUpType.shield: return AppColors.shieldGreen;
      case PowerUpType.none: return const Color(0x00000000);
    }
  }

  @override
  void update(double dt) {
    super.update(dt);
    if (_initPosition.distanceTo(position) > 60) {
      canDragOnShape = true;
    }

    if (fruit.isPowerUp && !divided) {
      _pulseTimer += dt * 6;
      scale = Vector2.all(1.0 + 0.05 * sin(_pulseTimer));
    }

    final eDt = dt * speedMultiplier;
    angle += .5 * eDt;
    angle %= 2 * pi;

    position += Vector2(velocity.x * eDt, -(velocity.y * eDt - .5 * AppConfig.gravity * eDt * eDt));
    velocity.y += (AppConfig.acceleration + AppConfig.gravity) * eDt;

    if ((position.y - AppConfig.objSize) > pageSize.y) {
      removeFromParent();
      if (!divided && !fruit.isBomb) {
        parentComponent.addMistake();
      }
    }
  }

  void touchAtPoint(Vector2 vector2) async {
    if (divided && !canDragOnShape) return;

    if (fruit.isBomb) {
      parentComponent.onBombHit();
      return;
    }

    if (game.isDesktop) {
      final a = AppUtils.getAngleOfTouchPont(center: position, initAngle: angle, touch: vector2);
      try {
        if (a < 45 || (a > 135 && a < 225) || a > 315) {
          final dividedImage1 = await createDividedImage(image, Rect.fromLTWH(0, 0, image.width.toDouble(), image.height / 2));
          final dividedImage2 = await createDividedImage(image, Rect.fromLTWH(0, image.height / 2, image.width.toDouble(), image.height / 2));
          parentComponent.addAll([
            FruitComponent(parentComponent, center - Vector2(size.x / 2 * cos(angle), size.x / 2 * sin(angle)),
              fruit: fruit, image: dividedImage2, acceleration: acceleration,
              velocity: Vector2(velocity.x - 2, velocity.y), pageSize: pageSize,
              divided: true, size: Vector2(size.x, size.y / 2), angle: angle, anchor: Anchor.topLeft),
            FruitComponent(parentComponent, center + Vector2(size.x / 4 * cos(angle + 3 * pi / 2), size.x / 4 * sin(angle + 3 * pi / 2)),
              size: Vector2(size.x, size.y / 2), angle: angle, anchor: Anchor.center,
              fruit: fruit, image: dividedImage1, acceleration: acceleration,
              velocity: Vector2(velocity.x + 2, velocity.y), pageSize: pageSize, divided: true),
          ]);
        } else {
          final dividedImage1 = await createDividedImage(image, Rect.fromLTWH(0, 0, image.width / 2, image.height.toDouble()));
          final dividedImage2 = await createDividedImage(image, Rect.fromLTWH(image.width / 2, 0, image.width / 2, image.height.toDouble()));
          parentComponent.addAll([
            FruitComponent(parentComponent, center - Vector2(size.x / 4 * cos(angle), size.x / 4 * sin(angle)),
              size: Vector2(size.x / 2, size.y), angle: angle, anchor: Anchor.center,
              fruit: fruit, image: dividedImage1, acceleration: acceleration,
              velocity: Vector2(velocity.x - 2, velocity.y), pageSize: pageSize, divided: true),
            FruitComponent(parentComponent, center + Vector2(size.x / 2 * cos(angle + 3 * pi / 2), size.x / 2 * sin(angle + 3 * pi / 2)),
              size: Vector2(size.x / 2, size.y), angle: angle, anchor: Anchor.topLeft,
              fruit: fruit, image: dividedImage2, acceleration: acceleration,
              velocity: Vector2(velocity.x + 2, velocity.y), pageSize: pageSize, divided: true),
          ]);
        }
      } catch (e, stackTrace) {
        if (kDebugMode) print('Error adding components: $e\n$stackTrace');
      }
    }

    parentComponent.addScore(fruit, position);
    removeFromParent();
  }

  Future<Image> createDividedImage(Image originalImage, Rect sourceRect) async {
    final recorder = PictureRecorder();
    final canvas = Canvas(recorder);
    canvas.drawImageRect(originalImage, sourceRect,
      Rect.fromLTWH(0, 0, sourceRect.width, sourceRect.height), Paint());
    final picture = recorder.endRecording();
    return await picture.toImage(sourceRect.width.toInt(), sourceRect.height.toInt());
  }
}
