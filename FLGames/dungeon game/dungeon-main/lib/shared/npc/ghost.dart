import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/others/game_state.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/ghost_sprite_sheet.dart';
import 'package:dungeon_world/shared/worlds/dungeon.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/common_sprite_sheet.dart';
import 'package:dungeon_world/shared/player/wizard.dart';
import 'package:flutter/material.dart';

class Ghost extends SimpleEnemy with BlockMovementCollision, RandomMovement, UseLifeBar {
  final GameState _gameState = GameState();
  final double damage;

  Ghost(Vector2 position, {double ghostLife = 30, this.damage = 10})
      : super(
          animation: GhostSpriteSheet.simpleDirectionAnimation,
          position: position,
          size: Vector2.all(Dungeon.tileSize * 2),
          speed: Dungeon.tileSize * GameState().enemySpeedMultiplier,
          life: ghostLife,
        ) {
    setupLifeBar(
      size: Vector2(Dungeon.tileSize * 1.5, 5),
      borderRadius: BorderRadius.circular(2),
      borderWidth: 2,
    );
  }

  bool enableBehaviors = true;

  @override
  void update(double dt) {
    super.update(dt);
    if (!enableBehaviors) return;

    if (!gameRef.sceneBuilderStatus.isRunning) {
      seeAndMoveToPlayer(
        radiusVision: Dungeon.tileSize * 3,
        closePlayer: (p) {
          execAttackRange(damage * _gameState.enemyDamageMultiplier);
        },
        notObserved: () {
          seeAndMoveToAttackRange(
            minDistanceFromPlayer: Dungeon.tileSize * 2,
            useDiagonal: false,
            positioned: (p) {
              execAttackRange(damage * _gameState.enemyDamageMultiplier);
            },
            radiusVision: Dungeon.tileSize * 5,
            notObserved: () {
              runRandomMovement(
                dt,
                speed: speed / 2,
                maxDistance: Dungeon.tileSize * 3,
              );
              return false;
            },
          );
          return false;
        },
      );
    }
  }

  @override
  void onDie() {
    super.onDie();
    // Award XP and score
    final player = gameRef.player;
    if (player is Wizard) {
      player.onEnemyKilled(xpReward: 15);
      _gameState.addScore(15);
    }

    gameRef.add(
      AnimatedGameObject(
        animation: GhostSpriteSheet.death,
        position: position,
        size: Vector2.all(Dungeon.tileSize),
        loop: false,
      ),
    );
    removeFromParent();
  }

  void execAttackRange(double damage) {
    if (gameRef.player != null && gameRef.player?.isDead == true) return;
    simpleAttackRange(
      animation: CommonSpriteSheet.fireBallRight,
      animationDestroy: CommonSpriteSheet.explosionAnimation,
      id: 35,
      size: Vector2.all(width * 0.9),
      damage: damage,
      speed: Dungeon.tileSize * 3,
      interval: 2000,
      collision: RectangleHitbox(
        size: Vector2.all(width / 2),
        position: Vector2(width * 0.25, width * 0.25),
      ),
      lightingConfig: LightingConfig(
        radius: width / 2,
        blurBorder: width,
        color: Colors.orange.withOpacity(0.3),
      ),
    );
  }

  void execAttack(double damage) {
    if (gameRef.player != null && gameRef.player?.isDead == true) return;
    simpleAttackMelee(
      size: Vector2.all(width),
      damage: damage / 2,
      interval: 400,
      sizePush: Dungeon.tileSize / 2,
      animationRight: CommonSpriteSheet.blackAttackEffectRight,
    );
  }

  @override
  void removeLife(double life) {
    showDamage(
      life,
      config: const TextStyle(
        fontSize: 14,
        color: Colors.white,
        fontFamily: 'VT323',
      ),
    );
    super.removeLife(life);
  }

  @override
  Future<void> onLoad() {
    add(
      RectangleHitbox(
        size: Vector2(width / 2, height / 2),
        position: Vector2(width / 2, height / 2),
        anchor: Anchor.center,
      ),
    );
    return super.onLoad();
  }
}
