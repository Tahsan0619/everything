import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/others/actions/player_dialog.dart';
import 'package:dungeon_world/shared/others/game_state.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/wizard_sprite_sheet.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/common_sprite_sheet.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

enum PlayerAttackType {
  attackMelee,
}

class Wizard extends SimplePlayer with BlockMovementCollision, Lighting {
  final GameState gameState = GameState();

  Wizard(Vector2 position)
      : super(
          animation: WizardSpriteSheet.simpleDirectionAnimation,
          size: WizardSpriteSheet.size,
          position: position,
          speed: 120,
          life: 100,
        ) {
    setupMovementByJoystick(intensityEnabled: true);
    setupLighting(LightingConfig(
      radius: width / 2,
      color: Colors.transparent,
      withPulse: true,
    ));
  }

  double get attack => gameState.attackDamage;
  bool canShowEmote = true;
  bool showedDialog = false;
  bool _greetShowed = false;

  // Attack cooldown
  double _attackCooldown = 0;
  static const double attackCooldownDuration = 0.8;

  // Speed boost
  double _speedBoostTimer = 0;
  double _baseSpeed = 120;
  bool get hasSpeedBoost => _speedBoostTimer > 0;

  // Invincibility frames after hit
  double _invincibilityTimer = 0;
  static const double invincibilityDuration = 0.5;

  @override
  double get maxLife => gameState.maxHp;

  @override
  Future<void> onLoad() async {
    add(RectangleHitbox(
      size: WizardSpriteSheet.size * 0.2,
      position: Vector2(WizardSpriteSheet.size.x / 2.5, WizardSpriteSheet.size.y / 2.15),
    ));

    size = WizardSpriteSheet.size / 1;
    scale = Vector2.all(1);
    width = WizardSpriteSheet.size.x;
    height = WizardSpriteSheet.size.y;

    return super.onLoad();
  }

  @override
  void onJoystickChangeDirectional(JoystickDirectionalEvent event) {
    if (hasGameRef && gameRef.sceneBuilderStatus.isRunning) {
      return;
    }
    super.onJoystickChangeDirectional(event);
  }

  @override
  void onJoystickAction(JoystickActionEvent event) {
    if (hasGameRef && gameRef.sceneBuilderStatus.isRunning || isDead) {
      return;
    }
    if (event.event == ActionEvent.DOWN) {
      if (event.id == LogicalKeyboardKey.space || event.id == PlayerAttackType.attackMelee) {
        if (_attackCooldown <= 0) {
          execMeleeAttack(attack);
          _attackCooldown = attackCooldownDuration;
        }
      }
    }

    super.onJoystickAction(event);
  }

  @override
  void update(double dt) {
    super.update(dt);

    // Attack cooldown
    if (_attackCooldown > 0) {
      _attackCooldown -= dt;
    }

    // Speed boost timer
    if (_speedBoostTimer > 0) {
      _speedBoostTimer -= dt;
      if (_speedBoostTimer <= 0) {
        speed = _baseSpeed;
      }
    }

    // Invincibility timer
    if (_invincibilityTimer > 0) {
      _invincibilityTimer -= dt;
      // Flicker effect during invincibility
      if ((_invincibilityTimer * 10).toInt() % 2 == 0) {
        opacity = 0.5;
      } else {
        opacity = 1.0;
      }
      if (_invincibilityTimer <= 0) {
        opacity = 1.0;
      }
    }

    _checkViewEnemy(dt);
  }

  @override
  void onReceiveDamage(AttackOriginEnum attacker, double damage, dynamic id) {
    if (_invincibilityTimer > 0) return;

    final adjustedDamage = damage * gameState.enemyDamageMultiplier;
    super.onReceiveDamage(attacker, adjustedDamage, id);
    _invincibilityTimer = invincibilityDuration;

    // Visual feedback on hit
    if (hasGameRef) {
      // Flash red briefly handled by invincibility flicker
    }

    // Show damage number
    showDamage(
      adjustedDamage,
      config: const TextStyle(
        fontSize: 14,
        color: Colors.red,
        fontFamily: 'VT323',
      ),
    );
  }

  @override
  void onDie() {
    super.onDie();
    gameState.saveHighScore();
    // Show game over overlay
    if (hasGameRef) {
      _showGameOverDialog();
    }
  }

  void _showGameOverDialog() {
    showDialog(
      context: gameRef.context,
      barrierDismissible: false,
      builder: (context) {
        return Center(
          child: Card(
            color: Colors.black87,
            shape: RoundedRectangleBorder(
              borderRadius: BorderRadius.circular(16),
              side: const BorderSide(color: Colors.redAccent, width: 2),
            ),
            child: Padding(
              padding: const EdgeInsets.all(32),
              child: Column(
                mainAxisSize: MainAxisSize.min,
                children: [
                  const Text(
                    'GAME OVER',
                    style: TextStyle(
                      color: Colors.redAccent,
                      fontSize: 36,
                      fontFamily: 'VT323',
                      letterSpacing: 4,
                    ),
                  ),
                  const SizedBox(height: 16),
                  Text(
                    'Score: ${gameState.score}',
                    style: const TextStyle(color: Colors.white, fontSize: 22, fontFamily: 'VT323'),
                  ),
                  Text(
                    'Level: ${gameState.playerLevel}',
                    style: const TextStyle(color: Colors.white, fontSize: 18, fontFamily: 'VT323'),
                  ),
                  Text(
                    'Crystals: ${gameState.crystalsCollected}/${gameState.totalCrystals}',
                    style: const TextStyle(color: Colors.white, fontSize: 18, fontFamily: 'VT323'),
                  ),
                  Text(
                    'Enemies: ${gameState.enemiesKilled}',
                    style: const TextStyle(color: Colors.white, fontSize: 18, fontFamily: 'VT323'),
                  ),
                  if (gameState.score >= gameState.highScore && gameState.score > 0)
                    const Padding(
                      padding: EdgeInsets.only(top: 8),
                      child: Text(
                        '*** NEW HIGH SCORE! ***',
                        style: TextStyle(color: Colors.amber, fontSize: 20, fontFamily: 'VT323'),
                      ),
                    ),
                  const SizedBox(height: 24),
                  ElevatedButton(
                    style: ElevatedButton.styleFrom(
                      backgroundColor: Colors.redAccent,
                      padding: const EdgeInsets.symmetric(horizontal: 32, vertical: 12),
                    ),
                    onPressed: () {
                      Navigator.pop(context);
                      _restartGame();
                    },
                    child: const Text(
                      'RESTART',
                      style: TextStyle(color: Colors.white, fontSize: 20, fontFamily: 'VT323'),
                    ),
                  ),
                ],
              ),
            ),
          ),
        );
      },
    );
  }

  void _restartGame() {
    gameState.reset();
    // Restart the app by navigating to root
    Navigator.of(gameRef.context).pushAndRemoveUntil(
      MaterialPageRoute(builder: (_) => const _RestartWidget()),
      (route) => false,
    );
  }

  void activateSpeedBoost({double duration = 10.0, double multiplier = 1.5}) {
    _speedBoostTimer = duration;
    speed = _baseSpeed * multiplier;
  }

  void onEnemyKilled({required int xpReward}) {
    gameState.killEnemy();
    int oldLevel = gameState.playerLevel;
    gameState.addXp(xpReward);

    if (gameState.playerLevel > oldLevel) {
      _showLevelUp();
      // Restore some HP on level up
      addLife(20);
    }
  }

  void _showLevelUp() {
    showDamage(
      0,
      config: const TextStyle(
        fontSize: 20,
        color: Colors.amber,
        fontFamily: 'VT323',
      ),
    );
    // Add visual text
    add(
      TextComponent(
        text: 'LEVEL UP!',
        position: Vector2(width / 2, -height / 2),
        anchor: Anchor.center,
        textRenderer: TextPaint(
          style: const TextStyle(
            color: Colors.amber,
            fontSize: 16,
            fontFamily: 'VT323',
            fontWeight: FontWeight.bold,
          ),
        ),
      )..add(
          MoveEffect.by(
            Vector2(0, -30),
            EffectController(duration: 1.5),
          ),
        )..add(
          RemoveEffect(delay: 1.5),
        ),
    );
  }

  double get attackCooldownPercent {
    if (_attackCooldown <= 0) return 0;
    return _attackCooldown / attackCooldownDuration;
  }

  void execShowEmote() {
    add(AnimatedGameObject(
      position: Vector2(WizardSpriteSheet.size.x / 2, WizardSpriteSheet.size.y / 2.55),
      size: Vector2.all(width / 9),
      animation: CommonSpriteSheet.emote,
      anchor: Anchor.center,
      loop: false,
    ));
  }

  void _checkViewEnemy(double dt) {
    if (checkInterval('seeEnemy', 250, dt)) {
      seeEnemy(
        radiusVision: width * 4,
        notObserved: () => canShowEmote = true,
        observed: (enemies) => _handleObserveEnemy(enemies.first),
      );
    }
  }

  void _handleObserveEnemy(Enemy enemy) {
    if (canShowEmote) {
      canShowEmote = false;
      execShowEmote();
    }
    if (!showedDialog && _greetShowed) {
      double lastZoom = gameRef.camera.zoom;
      stopMove();
      PlayerDialog.execShowTalkWithNpc(
        gameRef,
        enemy,
        () {
          showedDialog = true;
          if (!isDead) {
            gameRef.camera.moveToPlayerAnimated(
              effectController: EffectController(duration: 1),
              zoom: lastZoom,
            );
          }
        },
      );
    }
  }

  void execMeleeAttack(double attack) {
    stopMove();
    simpleAttackMelee(
      damage: attack,
      animationRight: WizardSpriteSheet.attack,
      size: Vector2.all(250),
    );
  }
}

// Minimal widget to trigger app restart
class _RestartWidget extends StatelessWidget {
  const _RestartWidget();

  @override
  Widget build(BuildContext context) {
    // Defer restart to next frame
    WidgetsBinding.instance.addPostFrameCallback((_) {
      Navigator.of(context).pushAndRemoveUntil(
        MaterialPageRoute(builder: (_) {
          // Import and call the actual app
          return const _RestartRedirect();
        }),
        (route) => false,
      );
    });
    return const SizedBox.shrink();
  }
}

class _RestartRedirect extends StatelessWidget {
  const _RestartRedirect();

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      home: Center(
        child: CircularProgressIndicator(),
      ),
    );
  }
}
