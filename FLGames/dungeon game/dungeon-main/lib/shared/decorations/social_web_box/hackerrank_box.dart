import 'package:bonfire/bonfire.dart';
import 'package:dungeon_world/shared/decorations/crystal/crystal.dart';
import 'package:dungeon_world/shared/decorations/social_web_box/social_web_box.dart';
import 'package:dungeon_world/shared/others/models/portfolio_model.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/crystal_sprite_sheet.dart';
import 'package:flutter/material.dart';
import 'package:dungeon_world/shared/others/sprite_sheets/social_box_sprite_sheet.dart';

class HackerRankBox extends SocialWebBox {

  HackerRankBox({
    required Vector2 position,
    ProjectModel? project,
  }) : super(
    project: project,
    position: position,
    sprite: SocialBoxSpriteSheet.hackerrank,
    color: Colors.greenAccent.withOpacity(0.4),
  );

}
