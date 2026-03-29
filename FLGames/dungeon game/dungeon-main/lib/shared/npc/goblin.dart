import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/others/game_state.dart';
import 'package:dungeon_world/shared/worlds/dungeon.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/common_sprite_sheet.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/enemy_sprite_sheet.dart';
import 'package:dungeon_world/shared/player/wizard.dart';
import 'package:flutter/material.dart';

class Goblin extends SimpleEnemy with BlockMovementCollision, RandomMovement, UseLifeBar {
  final GameState _gameState = GameState();
  final double damage;
  final bool isBoss;

  Goblin(Vector2 position, {double goblinLife = 50, this.damage = 20, this.isBoss = false})
      : super(
          animation: GoblinSpriteSheet.simpleDirectionAnimation,
          position: position,
          size: isBoss
              ? Vector2.all(Dungeon.tileSize * 1.6)
              : Vector2.all(Dungeon.tileSize * 0.8),
          speed: Dungeon.tileSize * GameState().enemySpeedMultiplier,
          life: goblinLife,
        ) {
    setupLifeBar(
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
          execAttack(damage * _gameState.enemyDamageMultiplier);
        },
        notObserved: () {
          seeAndMoveToAttackRange(
            minDistanceFromPlayer: Dungeon.tileSize * 1,
            useDiagonal: false,
            positioned: (p) {
              execAttack(damage * _gameState.enemyDamageMultiplier);
            },
            radiusVision: Dungeon.tileSize * 4,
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
    int xpReward = isBoss ? 100 : 30;
    int scoreReward = isBoss ? 100 : 30;
    if (player is Wizard) {
      player.onEnemyKilled(xpReward: xpReward);
      _gameState.addScore(scoreReward);
    }

    gameRef.add(
      AnimatedGameObject(
        animation: CommonSpriteSheet.smokeExplosion,
        position: position,
        size: Vector2.all(Dungeon.tileSize),
        loop: false,
      ),
    );
    removeFromParent();
  }

  void execAttack(double damage) {
    if (gameRef.player != null && gameRef.player?.isDead == true) return;
    simpleAttackMelee(
      size: Vector2.all(width),
      damage: damage,
      interval: 800,
      sizePush: Dungeon.tileSize / 2,
      animationRight: CommonSpriteSheet.blackAttackEffectRight,
    );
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
        size: Vector2(
          Dungeon.tileSize * 0.4,
          Dungeon.tileSize * 0.4,
        ),
        position: Vector2(
          Dungeon.tileSize * 0.2,
          Dungeon.tileSize * 0.2,
        ),
      ),
    );
    return super.onLoad();
  }
}
