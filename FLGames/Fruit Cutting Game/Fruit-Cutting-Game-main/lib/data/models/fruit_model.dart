/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'package:flutter/material.dart';

enum PowerUpType { none, freeze, scoreBurst, shield }

class FruitModel {
  String image;
  Color color;
  bool isBomb;
  int basePoints;
  double sizeMultiplier;
  bool isPowerUp;
  PowerUpType powerUpType;

  FruitModel({
    required this.image,
    this.color = Colors.transparent,
    this.isBomb = false,
    this.basePoints = 1,
    this.sizeMultiplier = 1.0,
    this.isPowerUp = false,
    this.powerUpType = PowerUpType.none,
  });

  FruitModel copyWith({
    bool? isPowerUp,
    PowerUpType? powerUpType,
  }) {
    return FruitModel(
      image: image,
      color: color,
      isBomb: isBomb,
      basePoints: basePoints,
      sizeMultiplier: sizeMultiplier,
      isPowerUp: isPowerUp ?? this.isPowerUp,
      powerUpType: powerUpType ?? this.powerUpType,
    );
  }
}
