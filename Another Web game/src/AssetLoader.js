import * as THREE from 'three';
import { GLTFLoader } from 'three/addons/loaders/GLTFLoader.js';

const MODEL_MANIFEST = {
  buildings: [
    'house_small', 'house_medium', 'house_large', 'house_modern',
    'shop', 'office', 'apartment', 'warehouse', 'factory'
  ],
  roads: [
    'road_straight', 'road_corner', 'driveway_short', 'driveway_long'
  ],
  nature: [
    'tree_default', 'tree_pine', 'tree_oak', 'tree_fat', 'tree_tall',
    'bush_small', 'bush_large', 'rock_large', 'rock_small'
  ],
  decorations: [
    'fence', 'fence_low', 'planter', 'path_short', 'path_long'
  ],
  vehicles: [
    'car_sedan', 'car_suv', 'car_taxi', 'truck', 'van',
    'firetruck', 'police', 'ambulance', 'garbage_truck'
  ]
};

export async function loadAllAssets() {
  const loader = new GLTFLoader();
  const textureLoader = new THREE.TextureLoader();
  const assetMap = new Map();
  const entries = [];

  // Load the shared colormap texture atlas
  const colormap = await new Promise((resolve, reject) => {
    textureLoader.load(
      '/assets/models/textures/colormap.png',
      (tex) => {
        tex.flipY = false;               // glTF convention: don't flip
        tex.colorSpace = THREE.SRGBColorSpace;
        tex.magFilter = THREE.NearestFilter;
        tex.minFilter = THREE.NearestFilter;
        console.log('[AssetLoader] colormap.png loaded');
        resolve(tex);
      },
      undefined,
      (err) => {
        console.warn('[AssetLoader] Failed to load colormap.png', err);
        resolve(null);
      }
    );
  });

  for (const [category, names] of Object.entries(MODEL_MANIFEST)) {
    for (const name of names) {
      entries.push({ category, name, path: `/assets/models/${category}/${name}.glb` });
    }
  }

  const total = entries.length;
  let loaded = 0;

  const promises = entries.map(({ category, name, path }) => {
    return new Promise((resolve) => {
      loader.load(
        path,
        (gltf) => {
          const key = `${category}/${name}`;

          // Apply the shared colormap texture to every mesh
          if (colormap) {
            gltf.scene.traverse((child) => {
              if (child.isMesh) {
                // Replace material with one that uses the colormap
                child.material = new THREE.MeshLambertMaterial({
                  map: colormap,
                });
              }
            });
          }

          assetMap.set(key, gltf.scene);
          loaded++;
          const pct = Math.round((loaded / total) * 100);
          console.log(`[AssetLoader] ${pct}% — Loaded ${key}`);
          resolve();
        },
        undefined,
        (err) => {
          loaded++;
          console.warn(`[AssetLoader] Failed to load ${category}/${name}: ${err.message || err}`);
          resolve();
        }
      );
    });
  });

  await Promise.all(promises);
  console.log(`[AssetLoader] Done. ${assetMap.size}/${total} models loaded.`);
  return assetMap;
}
