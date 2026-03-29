import 'package:flutter/material.dart';
import 'package:tetris/material/briks.dart';
import 'package:tetris/material/images.dart';
import 'package:tetris/gamer/gamer.dart';

const playerPanelPadding = 6;

Size getBrikSizeForScreenWidth(double width) {
  return Size.square((width - playerPanelPadding) / gamePadMatrixW);
}

///the matrix of player content
class PlayerPanel extends StatelessWidget {
  //the size of player panel
  final Size size;

  PlayerPanel({
    super.key,
    required double width,
  })  : assert(width != 0),
        size = Size(width, width * 2);

  @override
  Widget build(BuildContext context) {
    debugPrint("size : $size");
    return SizedBox.fromSize(
      size: size,
      child: Container(
        padding: const EdgeInsets.all(2),
        decoration: BoxDecoration(
          border: Border.all(color: Colors.black),
        ),
        child: Stack(
          children: <Widget>[
            _PlayerPad(),
            _GameUninitialized(),
            _ClearTypeOverlay(),
          ],
        ),
      ),
    );
  }
}

class _PlayerPad extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return Column(
      children: GameState.of(context).data.map((list) {
        return Row(
          children: list.map((b) {
            return b == 1
                ? const Brick.normal()
                : b == 2
                    ? const Brick.highlight()
                    : b == 3
                        ? const Brick.ghost()
                        : const Brick.empty();
          }).toList(),
        );
      }).toList(),
    );
  }
}

class _ClearTypeOverlay extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final state = GameState.of(context);
    if (state.lastClearType == ClearType.none) return const SizedBox.shrink();

    String label;
    Color color;
    switch (state.lastClearType) {
      case ClearType.single:
        label = 'SINGLE';
        color = Colors.white;
        break;
      case ClearType.double_:
        label = 'DOUBLE';
        color = Colors.lightBlue;
        break;
      case ClearType.triple:
        label = 'TRIPLE';
        color = Colors.orange;
        break;
      case ClearType.tetris:
        label = 'TETRIS!';
        color = Colors.redAccent;
        break;
      case ClearType.tSpin:
        label = 'T-SPIN';
        color = Colors.purple;
        break;
      case ClearType.tSpinSingle:
        label = 'T-SPIN SINGLE';
        color = Colors.purple;
        break;
      case ClearType.tSpinDouble:
        label = 'T-SPIN DOUBLE';
        color = Colors.purpleAccent;
        break;
      case ClearType.tSpinTriple:
        label = 'T-SPIN TRIPLE';
        color = Colors.deepPurple;
        break;
      case ClearType.none:
        return const SizedBox.shrink();
    }

    final combo = state.comboCount;

    return Center(
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 6),
        decoration: BoxDecoration(
          color: Colors.black54,
          borderRadius: BorderRadius.circular(8),
        ),
        child: Column(
          mainAxisSize: MainAxisSize.min,
          children: [
            Text(label,
                style: TextStyle(
                    color: color,
                    fontSize: 16,
                    fontWeight: FontWeight.bold)),
            if (combo > 0)
              Text('COMBO x$combo',
                  style: const TextStyle(
                      color: Colors.yellowAccent,
                      fontSize: 14,
                      fontWeight: FontWeight.bold)),
          ],
        ),
      ),
    );
  }
}

class _GameUninitialized extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final state = GameState.of(context);
    if (state.states == GameStates.none && !state.gameCompleted) {
      return const Center(
        child: Column(
          mainAxisSize: MainAxisSize.min,
          children: <Widget>[
            IconDragon(animate: true),
            SizedBox(height: 16),
            Text(
              "tetrix",
              style: TextStyle(fontSize: 20),
            ),
          ],
        ),
      );
    } else if (state.gameCompleted) {
      return Center(
        child: Container(
          padding: const EdgeInsets.all(16),
          decoration: BoxDecoration(
            color: Colors.black87,
            borderRadius: BorderRadius.circular(12),
          ),
          child: Column(
            mainAxisSize: MainAxisSize.min,
            children: [
              Text(
                state.gameMode == GameMode.sprint
                    ? 'SPRINT COMPLETE!'
                    : 'TIME UP!',
                style: const TextStyle(
                    color: Colors.white,
                    fontSize: 18,
                    fontWeight: FontWeight.bold),
              ),
              const SizedBox(height: 8),
              Text(
                state.gameMode == GameMode.sprint
                    ? 'Time: ${state.elapsedSeconds}s'
                    : 'Score: ${state.points}',
                style: const TextStyle(color: Colors.white70, fontSize: 14),
              ),
              if (state.isNewBest)
                const Padding(
                  padding: EdgeInsets.only(top: 4),
                  child: Text('NEW BEST!',
                      style: TextStyle(
                          color: Colors.yellowAccent,
                          fontSize: 16,
                          fontWeight: FontWeight.bold)),
                ),
              const SizedBox(height: 8),
              const Text('Press DROP to play again',
                  style: TextStyle(color: Colors.white54, fontSize: 12)),
            ],
          ),
        ),
      );
    } else {
      return const SizedBox.shrink();
    }
  }
}
