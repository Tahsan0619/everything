import 'gamer.dart';
import 'dart:math' as math;

const blockShapes = {
  BlockType.I: [
    [1, 1, 1, 1]
  ],
  BlockType.L: [
    [0, 0, 1],
    [1, 1, 1],
  ],
  BlockType.J: [
    [1, 0, 0],
    [1, 1, 1],
  ],
  BlockType.Z: [
    [1, 1, 0],
    [0, 1, 1],
  ],
  BlockType.S: [
    [0, 1, 1],
    [1, 1, 0],
  ],
  BlockType.O: [
    [1, 1],
    [1, 1]
  ],
  BlockType.T: [
    [0, 1, 0],
    [1, 1, 1]
  ]
};

///Initial position when block is created
const startXy = {
  BlockType.I: [3, 0],
  BlockType.L: [4, -1],
  BlockType.J: [4, -1],
  BlockType.Z: [4, -1],
  BlockType.S: [4, -1],
  BlockType.O: [4, -1],
  BlockType.T: [4, -1],
};

///Center point when block rotates
const origin = {
  BlockType.I: [
    [1, -1],
    [-1, 1],
  ],
  BlockType.L: [
    [0, 0]
  ],
  BlockType.J: [
    [0, 0]
  ],
  BlockType.Z: [
    [0, 0]
  ],
  BlockType.S: [
    [0, 0]
  ],
  BlockType.O: [
    [0, 0]
  ],
  BlockType.T: [
    [0, 0],
    [0, 1],
    [1, -1],
    [-1, 0]
  ],
};

/// SRS wall kick offsets for J, L, S, T, Z pieces
/// Map key: "fromState>toState", value: list of (dx, dy) offsets to try
const Map<String, List<List<int>>> wallKickDataJLSTZ = {
  '0>1': [[0, 0], [-1, 0], [-1, -1], [0, 2], [-1, 2]],
  '1>2': [[0, 0], [1, 0], [1, 1], [0, -2], [1, -2]],
  '2>3': [[0, 0], [1, 0], [1, -1], [0, 2], [1, 2]],
  '3>0': [[0, 0], [-1, 0], [-1, 1], [0, -2], [-1, -2]],
};

/// SRS wall kick offsets for I piece
const Map<String, List<List<int>>> wallKickDataI = {
  '0>1': [[0, 0], [-2, 0], [1, 0], [-2, 1], [1, -2]],
  '1>2': [[0, 0], [-1, 0], [2, 0], [-1, -2], [2, 1]],
  '2>3': [[0, 0], [2, 0], [-1, 0], [2, -1], [-1, 2]],
  '3>0': [[0, 0], [1, 0], [-2, 0], [1, 2], [-2, -1]],
};

enum BlockType { I, L, J, Z, S, O, T }

/// Whether the last move on this block was a rotation (for T-spin detection)
enum LastMoveType { none, rotation, translation }

class Block {
  final BlockType type;
  final List<List<int>> shape;
  final List<int> xy;
  final int rotateIndex;
  final LastMoveType lastMove;

  Block(this.type, this.shape, this.xy, this.rotateIndex,
      [this.lastMove = LastMoveType.none]);

  Block fall({int step = 1}) {
    return Block(type, shape, [xy[0], xy[1] + step], rotateIndex,
        LastMoveType.translation);
  }

  Block right() {
    return Block(type, shape, [xy[0] + 1, xy[1]], rotateIndex,
        LastMoveType.translation);
  }

  Block left() {
    return Block(type, shape, [xy[0] - 1, xy[1]], rotateIndex,
        LastMoveType.translation);
  }

  Block clone() {
    return Block(
        type,
        shape.map((row) => List<int>.from(row)).toList(),
        List<int>.from(xy),
        rotateIndex,
        lastMove);
  }

  /// Calculate the ghost (drop shadow) position
  Block ghost(List<List<int>> matrix) {
    Block ghost = this;
    for (int i = 1; i <= gamePadMatrixH; i++) {
      final next = fall(step: i);
      if (!next.isValidInMatrix(matrix)) {
        ghost = fall(step: i - 1);
        break;
      }
    }
    return ghost;
  }

  Block _rotateShape() {
    List<List<int>> result =
        List.filled(shape[0].length, const [], growable: false);
    for (int row = 0; row < shape.length; row++) {
      for (int col = 0; col < shape[row].length; col++) {
        if (result[col].isEmpty) {
          result[col] = List.filled(shape.length, 0, growable: false);
        }
        result[col][row] = shape[shape.length - 1 - row][col];
      }
    }
    return Block(type, result, List<int>.from(xy), rotateIndex,
        LastMoveType.rotation);
  }

  /// Rotate with SRS wall kick support
  Block? rotateWithKick(List<List<int>> matrix) {
    if (type == BlockType.O) return null; // O doesn't rotate

    final rotated = _rotateShape();
    final fromState = rotateIndex;
    final toState =
        rotateIndex + 1 >= origin[type]!.length ? 0 : rotateIndex + 1;
    final key = '$fromState>$toState';

    final kickData =
        type == BlockType.I ? wallKickDataI : wallKickDataJLSTZ;
    final offsets = kickData[key];

    if (offsets != null) {
      for (final offset in offsets) {
        final kicked = Block(
            type,
            rotated.shape,
            [rotated.xy[0] + offset[0], rotated.xy[1] + offset[1]],
            toState,
            LastMoveType.rotation);
        if (kicked.isValidInMatrix(matrix)) {
          return kicked;
        }
      }
    }

    // Fallback to old rotation if no kick data
    final basic = rotate();
    if (basic.isValidInMatrix(matrix)) return basic;
    return null;
  }

  Block rotate() {
    List<List<int>> result =
        List.filled(shape[0].length, const [], growable: false);
    for (int row = 0; row < shape.length; row++) {
      for (int col = 0; col < shape[row].length; col++) {
        if (result[col].isEmpty) {
          result[col] = List.filled(shape.length, 0, growable: false);
        }
        result[col][row] = shape[shape.length - 1 - row][col];
      }
    }
    final nextXy = [
      xy[0] + origin[type]![rotateIndex][0],
      xy[1] + origin[type]![rotateIndex][1]
    ];
    final nextRotateIndex =
        rotateIndex + 1 >= origin[type]!.length ? 0 : rotateIndex + 1;

    return Block(type, result, nextXy, nextRotateIndex, LastMoveType.rotation);
  }

  /// T-Spin detection: check if 3+ corners of T-block bounding box are filled
  bool isTSpin(List<List<int>> matrix) {
    if (type != BlockType.T) return false;
    if (lastMove != LastMoveType.rotation) return false;

    // Check 4 corners around the T-block center
    // T-block center is at (xy[0]+1, xy[1]+1) in most rotations
    final cx = xy[0] + 1;
    final cy = xy[1] + 1;
    final corners = [
      [cx - 1, cy - 1],
      [cx + 1, cy - 1],
      [cx - 1, cy + 1],
      [cx + 1, cy + 1],
    ];

    int filledCorners = 0;
    for (final c in corners) {
      final x = c[0];
      final y = c[1];
      if (x < 0 || x >= gamePadMatrixW || y < 0 || y >= gamePadMatrixH) {
        filledCorners++; // Walls/floor count as filled
      } else if (matrix[y][x] == 1) {
        filledCorners++;
      }
    }
    return filledCorners >= 3;
  }

  bool isValidInMatrix(List<List<int>> matrix) {
    if (xy[1] + shape.length > gamePadMatrixH ||
        xy[0] < 0 ||
        xy[0] + shape[0].length > gamePadMatrixW) {
      return false;
    }
    for (var i = 0; i < matrix.length; i++) {
      final line = matrix[i];
      for (var j = 0; j < line.length; j++) {
        if (line[j] == 1 && get(j, i) == 1) {
          return false;
        }
      }
    }
    return true;
  }

  ///return null if do not show at [x][y]
  ///return 1 if show at [x,y]
  int? get(int x, int y) {
    x -= xy[0];
    y -= xy[1];
    if (x < 0 || x >= shape[0].length || y < 0 || y >= shape.length) {
      return null;
    }
    return shape[y][x] == 1 ? 1 : null;
  }

  static Block fromType(BlockType type) {
    final shape = blockShapes[type];
    return Block(type, shape!, startXy[type]!, 0);
  }

  static Block getRandom() {
    final i = math.Random().nextInt(BlockType.values.length);
    return fromType(BlockType.values[i]);
  }
}
