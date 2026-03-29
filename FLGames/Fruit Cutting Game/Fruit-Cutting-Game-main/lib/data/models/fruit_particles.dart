import 'package:flutter/material.dart';
import 'package:fruit_cutting_game/core/configs/assets/app_images.dart';

class FruitParticles {
  static Color getFruitColor(String image) {
    switch (image) {
      case AppImages.apple:
        return const Color(0xFFE53935);
      case AppImages.banana:
        return const Color(0xFFFFEB3B);
      case AppImages.cherry:
        return const Color(0xFF880E4F);
      case AppImages.kiwi:
        return const Color(0xFF4CAF50);
      case AppImages.orange:
        return const Color(0xFFFF9800);
      case AppImages.peach:
        return const Color(0xFFFFCCBC);
      case AppImages.pineapple:
        return const Color(0xFFFFC107);
      case AppImages.watermelon:
        return const Color(0xFF2E7D32);
      default:
        return Colors.white;
    }
  }

  static Color getSecondaryColor(String image) {
    switch (image) {
      case AppImages.apple:
        return const Color(0xFF8BC34A);
      case AppImages.banana:
        return const Color(0xFFFFF9C4);
      case AppImages.cherry:
        return const Color(0xFFD32F2F);
      case AppImages.kiwi:
        return const Color(0xFF1B5E20);
      case AppImages.orange:
        return const Color(0xFFFFCC02);
      case AppImages.peach:
        return const Color(0xFFFF8A65);
      case AppImages.pineapple:
        return const Color(0xFFFFE082);
      case AppImages.watermelon:
        return const Color(0xFFEF5350);
      default:
        return Colors.grey;
    }
  }
}
