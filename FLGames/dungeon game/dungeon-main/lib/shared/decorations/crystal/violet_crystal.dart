import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/decorations/crystal/crystal.dart';
import 'package:dungeon_world/shared/others/models/portfolio_model.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/crystal_sprite_sheet.dart';
import 'package:flutter/material.dart';

class VioletCrystal extends Crystal {

  VioletCrystal({
    required Vector2 position,
    ProjectModel? project,
  }) : super(
    project: project,
    position: position,
    sprite: CrystalSpriteSheet.violet,
    crystalType: 'violet',
    color: Colors.pinkAccent.withOpacity(0.4),
  );

}
