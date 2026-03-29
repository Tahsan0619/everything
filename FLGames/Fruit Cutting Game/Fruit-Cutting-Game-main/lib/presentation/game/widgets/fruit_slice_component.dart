/*
 * @ Author: Tahsan <https://github.com/tahsan0619>
 * @ Created: 2024-12-09 13:15:47
 * @ Message: Built with Tahsan
 */

import 'package:flame/components.dart';
import 'package:flame/particles.dart';
import 'package:flutter/material.dart';
import 'package:fruit_cutting_game/data/models/fruit_particles.dart';
import 'dart:math';

class FruitSliceComponent extends ParticleSystemComponent {
  FruitSliceComponent(Vector2 position, [String? fruitImage])
      : super(
          particle: Particle.generate(
            count: 15,
            lifespan: 0.5,
            generator: (i) {
              final random = Random();

              final primary = fruitImage != null
                  ? FruitParticles.getFruitColor(fruitImage)
                  : Colors.orange;
              final secondary = fruitImage != null
                  ? FruitParticles.getSecondaryColor(fruitImage)
                  : Colors.red;

              final colors = [primary, secondary, Colors.white];

              return AcceleratedParticle(
                acceleration: Vector2(
                  (random.nextDouble() - 0.5) * 30,
                  (random.nextDouble() - 0.5) * 30,
                ),
                speed: Vector2(
                  (random.nextDouble() - 0.5) * 60,
                  (random.nextDouble() - 0.5) * 60,
                ),
                position: position,
                child: CircleParticle(
                  radius: 1 + random.nextDouble() * 3,
                  paint: Paint()
                    ..color = colors[random.nextInt(colors.length)],
                ),
              );
            },
          ),
        );
}
