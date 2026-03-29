import 'package:flutter/material.dart';
import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/decorations/crystal/blue_crystal.dart';
import 'package:dungeon_world/shared/decorations/crystal/dark_red_crystal.dart';
import 'package:dungeon_world/shared/decorations/crystal/green_crystal.dart';
import 'package:dungeon_world/shared/decorations/crystal/pink_crystal.dart';
import 'package:dungeon_world/shared/decorations/social_web_box/github_box.dart';
import 'package:dungeon_world/shared/decorations/social_web_box/instagram_box.dart';
import 'package:dungeon_world/shared/decorations/social_web_box/io_box.dart';
import 'package:dungeon_world/shared/decorations/social_web_box/leetcode_box.dart';
import 'package:dungeon_world/shared/decorations/social_web_box/linkedin_box.dart';
import 'package:dungeon_world/shared/npc/ghost.dart';
import 'package:dungeon_world/shared/others/game_state.dart';
import 'package:dungeon_world/shared/others/models/portfolio_model.dart';
import 'package:dungeon_world/shared/worlds/dungeon.dart';
import 'package:dungeon_world/shared/player/player_interface.dart';
import 'package:dungeon_world/shared/player/wizard.dart';
import 'package:flutter/services.dart';

import 'shared/decorations/social_web_box/hackerrank_box.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await GameState().loadHighScore();
  runApp(const DungeonApp());
}

class DungeonApp extends StatelessWidget {
  const DungeonApp({Key? key}) : super(key: key);

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Dungeon World',
      debugShowCheckedModeBanner: false,
      theme: ThemeData.dark().copyWith(
        scaffoldBackgroundColor: Colors.black,
      ),
      home: const StartScreen(),
    );
  }
}

// ============================================================
// START SCREEN
// ============================================================
class StartScreen extends StatefulWidget {
  const StartScreen({Key? key}) : super(key: key);

  @override
  State<StartScreen> createState() => _StartScreenState();
}

class _StartScreenState extends State<StartScreen> with SingleTickerProviderStateMixin {
  final GameState _gameState = GameState();
  late AnimationController _pulseController;

  @override
  void initState() {
    super.initState();
    _pulseController = AnimationController(
      vsync: this,
      duration: const Duration(milliseconds: 1500),
    )..repeat(reverse: true);
  }

  @override
  void dispose() {
    _pulseController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Container(
        decoration: BoxDecoration(
          gradient: LinearGradient(
            begin: Alignment.topCenter,
            end: Alignment.bottomCenter,
            colors: [
              Colors.blueGrey[900]!,
              Colors.black,
              Colors.blueGrey[900]!,
            ],
          ),
        ),
        child: Center(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              // Title
              const Text(
                'DUNGEON WORLD',
                style: TextStyle(
                  color: Colors.amber,
                  fontSize: 48,
                  fontFamily: 'VT323',
                  letterSpacing: 6,
                  shadows: [
                    Shadow(color: Colors.orange, blurRadius: 20),
                    Shadow(color: Colors.deepOrange, blurRadius: 40),
                  ],
                ),
              ),
              const SizedBox(height: 8),
              const Text(
                'Built with Tahsan',
                style: TextStyle(
                  color: Colors.white54,
                  fontSize: 16,
                  fontFamily: 'VT323',
                  letterSpacing: 3,
                ),
              ),
              const SizedBox(height: 50),

              // Start button
              AnimatedBuilder(
                animation: _pulseController,
                builder: (context, child) {
                  return Transform.scale(
                    scale: 1.0 + _pulseController.value * 0.05,
                    child: child,
                  );
                },
                child: _MenuButton(
                  text: 'START GAME',
                  color: Colors.amber,
                  onTap: () => _startGame(context),
                ),
              ),
              const SizedBox(height: 20),

              // Difficulty selector
              _DifficultySelector(
                gameState: _gameState,
                onChanged: () => setState(() {}),
              ),
              const SizedBox(height: 20),

              // High score
              Text(
                'High Score: ${_gameState.highScore}',
                style: const TextStyle(
                  color: Colors.white70,
                  fontSize: 20,
                  fontFamily: 'VT323',
                  letterSpacing: 2,
                ),
              ),
              const SizedBox(height: 10),

              // Sound toggle
              Row(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  const Text(
                    'Sound: ',
                    style: TextStyle(color: Colors.white54, fontSize: 16, fontFamily: 'VT323'),
                  ),
                  GestureDetector(
                    onTap: () {
                      setState(() {
                        _gameState.soundEnabled = !_gameState.soundEnabled;
                        _gameState.saveSoundSetting();
                      });
                    },
                    child: Text(
                      _gameState.soundEnabled ? 'ON' : 'OFF',
                      style: TextStyle(
                        color: _gameState.soundEnabled ? Colors.greenAccent : Colors.redAccent,
                        fontSize: 16,
                        fontFamily: 'VT323',
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                  ),
                ],
              ),
            ],
          ),
        ),
      ),
    );
  }

  void _startGame(BuildContext context) {
    _gameState.reset();
    Navigator.of(context).push(
      MaterialPageRoute(builder: (_) => const GameScreen()),
    );
  }
}

// ============================================================
// DIFFICULTY SELECTOR
// ============================================================
class _DifficultySelector extends StatelessWidget {
  final GameState gameState;
  final VoidCallback onChanged;

  const _DifficultySelector({required this.gameState, required this.onChanged});

  @override
  Widget build(BuildContext context) {
    return Row(
      mainAxisAlignment: MainAxisAlignment.center,
      children: [
        _diffButton('Easy', 0, Colors.greenAccent),
        const SizedBox(width: 12),
        _diffButton('Normal', 1, Colors.amber),
        const SizedBox(width: 12),
        _diffButton('Hard', 2, Colors.redAccent),
      ],
    );
  }

  Widget _diffButton(String label, int value, Color color) {
    bool selected = gameState.difficulty == value;
    return GestureDetector(
      onTap: () {
        gameState.difficulty = value;
        gameState.saveDifficulty();
        onChanged();
      },
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 8),
        decoration: BoxDecoration(
          color: selected ? color.withOpacity(0.3) : Colors.transparent,
          borderRadius: BorderRadius.circular(8),
          border: Border.all(
            color: selected ? color : Colors.white24,
            width: selected ? 2 : 1,
          ),
        ),
        child: Text(
          label,
          style: TextStyle(
            color: selected ? color : Colors.white54,
            fontSize: 16,
            fontFamily: 'VT323',
            fontWeight: selected ? FontWeight.bold : FontWeight.normal,
          ),
        ),
      ),
    );
  }
}

// ============================================================
// MENU BUTTON
// ============================================================
class _MenuButton extends StatelessWidget {
  final String text;
  final Color color;
  final VoidCallback onTap;

  const _MenuButton({required this.text, required this.color, required this.onTap});

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 40, vertical: 14),
        decoration: BoxDecoration(
          border: Border.all(color: color, width: 2),
          borderRadius: BorderRadius.circular(12),
          color: color.withOpacity(0.15),
        ),
        child: Text(
          text,
          style: TextStyle(
            color: color,
            fontSize: 28,
            fontFamily: 'VT323',
            letterSpacing: 4,
          ),
        ),
      ),
    );
  }
}

// ============================================================
// GAME SCREEN
// ============================================================
class GameScreen extends StatefulWidget {
  const GameScreen({Key? key}) : super(key: key);

  @override
  State<GameScreen> createState() => _GameScreenState();
}

class _GameScreenState extends State<GameScreen> {
  bool _paused = false;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Stack(
        children: [
          // Game
          BonfireWidget(
            playerControllers: [
              Joystick(
                directional: JoystickDirectional(
                  spriteBackgroundDirectional: Sprite.load('joystick_background.png'),
                  spriteKnobDirectional: Sprite.load('joystick_knob.png'),
                  size: 100,
                  isFixed: false,
                ),
                actions: [
                  JoystickAction(
                    actionId: PlayerAttackType.attackMelee,
                    sprite: Sprite.load('joystick_attack.png'),
                    alignment: Alignment.bottomRight,
                    size: 80,
                    margin: const EdgeInsets.only(bottom: 50, right: 50),
                  ),
                ],
              ),
              Keyboard(
                config: KeyboardConfig(
                  acceptedKeys: [LogicalKeyboardKey.space],
                ),
              ),
            ],
            debugMode: false,
            player: Wizard(Vector2(2000, 1350)),
            interface: PlayerInterface(),
            cameraConfig: CameraConfig(
              zoom: getZoomFromMaxVisibleTile(context, Dungeon.tileSize, 20),
              speed: 1.5,
            ),
            map: WorldMapByTiled(
              WorldMapReader.fromAsset('dungeon.tmj'),
              forceTileSize: Vector2.all(16),
              objectsBuilder: objectBuilder(),
            ),
            backgroundColor: Colors.blueGrey[900]!,
            lightingColorGame: Colors.black.withOpacity(0.75),
          ),

          // Pause button
          Positioned(
            top: 12,
            left: MediaQuery.of(context).size.width / 2 - 20,
            child: GestureDetector(
              onTap: () => setState(() => _paused = true),
              child: Container(
                padding: const EdgeInsets.all(8),
                decoration: BoxDecoration(
                  color: Colors.black54,
                  borderRadius: BorderRadius.circular(8),
                ),
                child: const Icon(Icons.pause, color: Colors.white70, size: 24),
              ),
            ),
          ),

          // Pause overlay
          if (_paused) _buildPauseOverlay(),
        ],
      ),
    );
  }

  Widget _buildPauseOverlay() {
    return Container(
      color: Colors.black.withOpacity(0.7),
      child: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Text(
              'PAUSED',
              style: TextStyle(
                color: Colors.amber,
                fontSize: 40,
                fontFamily: 'VT323',
                letterSpacing: 6,
              ),
            ),
            const SizedBox(height: 32),
            _MenuButton(
              text: 'RESUME',
              color: Colors.greenAccent,
              onTap: () => setState(() => _paused = false),
            ),
            const SizedBox(height: 16),
            _MenuButton(
              text: 'RESTART',
              color: Colors.amber,
              onTap: () {
                GameState().reset();
                Navigator.of(context).pushReplacement(
                  MaterialPageRoute(builder: (_) => const GameScreen()),
                );
              },
            ),
            const SizedBox(height: 16),
            _MenuButton(
              text: 'QUIT',
              color: Colors.redAccent,
              onTap: () {
                GameState().saveHighScore();
                Navigator.of(context).pushAndRemoveUntil(
                  MaterialPageRoute(builder: (_) => const StartScreen()),
                  (route) => false,
                );
              },
            ),
          ],
        ),
      ),
    );
  }

  Map<String, GameComponent Function(TiledObjectProperties)> objectBuilder() {
    return {
      'ghost': (TiledObjectProperties properties) {
        return Ghost(properties.position);
      },
      'blue_crystal': (TiledObjectProperties properties) {
        return BlueCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'dark_red_crystal': (TiledObjectProperties properties) {
        return DarkRedCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'green_crystal': (TiledObjectProperties properties) {
        return GreenCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'pink_crystal': (TiledObjectProperties properties) {
        return PinkCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'red_crystal': (TiledObjectProperties properties) {
        return PinkCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'violet_crystal': (TiledObjectProperties properties) {
        return PinkCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'yellow_crystal': (TiledObjectProperties properties) {
        return PinkCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'yellow_green_crystal': (TiledObjectProperties properties) {
        return PinkCrystal(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'leetcode': (TiledObjectProperties properties) {
        return LeetCodeBox(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'instagram': (TiledObjectProperties properties) {
        return InstagramBox(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'linkedin': (TiledObjectProperties properties) {
        return LinkedInBox(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'hackerrank': (TiledObjectProperties properties) {
        return HackerRankBox(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'github': (TiledObjectProperties properties) {
        return GithubBox(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
      'io': (TiledObjectProperties properties) {
        return IoBox(
          position: properties.position,
          project: ProjectModel.fromJson(properties.others),
        );
      },
    };
  }
}
