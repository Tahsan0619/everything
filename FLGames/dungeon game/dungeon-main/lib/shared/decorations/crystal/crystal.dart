import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/others/game_state.dart';
import 'package:dungeon_world/shared/others/models/portfolio_model.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/crystal_sprite_sheet.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/common_sprite_sheet.dart';
import 'package:dungeon_world/shared/player/wizard.dart';
import 'package:flutter/material.dart';

class Crystal extends GameDecoration with Sensor<Player>, Vision {
  final GameState _gameState = GameState();
  final String crystalType;
  bool _collected = false;

  Crystal({
    required Vector2 position,
    required Future<Sprite> sprite,
    this.crystalType = 'blue',
    Vector2? size,
    Color? color,
    this.project,
  }) : super.withSprite(
    sprite: sprite,
    size: size ?? CrystalSpriteSheet.size,
    position: position,
    lightingConfig: LightingConfig(
      radius: CrystalSpriteSheet.size.x,
      color: color ?? Colors.white.withOpacity(0.4),
      withPulse: true,
    ),
  );

  ProjectModel? project;
  bool _observedPlayer = false;
  late final TextPaint _textConfig = TextPaint(
    style: TextStyle(
      color: const Color(0xFFFFFFFF),
      fontFamily: 'VT323',
      fontSize: width / 2,
    ),
  );

  @override
  Future<void> onLoad() {
    return super.onLoad();
  }

  @override
  void update(double dt) {
    if (_collected) return;
    if (gameRef.player != null && checkInterval('SeepLayr', 500, dt)) {
      seeComponent(
        gameRef.player!,
        observed: (player) {
          if (!_observedPlayer) {
            _observedPlayer = true;
            _showEmote();
          }
        },
        notObserved: () {
          _observedPlayer = false;
        },
        radiusVision: CrystalSpriteSheet.size.x * 1.5,
      );
    }
    super.update(dt);
  }

  @override
  void onContact(Player component) {
    if (_collected) return;
    _collected = true;
    _collectCrystal(component);
    super.onContact(component);
  }

  void _collectCrystal(Player player) {
    int points = GameState.crystalScore(crystalType);
    String rarity = GameState.crystalRarity(crystalType);
    _gameState.collectCrystal(crystalType);

    // Show score popup
    showDamage(
      points.toDouble(),
      config: TextStyle(
        fontSize: 16,
        color: _rarityColor(rarity),
        fontFamily: 'VT323',
        fontWeight: FontWeight.bold,
      ),
    );

    // Speed boost for yellow_green crystal
    if (crystalType == 'yellow_green' && player is Wizard) {
      player.activateSpeedBoost(duration: 10, multiplier: 1.5);
    }

    // Pickup animation: scale up + fade out
    add(
      ScaleEffect.to(
        Vector2.all(2.0),
        EffectController(duration: 0.4),
      ),
    );
    add(
      OpacityEffect.fadeOut(
        EffectController(duration: 0.4),
      ),
    );
    add(RemoveEffect(delay: 0.5));
  }

  Color _rarityColor(String rarity) {
    switch (rarity) {
      case 'Common': return Colors.lightBlueAccent;
      case 'Uncommon': return Colors.amber;
      case 'Rare': return Colors.purpleAccent;
      case 'Special': return Colors.greenAccent;
      default: return Colors.white;
    }
  }

  @override
  void render(Canvas canvas) {
    super.render(canvas);
    if (_observedPlayer && !_collected) {
      String rarity = GameState.crystalRarity(crystalType);
      int points = GameState.crystalScore(crystalType);
      _textConfig.render(
        canvas,
        '$rarity (+$points)',
        Vector2(width / 2, height * 1.2),
        anchor: Anchor.center,
      );
    }
  }

  void _showEmote() {
    add(
      AnimatedGameObject(
        animation: CommonSpriteSheet.emote,
        size: size,
        position: Vector2(width / -12, -height),
        loop: false,
      ),
    );
  }
}
