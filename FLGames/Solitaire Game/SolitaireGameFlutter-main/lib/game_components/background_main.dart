import 'dart:math';
import 'dart:ui';

import 'package:flame/components.dart';
import 'package:flame/events.dart';
import 'package:flutter/material.dart';
import 'package:solitaire_game/main.dart';

class Background extends PositionComponent with TapCallbacks, DragCallbacks {
  Function? onTap;

  @override
  bool get debugMode => kDebugMode;

  @override
  void render(Canvas canvas) {
    // Dark green felt table base
    canvas.drawColor(const Color(0xff0B6623), BlendMode.src);

    // Subtle felt texture overlay with tiny dots
    final rng = Random(42); // Fixed seed for consistent pattern
    final dotPaint = Paint();
    for (int i = 0; i < 400; i++) {
      final x = rng.nextDouble() * 2000;
      final y = rng.nextDouble() * 2000;
      final shade = 0xff0B6623 + (rng.nextInt(20) - 10);
      dotPaint.color = Color(shade).withValues(alpha: 0.15);
      canvas.drawCircle(Offset(x, y), rng.nextDouble() * 2 + 0.5, dotPaint);
    }

    super.render(canvas);
  }

  @override
  void onTapUp(TapUpEvent event) {
    onTap?.call();
    super.onTapUp(event);
  }
}