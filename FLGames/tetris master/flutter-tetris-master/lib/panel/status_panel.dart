import 'dart:async';

import 'package:flutter/material.dart';
import 'package:tetris/gamer/block.dart';
import 'package:tetris/gamer/gamer.dart';
import 'package:tetris/generated/l10n.dart';
import 'package:tetris/material/briks.dart';
import 'package:tetris/material/images.dart';

class StatusPanel extends StatelessWidget {
  const StatusPanel({super.key});

  @override
  Widget build(BuildContext context) {
    final state = GameState.of(context);
    return Container(
      padding: const EdgeInsets.all(8),
      child: state.showStats ? _StatsOverlay() : _MainStatus(),
    );
  }
}

class _MainStatus extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final state = GameState.of(context);
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: <Widget>[
        _GameModeIndicator(),
        const SizedBox(height: 6),
        if (state.gameMode == GameMode.sprint) ...[
          const Text('Lines Left',
              style: TextStyle(fontWeight: FontWeight.bold, fontSize: 11)),
          const SizedBox(height: 2),
          Number(number: state.sprintLinesLeft),
          const SizedBox(height: 4),
          const Text('Time',
              style: TextStyle(fontWeight: FontWeight.bold, fontSize: 11)),
          const SizedBox(height: 2),
          _ElapsedTime(),
          const SizedBox(height: 6),
        ] else if (state.gameMode == GameMode.ultra) ...[
          const Text('Time Left',
              style: TextStyle(fontWeight: FontWeight.bold, fontSize: 11)),
          const SizedBox(height: 2),
          Number(number: state.ultraSecondsLeft),
          const SizedBox(height: 6),
        ],
        Text(S.of(context).points,
            style: const TextStyle(fontWeight: FontWeight.bold)),
        const SizedBox(height: 4),
        Number(number: state.points),
        const SizedBox(height: 6),
        Text(S.of(context).cleans,
            style: const TextStyle(fontWeight: FontWeight.bold)),
        const SizedBox(height: 4),
        Number(number: state.cleared),
        const SizedBox(height: 6),
        Text(S.of(context).level,
            style: const TextStyle(fontWeight: FontWeight.bold)),
        const SizedBox(height: 4),
        Number(number: state.level),
        const SizedBox(height: 6),
        Text(S.of(context).next,
            style: const TextStyle(fontWeight: FontWeight.bold)),
        const SizedBox(height: 4),
        _NextBlock(),
        const SizedBox(height: 6),
        const Text('Hold', style: TextStyle(fontWeight: FontWeight.bold)),
        const SizedBox(height: 4),
        _HoldBlock(),
        const Spacer(),
        _GameStatus(),
      ],
    );
  }
}

class _GameModeIndicator extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final state = GameState.of(context);
    String label;
    switch (state.gameMode) {
      case GameMode.marathon:
        label = 'MARATHON';
        break;
      case GameMode.sprint:
        label = 'SPRINT 40';
        break;
      case GameMode.ultra:
        label = 'ULTRA 2:00';
        break;
    }
    return Container(
      padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 2),
      decoration: BoxDecoration(
        color: Colors.black12,
        borderRadius: BorderRadius.circular(4),
      ),
      child: Text(label,
          style: const TextStyle(
              fontSize: 10, fontWeight: FontWeight.bold, letterSpacing: 1)),
    );
  }
}

class _ElapsedTime extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final seconds = GameState.of(context).elapsedSeconds;
    final m = seconds ~/ 60;
    final s = seconds % 60;
    return Text('${m.toString().padLeft(2, '0')}:${s.toString().padLeft(2, '0')}',
        style: const TextStyle(fontFamily: 'Courier', fontSize: 14));
  }
}

class _NextBlock extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    List<List<int>> data = [List.filled(4, 0), List.filled(4, 0)];
    final next = blockShapes[GameState.of(context).next.type]!;
    for (int i = 0; i < next.length; i++) {
      for (int j = 0; j < next[i].length; j++) {
        data[i][j] = next[i][j];
      }
    }
    return Column(
      children: data.map((list) {
        return Row(
          children: list.map((b) {
            return b == 1 ? const Brick.normal() : const Brick.empty();
          }).toList(),
        );
      }).toList(),
    );
  }
}

class _HoldBlock extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final hold = GameState.of(context).hold;
    List<List<int>> data = [List.filled(4, 0), List.filled(4, 0)];
    if (hold != null) {
      final shape = blockShapes[hold.type]!;
      for (int i = 0; i < shape.length; i++) {
        for (int j = 0; j < shape[i].length; j++) {
          data[i][j] = shape[i][j];
        }
      }
    }
    return Column(
      children: data.map((list) {
        return Row(
          children: list.map((b) {
            return b == 1 ? const Brick.normal() : const Brick.empty();
          }).toList(),
        );
      }).toList(),
    );
  }
}

class _StatsOverlay extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final stats = GameState.of(context).stats;
    if (stats == null) {
      return const Center(child: Text('No stats'));
    }
    return SingleChildScrollView(
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          const Text('STATS',
              style: TextStyle(fontWeight: FontWeight.bold, fontSize: 14)),
          const SizedBox(height: 8),
          _statRow('Best Marathon', '${stats.bestScoreMarathon}'),
          _statRow(
              'Best Sprint',
              stats.bestSprintTimeMs > 0
                  ? '${(stats.bestSprintTimeMs / 1000).toStringAsFixed(1)}s'
                  : '--'),
          _statRow('Best Ultra', '${stats.bestScoreUltra}'),
          const Divider(),
          _statRow('Games', '${stats.totalGamesPlayed}'),
          _statRow('Lines', '${stats.totalLinesCleared}'),
          _statRow('Pieces', '${stats.totalPiecesPlaced}'),
          _statRow('Tetrises', '${stats.totalTetris}'),
          _statRow('T-Spins', '${stats.totalTSpins}'),
          _statRow('Best Combo', '${stats.bestCombo}'),
        ],
      ),
    );
  }
}

Widget _statRow(String label, String value) {
  return Padding(
    padding: const EdgeInsets.symmetric(vertical: 1),
    child: Row(
      mainAxisAlignment: MainAxisAlignment.spaceBetween,
      children: [
        Flexible(
            child: Text(label,
                style: const TextStyle(fontSize: 10),
                overflow: TextOverflow.ellipsis)),
        Text(value,
            style: const TextStyle(fontSize: 10, fontWeight: FontWeight.bold)),
      ],
    ),
  );
}

class _GameStatus extends StatefulWidget {
  @override
  _GameStatusState createState() {
    return _GameStatusState();
  }
}

class _GameStatusState extends State<_GameStatus> {
  Timer? _timer;
  bool _colonEnable = true;
  int _minute = 0;
  int _hour = 0;

  @override
  void initState() {
    super.initState();
    _timer = Timer.periodic(const Duration(seconds: 1), (timer) {
      final now = DateTime.now();
      setState(() {
        _colonEnable = !_colonEnable;
        _minute = now.minute;
        _hour = now.hour;
      });
    });
  }

  @override
  void dispose() {
    _timer?.cancel();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Row(
      children: <Widget>[
        IconSound(enable: GameState.of(context).muted),
        const SizedBox(width: 4),
        IconPause(enable: GameState.of(context).states == GameStates.paused),
        const Spacer(),
        Number(number: _hour, length: 2, padWithZero: true),
        IconColon(enable: _colonEnable),
        Number(number: _minute, length: 2, padWithZero: true),
      ],
    );
  }
}
