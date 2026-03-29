import 'dart:async';
import 'dart:math';

import 'package:flame/components.dart';
import 'package:flame/flame.dart';
import 'package:flame/game.dart';
import 'package:flame/input.dart';
import 'package:flutter/material.dart';
import 'package:solitaire_game/game_components/background_main.dart';
import 'package:solitaire_game/game_components/clickable_view.dart';
import 'package:solitaire_game/game_components/alert_game_won.dart';
import 'package:solitaire_game/models/move_record.dart';

import 'game_components/game_components.dart';

const kDebugMode = false;

void main() {
  WidgetsFlutterBinding.ensureInitialized();

  Flame.device.setLandscape();

  var game = CardsGame();
  runApp(GameWidget(game: game));
}

/// HUD bar height at bottom of the screen
const double hudBarHeight = 32;

class CardsGame extends FlameGame with HasCollisionDetection {
  static double cardWidth = 90;
  static double cardHeight = 160;
  static double cardGap = 15;
  static double cardRadius = 5;
  static late final Vector2 cardSize;
  static late final Vector2 buttonSize;

  List<CardDetail> allCards = [];
  List<Cards> stockCards = [];
  List<Cards> wasteCards = [];

  late List<Pile> piles;
  late List<Foundation> foundations;

  static double minHeightToAttachCardToPile = 70;

  double gapInVerticalCards = 40;

  // ===== ENHANCEMENT: Game State =====
  int score = 0;
  int moveCount = 0;
  double elapsedTime = 0.0;
  bool gameActive = false;
  bool gameWon = false;
  int stockCycles = 0;
  bool drawThreeMode = false;
  List<MoveRecord> moveHistory = [];

  // Hint state
  Cards? hintSourceCard;
  double hintTimer = 0;

  // Auto-complete
  bool autoCompleting = false;

  Vector2 positionForStockCards() => Vector2(cardGap, cardGap);

  Vector2 positionForWasteCards() => Vector2(cardGap * 2 + cardWidth, cardGap);

  // Text painting for HUD
  final _hudPaint = TextPainter(textDirection: TextDirection.ltr);
  final _hudStyle = const TextStyle(
      color: Colors.white, fontSize: 13, fontWeight: FontWeight.bold);

  @override
  Future<void>? onLoad() async {
    cardWidth = size.toRect().size.height * .2;
    cardHeight = cardWidth / 0.71;
    cardSize = Vector2(cardWidth, cardHeight);
    buttonSize = Vector2(30, 30);
    gapInVerticalCards = size.toRect().size.height * .03;

    await Flame.images.load('cards-sprites.png');
    await Flame.images.load('reload.png');

    initiateGame();
  }

  @override
  void update(double dt) {
    super.update(dt);
    if (gameActive && !gameWon) {
      elapsedTime += dt;
    }
    if (hintTimer > 0) {
      hintTimer -= dt;
      if (hintTimer <= 0) {
        hintSourceCard?.isHinted = false;
        hintSourceCard = null;
      }
    }
  }

  @override
  void render(Canvas canvas) {
    super.render(canvas);
    _renderHUD(canvas);
  }

  void _renderHUD(Canvas canvas) {
    final screenW = size.x;
    final screenH = size.y;

    // Background bar at bottom
    final bgPaint = Paint()..color = const Color(0xCC1A1A1A);
    canvas.drawRect(
        Rect.fromLTWH(0, screenH - hudBarHeight, screenW, hudBarHeight),
        bgPaint);

    final y = screenH - hudBarHeight + 9;
    _drawHudText(canvas, 'Score: $score', 16, y);
    _drawHudText(canvas, 'Moves: $moveCount', screenW * 0.22, y);

    int secs = elapsedTime.toInt();
    final timeStr =
        '${(secs ~/ 60).toString().padLeft(2, '0')}:${(secs % 60).toString().padLeft(2, '0')}';
    _drawHudText(canvas, timeStr, screenW * 0.42, y);
    _drawHudText(
        canvas, drawThreeMode ? 'Draw 3' : 'Draw 1', screenW * 0.56, y);

    // Stock cycles indicator
    _drawHudText(canvas, 'Cycles: $stockCycles', screenW * 0.70, y);

    // Undo indicator
    _drawHudText(
        canvas,
        moveHistory.isNotEmpty ? 'Undo: ${moveHistory.length}' : '',
        screenW * 0.85,
        y);
  }

  void _drawHudText(Canvas canvas, String text, double x, double y) {
    _hudPaint.text = TextSpan(text: text, style: _hudStyle);
    _hudPaint.layout();
    _hudPaint.paint(canvas, Offset(x, y));
  }

  void _generateCards() {
    for (int suit = 0; suit < 4; suit++) {
      for (int rank = 1; rank <= 13; rank++) {
        CardDetail card = CardDetail(rank, suit);
        allCards.add(card);
      }
    }
  }

  void moveFromStockToWaste(Cards card) {
    if (!gameActive) {
      gameActive = true;
    }

    if (drawThreeMode) {
      _moveFromStockToWasteDrawThree();
      return;
    }

    final prevPos = card.position.clone();
    card.position = positionForWasteCards();
    card.onTap = null;
    card.isDraggable = true;
    card.setFaceUp(true);

    stockCards.remove(card);
    wasteCards.add(card);

    card.removeFromParent();
    add(card);

    moveHistory.add(MoveRecord(
      type: MoveType.stockToWaste,
      cards: [card],
      previousPositions: [prevPos],
    ));
  }

  void _moveFromStockToWasteDrawThree() {
    List<Cards> moved = [];
    List<Vector2> prevPositions = [];
    int count = min(3, stockCards.length);

    for (int i = 0; i < count; i++) {
      final card = stockCards.last;
      prevPositions.add(card.position.clone());
      card.onTap = null;
      card.setFaceUp(true);
      stockCards.remove(card);
      wasteCards.add(card);
      card.removeFromParent();
      add(card);
      moved.add(card);
    }

    _layoutWasteCardsDrawThree();

    moveHistory.add(MoveRecord(
      type: MoveType.stockToWaste,
      cards: moved,
      previousPositions: prevPositions,
    ));
  }

  void _layoutWasteCardsDrawThree() {
    // Show up to 3 top waste cards fanned
    for (var card in wasteCards) {
      card.isDraggable = false;
      card.position = positionForWasteCards();
    }
    int showCount = min(3, wasteCards.length);
    for (int i = 0; i < showCount; i++) {
      final card = wasteCards[wasteCards.length - showCount + i];
      card.position =
          Vector2(positionForWasteCards().x + i * 18, positionForWasteCards().y);
      card.removeFromParent();
      add(card);
    }
    // Only top card is draggable
    if (wasteCards.isNotEmpty) {
      wasteCards.last.isDraggable = true;
    }
  }

  void _addCardsToStockContainer(List<CardDetail> cardDetails) {
    for (var cardDetail in cardDetails) {
      Cards card = _createCardsByDetail(cardDetail);
      card.position = positionForStockCards();
      card.setFaceUp(false);
      card.isDraggable = false;
      card.onTap = () {
        moveFromStockToWaste(card);
      };

      stockCards.add(card);
      add(card);
    }
  }

  void _moveCardsBackToStock() {
    if (wasteCards.isEmpty) return;

    stockCycles++;
    // Penalty for stock cycles beyond the first
    if (stockCycles > 1) {
      _addScore(-20);
    }

    moveHistory.add(MoveRecord(
      type: MoveType.refillStock,
      cards: List.from(wasteCards),
      previousPositions:
          wasteCards.map((c) => c.position.clone()).toList(),
    ));

    for (var card in wasteCards.reversed) {
      card.position = positionForStockCards();
      card.setFaceUp(false);
      card.isDraggable = false;
      card.onTap = () {
        moveFromStockToWaste(card);
      };

      stockCards.add(card);
      card.removeFromParent();
      add(card);
    }

    wasteCards.clear();
  }

  void _addButtonToRefillStock() {
    final btnX = positionForWasteCards().x + cardWidth + cardGap;
    add(
      ButtonComponent(
        button: RefillButton(),
        size: Vector2(30, 30),
        onPressed: () {
          _moveCardsBackToStock();
        },
        position: Vector2(btnX, positionForWasteCards().y),
      ),
    );

    // Undo button
    add(
      ButtonComponent(
        button: _IconButton(icon: Icons.undo, color: const Color(0xffdbaf58)),
        size: Vector2(30, 30),
        onPressed: undo,
        position: Vector2(btnX, positionForWasteCards().y + 36),
      ),
    );

    // Hint button
    add(
      ButtonComponent(
        button:
            _IconButton(icon: Icons.lightbulb_outline, color: Colors.yellow),
        size: Vector2(30, 30),
        onPressed: showHint,
        position: Vector2(btnX, positionForWasteCards().y + 72),
      ),
    );

    // Mode toggle button (Draw 1/3)
    add(
      ButtonComponent(
        button: _IconButton(icon: Icons.style, color: Colors.lightBlue),
        size: Vector2(30, 30),
        onPressed: _toggleDrawMode,
        position: Vector2(btnX, positionForWasteCards().y + 108),
      ),
    );
  }

  void _toggleDrawMode() {
    if (gameActive) return; // Can only toggle before game starts
    drawThreeMode = !drawThreeMode;
  }

  // ===== SCORING =====
  void _addScore(int points) {
    score += points;
    if (score < 0) score = 0;
  }

  // ===== UNDO =====
  void undo() {
    if (moveHistory.isEmpty || autoCompleting) return;

    final move = moveHistory.removeLast();
    _addScore(-5); // Undo penalty

    switch (move.type) {
      case MoveType.stockToWaste:
        // Put cards back to stock
        for (int i = move.cards.length - 1; i >= 0; i--) {
          final card = move.cards[i];
          wasteCards.remove(card);
          card.position = positionForStockCards();
          card.setFaceUp(false);
          card.isDraggable = false;
          card.onTap = () {
            moveFromStockToWaste(card);
          };
          stockCards.add(card);
          card.removeFromParent();
          add(card);
        }
        if (drawThreeMode) {
          _layoutWasteCardsDrawThree();
        }
        break;

      case MoveType.refillStock:
        // Move all cards from stock back to waste
        final toRestore = List<Cards>.from(move.cards);
        for (var card in stockCards.toList()) {
          if (toRestore.contains(card)) {
            stockCards.remove(card);
          }
        }
        wasteCards.clear();
        for (int i = 0; i < toRestore.length; i++) {
          final card = toRestore[i];
          card.setFaceUp(true);
          card.isDraggable = false;
          card.onTap = null;
          card.position = positionForWasteCards();
          wasteCards.add(card);
          card.removeFromParent();
          add(card);
        }
        if (wasteCards.isNotEmpty) {
          wasteCards.last.isDraggable = true;
        }
        if (drawThreeMode) {
          _layoutWasteCardsDrawThree();
        }
        stockCycles--;
        if (move.scoreChange != 0) {
          _addScore(-move.scoreChange);
        }
        break;

      case MoveType.cardMove:
        // Move cards back to previous positions
        for (int i = 0; i < move.cards.length; i++) {
          final card = move.cards[i];
          // Remove from current location
          for (var pile in piles) {
            pile.cards.remove(card);
          }
          for (var f in foundations) {
            f.cards.remove(card);
          }

          card.position = move.previousPositions[i];
        }

        // Restore to source
        if (move.sourceType == LocationType.waste) {
          for (var card in move.cards) {
            wasteCards.add(card);
            card.isDraggable = (card == move.cards.last);
            card.position = positionForWasteCards();
          }
          if (drawThreeMode) _layoutWasteCardsDrawThree();
        } else if (move.sourceType == LocationType.pile) {
          final pile = piles[move.sourceIndex];
          for (var card in move.cards) {
            pile.cards.add(card);
            card.isDraggable = true;
            _setupPileCardDragStart(card, pile);
          }
        } else if (move.sourceType == LocationType.foundation) {
          final f = foundations[move.sourceIndex];
          for (var card in move.cards) {
            f.cards.add(card);
            card.isDraggable = false;
          }
        }

        // If a card was revealed, un-reveal it
        if (move.revealedCard && move.sourceType == LocationType.pile) {
          final pile = piles[move.sourceIndex];
          if (pile.cards.isNotEmpty) {
            pile.cards.last.setFaceUp(false);
          }
        }

        _addScore(-move.scoreChange);
        moveCount--;
        break;
    }
  }

  // ===== HINT SYSTEM =====
  void showHint() {
    if (autoCompleting) return;
    _addScore(-10);

    // Check waste card first
    if (wasteCards.isNotEmpty) {
      final card = wasteCards.last;
      for (var f in foundations) {
        if (_canBeAttachedToFoundationBySequence(f, card)) {
          _highlightHint(card);
          return;
        }
      }
      for (var p in piles) {
        if (_canBeAttachedToPileBySequence(p, card)) {
          _highlightHint(card);
          return;
        }
      }
    }

    // Check pile cards
    for (var pile in piles) {
      for (var card in pile.cards) {
        if (!card.isFaceUp) continue;
        for (var f in foundations) {
          if (_canBeAttachedToFoundationBySequence(f, card)) {
            _highlightHint(card);
            return;
          }
        }
        for (var p in piles) {
          if (p == pile) continue;
          if (_canBeAttachedToPileBySequence(p, card)) {
            _highlightHint(card);
            return;
          }
        }
      }
    }
  }

  void _highlightHint(Cards card) {
    hintSourceCard?.isHinted = false;
    card.isHinted = true;
    hintSourceCard = card;
    hintTimer = 2.0;
  }

  // ===== AUTO-COMPLETE =====
  void _checkAutoComplete() {
    if (autoCompleting) return;
    // Check if all pile cards are face-up and stock is empty
    if (stockCards.isNotEmpty || wasteCards.isNotEmpty) return;
    for (var pile in piles) {
      for (var card in pile.cards) {
        if (!card.isFaceUp) return;
      }
    }
    // All cards are face-up — auto-complete!
    _runAutoComplete();
  }

  Future<void> _runAutoComplete() async {
    autoCompleting = true;
    bool moved = true;
    while (moved) {
      moved = false;
      for (var pile in piles) {
        if (pile.cards.isEmpty) continue;
        final card = pile.cards.last;
        for (var f in foundations) {
          if (_canBeAttachedToFoundationBySequence(f, card)) {
            pile.cards.remove(card);
            card.position = Vector2(f.position.x, f.position.y);
            card.isDraggable = false;
            f.cards.add(card);
            card.removeFromParent();
            add(card);
            _addScore(10);
            moveCount++;
            moved = true;
            await Future.delayed(const Duration(milliseconds: 80));
            break;
          }
        }
        if (moved) break;
      }
    }
    autoCompleting = false;
    _checkIfWon();
  }

  // ===== DOUBLE-TAP TO FOUNDATION =====
  void tryAutoMoveToFoundation(Cards card) {
    for (var f in foundations) {
      if (_canBeAttachedToFoundationBySequence(f, card)) {
        // Determine source for move record
        LocationType srcType = LocationType.waste;
        int srcIdx = -1;
        final prevPos = card.position.clone();

        if (wasteCards.contains(card)) {
          srcType = LocationType.waste;
        } else {
          for (int i = 0; i < piles.length; i++) {
            if (piles[i].cards.contains(card)) {
              srcType = LocationType.pile;
              srcIdx = i;
              break;
            }
          }
        }

        removeCardFromItsParentListHolder(card);
        card.position = Vector2(f.position.x, f.position.y);
        card.isDraggable = false;
        card.onCardDragStart = null;
        f.cards.add(card);
        card.removeFromParent();
        add(card);

        int pts = (srcType == LocationType.waste) ? 10 : 10;
        _addScore(pts);
        moveCount++;

        bool revealed = _faceUpLastCardsOfPiles();

        moveHistory.add(MoveRecord(
          type: MoveType.cardMove,
          sourceType: srcType,
          sourceIndex: srcIdx,
          destType: LocationType.foundation,
          destIndex: foundations.indexOf(f),
          cards: [card],
          previousPositions: [prevPos],
          revealedCard: revealed,
          scoreChange: pts,
        ));

        _checkIfWon();
        _checkAutoComplete();
        return;
      }
    }
  }

  Pile? canAttachToPile(Cards card) {
    Pile? nearestPile;

    double x1 = card.x;
    double y1 = card.y;

    for (Pile pile in piles) {
      nearestPile ??= pile;
      double nearestDifference = _abs(nearestPile.x - x1);
      double currentDifference = _abs(pile.x - x1);

      if (nearestDifference > currentDifference) {
        nearestPile = pile;
      }
    }

    if (nearestPile != null) {
      double verticalDiff = 0;
      if (nearestPile.cards.isNotEmpty) {
        verticalDiff = _abs(nearestPile.cards.last.y - y1);
      } else {
        verticalDiff = _abs((nearestPile.position.y) - y1);
      }
      if (verticalDiff > minHeightToAttachCardToPile) {
        return null;
      }
    }
    if (!_canBeAttachedToPileBySequence(nearestPile!, card)) {
      return null;
    }

    return nearestPile;
  }

  Foundation? canAttachToFoundation(Cards card) {
    Foundation? nearestFoundation;

    double x1 = card.x;
    double y1 = card.y;

    for (Foundation foundation in foundations) {
      nearestFoundation ??= foundation;
      double nearestDifference = _abs(nearestFoundation.x - x1);
      double currentDifference = _abs(foundation.x - x1);

      if (nearestDifference > currentDifference) {
        nearestFoundation = foundation;
      }
    }

    if (nearestFoundation != null) {
      double verticalDiff = 0;
      if (nearestFoundation.cards.isNotEmpty) {
        verticalDiff = _abs(nearestFoundation.cards.last.y - y1);
      } else {
        verticalDiff = _abs((nearestFoundation.position.y) - y1);
      }
      if (verticalDiff > minHeightToAttachCardToPile) {
        return null;
      }
    }
    if (!_canBeAttachedToFoundationBySequence(nearestFoundation!, card)) {
      return null;
    }

    return nearestFoundation;
  }

  double _abs(double value) {
    return value < 0 ? -value : value;
  }

  void _setupPileCardDragStart(Cards card, Pile pile) {
    card.onCardDragStart = () {
      card.otherCards = [];
      bool found = false;
      for (var cardInPile in pile.cards) {
        if (found) {
          card.otherCards.add(cardInPile);
        }
        if (cardInPile == card) {
          found = true;
        }
      }
    };
  }

  void attachCardToPile(Pile pile, Cards cardToAdd) {
    // Determine source for scoring
    LocationType srcType = LocationType.pile;
    int srcIdx = -1;
    int scoreAwarded = 0;
    final prevPositions = <Vector2>[];

    if (wasteCards.contains(cardToAdd)) {
      srcType = LocationType.waste;
      scoreAwarded = 5; // Waste → Pile
    } else {
      for (int i = 0; i < foundations.length; i++) {
        if (foundations[i].cards.contains(cardToAdd)) {
          srcType = LocationType.foundation;
          srcIdx = i;
          scoreAwarded = -15; // Foundation → Pile (penalty)
          break;
        }
      }
      if (srcType == LocationType.pile) {
        for (int i = 0; i < piles.length; i++) {
          if (piles[i].cards.contains(cardToAdd)) {
            srcIdx = i;
            break;
          }
        }
      }
    }

    List<Cards> cardsToAdd = [];
    cardsToAdd.add(cardToAdd);
    cardsToAdd.addAll(cardToAdd.otherCards);

    for (var c in cardsToAdd) {
      prevPositions.add(c.position.clone());
    }

    int fromLength = pile.cards.length;

    if (pile.cards.contains(cardToAdd)) {
      int indexAtPile = pile.cards.indexOf(cardToAdd);
      fromLength = indexAtPile;
    }

    for (var card in cardsToAdd) {
      removeCardFromItsParentListHolder(card);
      card.position = Vector2(
          pile.position.x, pile.position.y + (fromLength * gapInVerticalCards));

      card.isDraggable = true;
      _setupPileCardDragStart(card, pile);
      pile.cards.add(card);
      fromLength++;
    }

    if (scoreAwarded != 0) {
      _addScore(scoreAwarded);
    }

    if (!gameActive) gameActive = true;
    moveCount++;
    bool revealed = _faceUpLastCardsOfPiles();

    moveHistory.add(MoveRecord(
      type: MoveType.cardMove,
      sourceType: srcType,
      sourceIndex: srcIdx,
      destType: LocationType.pile,
      destIndex: piles.indexOf(pile),
      cards: cardsToAdd,
      previousPositions: prevPositions,
      revealedCard: revealed,
      scoreChange: scoreAwarded,
    ));

    _checkAutoComplete();
  }

  void attachCardToFoundation(Foundation foundation, Cards cardToAdd) {
    // Determine source for scoring
    LocationType srcType = LocationType.waste;
    int srcIdx = -1;
    int scoreAwarded = 10; // to foundation always +10

    if (wasteCards.contains(cardToAdd)) {
      srcType = LocationType.waste;
    } else {
      for (int i = 0; i < piles.length; i++) {
        if (piles[i].cards.contains(cardToAdd)) {
          srcType = LocationType.pile;
          srcIdx = i;
          break;
        }
      }
    }

    List<Cards> cardsToAdd = [];
    cardsToAdd.add(cardToAdd);
    cardsToAdd.addAll(cardToAdd.otherCards);

    final prevPositions = cardsToAdd.map((c) => c.position.clone()).toList();

    for (var card in cardsToAdd) {
      removeCardFromItsParentListHolder(card);
      card.position = Vector2(foundation.position.x, foundation.position.y);
      card.isDraggable = false;
      card.onCardDragStart = () {
        card.otherCards = [];
        bool found = false;
        for (var cardInPile in foundation.cards) {
          if (found) {
            card.otherCards.add(cardInPile);
          }
          if (cardInPile == card) {
            found = true;
          }
        }
      };
      foundation.cards.add(card);
    }

    _addScore(scoreAwarded);
    if (!gameActive) gameActive = true;
    moveCount++;
    bool revealed = _faceUpLastCardsOfPiles();

    moveHistory.add(MoveRecord(
      type: MoveType.cardMove,
      sourceType: srcType,
      sourceIndex: srcIdx,
      destType: LocationType.foundation,
      destIndex: foundations.indexOf(foundation),
      cards: cardsToAdd,
      previousPositions: prevPositions,
      revealedCard: revealed,
      scoreChange: scoreAwarded,
    ));

    _checkAutoComplete();
  }

  void removeCardFromItsParentListHolder(Cards card) {
    wasteCards.remove(card);
    for (var pile in piles) {
      pile.cards.remove(card);
    }
  }

  bool _canBeAttachedToPileBySequence(Pile nearestPile, Cards card) {
    if (nearestPile.cards.isEmpty) {
      return card.rank.value == 13; // Only Kings on empty piles
    }

    if (nearestPile.cards.last.suit.isBlack != card.suit.isBlack) {
      if (nearestPile.cards.last.rank.value - card.rank.value == 1) {
        return true;
      }
    }

    return false;
  }

  bool _canBeAttachedToFoundationBySequence(
      Foundation nearestFoundation, Cards card) {
    if (nearestFoundation.cards.isEmpty) {
      return card.rank.value == 1;
    }

    if (nearestFoundation.cards.last.suit.value == card.suit.value) {
      if (nearestFoundation.cards.last.rank.value - card.rank.value == -1) {
        return true;
      }
    }

    return false;
  }

  void _attachInitialCards() {
    List<CardDetail> cards = [];
    cards.addAll(allCards);
    cards.shuffle();

    for (int pileNumber = 0; pileNumber < piles.length; pileNumber++) {
      for (int card = 0; card <= pileNumber; card++) {
        CardDetail cardDetail = cards[0];
        Cards cardToBeAdded = _createCardsByDetail(cardDetail);
        cardToBeAdded.setFaceUp(false);
        cardToBeAdded.isDraggable = true;

        add(cardToBeAdded);

        // Direct pile attachment without scoring/undo
        _attachCardToPileInitial(piles[pileNumber], cardToBeAdded);
        cards.removeAt(0);
      }

      piles[pileNumber]
          .cards[piles[pileNumber].cards.length - 1]
          .setFaceUp(true);
    }

    _addCardsToStockContainer(cards);
  }

  /// Initial card placement (no scoring, no move history)
  void _attachCardToPileInitial(Pile pile, Cards card) {
    int fromLength = pile.cards.length;
    card.position = Vector2(
        pile.position.x, pile.position.y + (fromLength * gapInVerticalCards));
    card.isDraggable = true;
    _setupPileCardDragStart(card, pile);
    pile.cards.add(card);
  }

  Cards _createCardsByDetail(CardDetail cardDetail) {
    Cards card = Cards(cardDetail.rank, cardDetail.suit);
    card.gameRef = this;

    card.attachToPileOrFoundation = () {
      Pile? pile = canAttachToPile(card);
      if (pile != null) {
        attachCardToPile(pile, card);
        _checkIfWon();
        return;
      }
      Foundation? foundation = canAttachToFoundation(card);
      if (foundation != null) {
        attachCardToFoundation(foundation, card);
        _checkIfWon();
        return;
      }

      if (wasteCards.contains(card)) {
        if (drawThreeMode) {
          _layoutWasteCardsDrawThree();
        } else {
          card.position = positionForWasteCards();
        }
      } else {
        for (var pile in piles) {
          if (pile.cards.contains(card)) {
            attachCardToPile(pile, card);
            break;
          }
        }
      }
    };

    return card;
  }

  /// Returns true if a card was revealed
  bool _faceUpLastCardsOfPiles() {
    bool revealed = false;
    for (var pile in piles) {
      if (pile.cards.isNotEmpty && !pile.cards.last.isFaceUp) {
        pile.cards.last.setFaceUp(true);
        _addScore(5);
        revealed = true;
      }
    }
    return revealed;
  }

  void _checkIfWon() {
    for (var foundation in foundations) {
      if (foundation.cards.length != 13) {
        return;
      }
    }
    gameWon = true;
    gameActive = false;

    // Time bonus
    int timeBonus = max(0, 5000 - (elapsedTime.toInt() * 5));
    _addScore(timeBonus);

    showWonAlert();
  }

  void initiateGame() {
    allCards = [];
    stockCards = [];
    wasteCards = [];
    score = 0;
    moveCount = 0;
    elapsedTime = 0;
    gameActive = false;
    gameWon = false;
    stockCycles = 0;
    moveHistory = [];
    autoCompleting = false;
    hintSourceCard = null;
    hintTimer = 0;

    final stock = Stock()
      ..size = cardSize
      ..position = positionForStockCards();
    final waste = Waste()
      ..size = cardSize
      ..position = positionForWasteCards();
    foundations = List.generate(
      4,
      (index) => Foundation()
        ..foundationSuitIndex = index
        ..size = cardSize
        ..position =
            Vector2((index + 3) * (cardWidth + cardGap) + cardGap, cardGap),
    );

    piles = List.generate(
      7,
      (i) => Pile()
        ..pileNumber = i
        ..size = cardSize
        ..position = Vector2(
          cardGap + i * (cardWidth + cardGap),
          cardHeight + 3 * cardGap,
        ),
    );

    add(Background());
    add(stock);
    addAll(piles);
    addAll(foundations);
    add(waste);

    _addButtonToRefillStock();
    _generateCards();
    _attachInitialCards();
  }

  void showWonAlert() {
    int secs = elapsedTime.toInt();
    String timeStr =
        '${(secs ~/ 60).toString().padLeft(2, '0')}:${(secs % 60).toString().padLeft(2, '0')}';

    var sizeGameWonComponent = Vector2(350, 220);
    var alert = AlertGameWon(
      score: score,
      moves: moveCount,
      time: timeStr,
    )
      ..size = sizeGameWonComponent
      ..position = Vector2(
        size.toRect().size.width / 2 - sizeGameWonComponent.toSize().width / 2,
        size.toRect().size.height / 2 -
            sizeGameWonComponent.toSize().height / 2,
      )
      ..onTap = () {
        removeAll(children);
        initiateGame();
      };
    add(FullScreenClickableView()
      ..size = size
      ..add(alert));
  }
}

/// Icon button drawn with Flutter Icons
class _IconButton extends PositionComponent {
  final IconData icon;
  final Color color;

  _IconButton({required this.icon, required this.color});

  @override
  void render(Canvas canvas) {
    // Draw circle background
    final bgPaint = Paint()..color = const Color(0xff380c02);
    canvas.drawCircle(Offset(size.x / 2, size.y / 2), size.x / 2, bgPaint);

    // Draw icon using TextPainter
    final tp = TextPainter(textDirection: TextDirection.ltr);
    tp.text = TextSpan(
      text: String.fromCharCode(icon.codePoint),
      style: TextStyle(
        fontSize: 18,
        fontFamily: icon.fontFamily,
        package: icon.fontPackage,
        color: color,
      ),
    );
    tp.layout();
    tp.paint(
        canvas,
        Offset(
            size.x / 2 - tp.width / 2, size.y / 2 - tp.height / 2));
  }
}

class CardDetail {
  int suit = 0, rank = 0;

  CardDetail(this.rank, this.suit);

  @override
  String toString() {
    return "-${suit.toString()}-${rank.toString()}";
  }
}

Sprite cardsSprite(double x, double y, double width, double height) {
  return Sprite(
    Flame.images.fromCache('cards-sprites.png'),
    srcPosition: Vector2(x, y),
    srcSize: Vector2(width, height),
  );
}

Sprite reloadSprite(double x, double y, double width, double height) {
  return Sprite(
    Flame.images.fromCache('reload.png'),
    srcPosition: Vector2(x, y),
    srcSize: Vector2(width, height),
  );
}
