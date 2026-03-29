import 'dart:ui';

import 'package:flame/components.dart';
import 'package:flutter/material.dart';
import 'package:solitaire_game/main.dart';

import 'card_for_game.dart';

class Foundation extends PositionComponent {
  int foundationNumber = 0;
  int foundationSuitIndex = 0;

  @override
  bool get debugMode => kDebugMode;

  List<Cards> cards = [];

  static const _suitSymbols = ['♥', '♦', '♣', '♠'];
  static const _suitColors = [Colors.red, Colors.red, Colors.white, Colors.white];

  @override
  void render(Canvas canvas) {
    Paint borderPaint = Paint()
      ..color = const Color(0xff7ab2e8)
      ..style = PaintingStyle.stroke
      ..strokeWidth = 2;
    canvas.drawRect(Rect.fromLTRB(0, 0, size.x, size.y), borderPaint);

    // Draw suit indicator when empty
    if (cards.isEmpty && foundationSuitIndex >= 0 && foundationSuitIndex < 4) {
      final tp = TextPainter(
        text: TextSpan(
          text: _suitSymbols[foundationSuitIndex],
          style: TextStyle(
            color: _suitColors[foundationSuitIndex].withValues(alpha: 0.2),
            fontSize: size.x * 0.5,
          ),
        ),
        textDirection: TextDirection.ltr,
      );
      tp.layout();
      tp.paint(
        canvas,
        Offset(size.x / 2 - tp.width / 2, size.y / 2 - tp.height / 2),
      );
    }
    super.render(canvas);
  }
}
