import 'package:flame/components.dart';
import 'package:flame/events.dart';
import 'package:flame/extensions.dart';
import 'package:flutter/material.dart';
import 'package:solitaire_game/main.dart';

class AlertGameWon extends PositionComponent with TapCallbacks {
  Function? onTap;
  final int score;
  final int moves;
  final String time;

  AlertGameWon({this.score = 0, this.moves = 0, this.time = '00:00'});

  @override
  bool get debugMode => kDebugMode;

  @override
  void render(Canvas canvas) {
    // Dark semi-transparent background
    final bgPaint = Paint()..color = const Color(0xff1a0800);
    final rrect = RRect.fromRectAndRadius(
        Rect.fromLTWH(0, 0, size.x, size.y), const Radius.circular(12));
    canvas.drawRRect(rrect, bgPaint);

    // Gold border
    final borderPaint = Paint()
      ..color = const Color(0xffdbaf58)
      ..style = PaintingStyle.stroke
      ..strokeWidth = 3;
    canvas.drawRRect(rrect, borderPaint);

    // Title
    _drawText(canvas, 'Congratulations!', 26, Colors.amber,
        size.x / 2, 30, center: true, bold: true);
    _drawText(canvas, 'You Won!', 22, Colors.white,
        size.x / 2, 62, center: true, bold: true);

    // Stats
    _drawText(canvas, 'Score: $score', 16, Colors.white70,
        size.x / 2, 100, center: true);
    _drawText(canvas, 'Moves: $moves', 16, Colors.white70,
        size.x / 2, 122, center: true);
    _drawText(canvas, 'Time: $time', 16, Colors.white70,
        size.x / 2, 144, center: true);

    // Restart hint
    _drawText(canvas, 'Tap to play again', 14, Colors.white54,
        size.x / 2, 180, center: true);

    super.render(canvas);
  }

  void _drawText(Canvas canvas, String text, double fontSize, Color color,
      double x, double y,
      {bool center = false, bool bold = false}) {
    final tp = TextPainter(
      text: TextSpan(
        text: text,
        style: TextStyle(
          color: color,
          fontSize: fontSize,
          fontWeight: bold ? FontWeight.bold : FontWeight.normal,
        ),
      ),
      textDirection: TextDirection.ltr,
    );
    tp.layout();
    final offset =
        center ? Offset(x - tp.width / 2, y) : Offset(x, y);
    tp.paint(canvas, offset);
  }

  @override
  void onTapUp(TapUpEvent event) {
    onTap?.call();
    super.onTapUp(event);
  }
}