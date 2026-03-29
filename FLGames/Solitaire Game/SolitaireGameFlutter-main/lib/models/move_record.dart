import 'package:flame/components.dart';
import '../game_components/card_for_game.dart';

enum MoveType { stockToWaste, refillStock, cardMove }
enum LocationType { stock, waste, pile, foundation }

class MoveRecord {
  final MoveType type;
  final LocationType? sourceType;
  final int sourceIndex;
  final LocationType? destType;
  final int destIndex;
  final List<Cards> cards;
  final List<Vector2> previousPositions;
  final bool revealedCard; // a face-down card was revealed after this move
  final int scoreChange;

  MoveRecord({
    required this.type,
    this.sourceType,
    this.sourceIndex = -1,
    this.destType,
    this.destIndex = -1,
    this.cards = const [],
    this.previousPositions = const [],
    this.revealedCard = false,
    this.scoreChange = 0,
  });
}
