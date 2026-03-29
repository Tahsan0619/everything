import 'dart:async';
import 'dart:ui' as ui;

import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/others/game_state.dart';
import 'package:dungeon_world/shared/player/wizard.dart';
import 'package:flutter/material.dart';

class PlayerInterface extends GameInterface {
  @override
  Future<void> onLoad() async {
    add(PlayerHUD());
    return super.onLoad();
  }
}

class PlayerHUD extends GameComponent {
  final GameState _gameState = GameState();

  @override
  int get priority => 100;

  @override
  void render(Canvas canvas) {
    super.render(canvas);
    final player = gameRef.player;
    if (player == null || player is! Wizard) return;

    _drawHPBar(canvas, player);
    _drawXPBar(canvas, player);
    _drawScorePanel(canvas);
    _drawCrystalCounter(canvas);
    _drawLevelBadge(canvas);
    _drawCooldownIndicator(canvas, player);
    _drawSpeedBoostIndicator(canvas, player);
    _drawDifficultyBadge(canvas);
  }

  void _drawHPBar(Canvas canvas, Wizard player) {
    const double barX = 16;
    const double barY = 16;
    const double barW = 180;
    const double barH = 16;

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        const Rect.fromLTWH(barX, barY, barW, barH),
        const Radius.circular(8),
      ),
      Paint()..color = Colors.black54,
    );

    double hpPercent = (player.life / player.maxLife).clamp(0.0, 1.0);
    Color hpColor = hpPercent > 0.5
        ? Colors.greenAccent
        : hpPercent > 0.25
            ? Colors.orange
            : Colors.redAccent;

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        Rect.fromLTWH(barX, barY, barW * hpPercent, barH),
        const Radius.circular(8),
      ),
      Paint()..color = hpColor,
    );

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        const Rect.fromLTWH(barX, barY, barW, barH),
        const Radius.circular(8),
      ),
      Paint()
        ..color = Colors.white30
        ..style = PaintingStyle.stroke
        ..strokeWidth = 1.5,
    );

    final hpText = ui.ParagraphBuilder(
      ui.ParagraphStyle(textAlign: ui.TextAlign.center, fontSize: 11, fontFamily: 'VT323'),
    )
      ..pushStyle(ui.TextStyle(color: Colors.white))
      ..addText('HP: ${player.life.toInt()} / ${player.maxLife.toInt()}');
    final hpParagraph = hpText.build()..layout(const ui.ParagraphConstraints(width: barW));
    canvas.drawParagraph(hpParagraph, const Offset(barX, barY + 1));
  }

  void _drawXPBar(Canvas canvas, Wizard player) {
    const double barX = 16;
    const double barY = 38;
    const double barW = 180;
    const double barH = 10;

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        const Rect.fromLTWH(barX, barY, barW, barH),
        const Radius.circular(5),
      ),
      Paint()..color = Colors.black54,
    );

    double xpPercent = _gameState.xpForNextLevel > 0
        ? (_gameState.xp / _gameState.xpForNextLevel).clamp(0.0, 1.0)
        : 0.0;

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        Rect.fromLTWH(barX, barY, barW * xpPercent, barH),
        const Radius.circular(5),
      ),
      Paint()..color = Colors.cyanAccent,
    );

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        const Rect.fromLTWH(barX, barY, barW, barH),
        const Radius.circular(5),
      ),
      Paint()
        ..color = Colors.white24
        ..style = PaintingStyle.stroke
        ..strokeWidth = 1,
    );
  }

  void _drawScorePanel(Canvas canvas) {
    final sz = gameRef.size;
    final pb = ui.ParagraphBuilder(
      ui.ParagraphStyle(textAlign: ui.TextAlign.right, fontSize: 22, fontFamily: 'VT323'),
    )
      ..pushStyle(ui.TextStyle(color: Colors.amber))
      ..addText('Score: ${_gameState.score}');
    final p = pb.build()..layout(ui.ParagraphConstraints(width: sz.x - 16));
    canvas.drawParagraph(p, const Offset(0, 16));

    final hb = ui.ParagraphBuilder(
      ui.ParagraphStyle(textAlign: ui.TextAlign.right, fontSize: 14, fontFamily: 'VT323'),
    )
      ..pushStyle(ui.TextStyle(color: const Color(0x88FFFFFF)))
      ..addText('Best: ${_gameState.highScore}');
    final hp = hb.build()..layout(ui.ParagraphConstraints(width: sz.x - 16));
    canvas.drawParagraph(hp, const Offset(0, 42));
  }

  void _drawCrystalCounter(Canvas canvas) {
    final sz = gameRef.size;
    final pb = ui.ParagraphBuilder(
      ui.ParagraphStyle(textAlign: ui.TextAlign.right, fontSize: 16, fontFamily: 'VT323'),
    )
      ..pushStyle(ui.TextStyle(color: Colors.cyanAccent))
      ..addText('Crystals: ${_gameState.crystalsCollected}/${_gameState.totalCrystals}');
    final p = pb.build()..layout(ui.ParagraphConstraints(width: sz.x - 16));
    canvas.drawParagraph(p, const Offset(0, 60));
  }

  void _drawLevelBadge(Canvas canvas) {
    const double x = 16;
    const double y = 56;

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        const Rect.fromLTWH(x, y, 60, 22),
        const Radius.circular(11),
      ),
      Paint()..color = Colors.amber.withOpacity(0.8),
    );

    final pb = ui.ParagraphBuilder(
      ui.ParagraphStyle(textAlign: ui.TextAlign.center, fontSize: 14, fontFamily: 'VT323'),
    )
      ..pushStyle(ui.TextStyle(color: const Color(0xDD000000), fontWeight: FontWeight.bold))
      ..addText('Lv ${_gameState.playerLevel}');
    final p = pb.build()..layout(const ui.ParagraphConstraints(width: 60));
    canvas.drawParagraph(p, const Offset(x, y + 2));
  }

  void _drawCooldownIndicator(Canvas canvas, Wizard player) {
    if (player.attackCooldownPercent <= 0) return;

    const double x = 16;
    const double y = 84;
    const double w = 80;
    const double h = 6;

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        const Rect.fromLTWH(x, y, w, h),
        const Radius.circular(3),
      ),
      Paint()..color = Colors.black54,
    );

    canvas.drawRRect(
      RRect.fromRectAndRadius(
        Rect.fromLTWH(x, y, w * player.attackCooldownPercent, h),
        const Radius.circular(3),
      ),
      Paint()..color = Colors.orangeAccent,
    );
  }

  void _drawSpeedBoostIndicator(Canvas canvas, Wizard player) {
    if (!player.hasSpeedBoost) return;

    const double x = 16;
    const double y = 96;

    final pb = ui.ParagraphBuilder(
      ui.ParagraphStyle(fontSize: 13, fontFamily: 'VT323'),
    )
      ..pushStyle(ui.TextStyle(color: Colors.greenAccent, fontWeight: FontWeight.bold))
      ..addText('SPEED BOOST!');
    final p = pb.build()..layout(const ui.ParagraphConstraints(width: 200));
    canvas.drawParagraph(p, const Offset(x, y));
  }

  void _drawDifficultyBadge(Canvas canvas) {
    final sz = gameRef.size;
    Color badgeColor;
    switch (_gameState.difficulty) {
      case 0:
        badgeColor = Colors.greenAccent;
        break;
      case 2:
        badgeColor = Colors.redAccent;
        break;
      default:
        badgeColor = Colors.amber;
    }

    final pb = ui.ParagraphBuilder(
      ui.ParagraphStyle(textAlign: ui.TextAlign.right, fontSize: 14, fontFamily: 'VT323'),
    )
      ..pushStyle(ui.TextStyle(color: badgeColor))
      ..addText(_gameState.difficultyName);
    final p = pb.build()..layout(ui.ParagraphConstraints(width: sz.x - 16));
    canvas.drawParagraph(p, const Offset(0, 80));
  }
}
