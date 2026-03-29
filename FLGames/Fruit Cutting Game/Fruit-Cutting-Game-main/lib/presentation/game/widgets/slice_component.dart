/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'dart:math';
import 'dart:ui';
import 'package:flame/components.dart';
import 'package:fruit_cutting_game/core/configs/theme/app_colors.dart';

class SliceTrailComponent extends Component {
  final List<Vector2> trailPoints = [];
  final Random random = Random();
  Color _trailColor = AppColors.white;

  final Paint _mainPaint = Paint()
    ..strokeWidth = 7
    ..style = PaintingStyle.stroke
    ..strokeCap = StrokeCap.round;

  final Paint _glowPaint = Paint()
    ..strokeWidth = 14
    ..style = PaintingStyle.stroke
    ..strokeCap = StrokeCap.round;

  final Paint _innerPaint = Paint()
    ..strokeWidth = 2
    ..style = PaintingStyle.stroke
    ..strokeCap = StrokeCap.round;

  @override
  void render(Canvas canvas) {
    if (trailPoints.length > 1) {
      // Glow trail
      _glowPaint.color = _trailColor.withOpacity(0.15);
      _glowPaint.maskFilter = const MaskFilter.blur(BlurStyle.normal, 6);

      // Main trail
      _mainPaint.color = _trailColor.withOpacity(0.8);

      // Inner white core
      _innerPaint.color = AppColors.white.withOpacity(0.9);

      for (int i = 0; i < trailPoints.length - 1; i++) {
        final start = trailPoints[i].toOffset();
        final end = trailPoints[i + 1].toOffset();

        // Fade older segments
        final alpha = (i / trailPoints.length);
        _glowPaint.color = _trailColor.withOpacity(0.15 * alpha);
        _mainPaint.color = _trailColor.withOpacity(0.8 * alpha);
        _innerPaint.color = AppColors.white.withOpacity(0.9 * alpha);

        canvas.drawLine(start, end, _glowPaint);
        canvas.drawLine(start, end, _mainPaint);
        canvas.drawLine(start, end, _innerPaint);
      }
    }
  }

  void addPoint(Vector2 point) {
    trailPoints.add(point);
    if (trailPoints.length > 10) {
      trailPoints.removeAt(0);
    }
  }

  void clear() {
    trailPoints.clear();
  }

  void changeColor() {
    _trailColor = Color.fromRGBO(
      random.nextInt(256),
      random.nextInt(256),
      random.nextInt(256),
      1.0,
    );
  }
}
