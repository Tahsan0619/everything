import 'dart:ui';

import 'package:flame/components.dart';
import 'package:flutter/material.dart';
import 'package:solitaire_game/main.dart';

import 'card_for_game.dart';

class Pile extends PositionComponent {
  int pileNumber = 0;

  @override
  bool get debugMode => kDebugMode;

  List<Cards> cards = [];

  @override
  String toString() {
    return "Pile $pileNumber";
  }

  @override
  void render(Canvas canvas) {
    Paint borderPaint = Paint()
      ..color = const Color.fromARGB(255, 141, 141, 141)
      ..style = PaintingStyle.stroke
      ..strokeWidth = 2;
    canvas.drawRect(Rect.fromLTRB(0, 0, size.x, size.y), borderPaint);

    // Draw pile number when empty
    if (cards.isEmpty) {
      final tp = TextPainter(
        text: TextSpan(
          text: '${pileNumber + 1}',
          style: TextStyle(
            color: Colors.white.withValues(alpha: 0.15),
            fontSize: size.x * 0.4,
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
