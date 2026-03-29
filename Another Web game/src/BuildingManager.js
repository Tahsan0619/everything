import * as THREE from 'three';

export const BUILDING_CONFIG = {
  buildings: {
    house_small:  { cost: 500,   income: 50,   population: 4,   label: 'Small House',  emoji: '🏠' },
    house_medium: { cost: 1200,  income: 120,  population: 8,   label: 'Medium House', emoji: '🏡' },
    house_large:  { cost: 2500,  income: 250,  population: 15,  label: 'Large House',  emoji: '🏘️' },
    house_modern: { cost: 4000,  income: 400,  population: 20,  label: 'Modern House', emoji: '🏗️' },
    shop:         { cost: 2000,  income: 200,  population: 0,   label: 'Shop',         emoji: '🏪' },
    office:       { cost: 5000,  income: 550,  population: 0,   label: 'Office',       emoji: '🏢' },
    apartment:    { cost: 8000,  income: 900,  population: 50,  label: 'Apartment',    emoji: '🏬' },
    warehouse:    { cost: 3000,  income: 300,  population: 0,   label: 'Warehouse',    emoji: '🏭' },
    factory:      { cost: 6000,  income: 700,  population: 0,   label: 'Factory',      emoji: '🏗️' }
  },
  roads: {
    road_straight:  { cost: 100, income: 0, population: 0, label: 'Road',          emoji: '🛣️' },
    road_corner:    { cost: 100, income: 0, population: 0, label: 'Road Corner',   emoji: '↩️' },
    driveway_short: { cost: 50,  income: 0, population: 0, label: 'Driveway',      emoji: '🔲' },
    driveway_long:  { cost: 80,  income: 0, population: 0, label: 'Long Driveway', emoji: '▬' }
  },
  nature: {
    tree_default: { cost: 50,  income: 0, population: 0, label: 'Oak Tree',    emoji: '🌳' },
    tree_pine:    { cost: 50,  income: 0, population: 0, label: 'Pine Tree',   emoji: '🌲' },
    tree_oak:     { cost: 70,  income: 0, population: 0, label: 'Oak Dark',    emoji: '🌲' },
    tree_fat:     { cost: 60,  income: 0, population: 0, label: 'Round Tree',  emoji: '🌳' },
    tree_tall:    { cost: 80,  income: 0, population: 0, label: 'Tall Tree',   emoji: '🌴' },
    bush_small:   { cost: 30,  income: 0, population: 0, label: 'Small Bush',  emoji: '🌿' },
    bush_large:   { cost: 50,  income: 0, population: 0, label: 'Large Bush',  emoji: '🌿' },
    rock_large:   { cost: 40,  income: 0, population: 0, label: 'Large Rock',  emoji: '🪨' },
    rock_small:   { cost: 20,  income: 0, population: 0, label: 'Small Rock',  emoji: '🪨' }
  },
  decorations: {
    fence:      { cost: 40,  income: 0, population: 0, label: 'Fence',      emoji: '🚧' },
    fence_low:  { cost: 30,  income: 0, population: 0, label: 'Low Fence',  emoji: '🚧' },
    planter:    { cost: 60,  income: 0, population: 0, label: 'Planter',    emoji: '🪴' },
    path_short: { cost: 25,  income: 0, population: 0, label: 'Stone Path', emoji: '🔲' },
    path_long:  { cost: 40,  income: 0, population: 0, label: 'Long Path',  emoji: '▬' }
  },
  vehicles: {
    car_sedan:     { cost: 200, income: 0,  population: 0, label: 'Sedan',         emoji: '🚗' },
    car_suv:       { cost: 250, income: 0,  population: 0, label: 'SUV',           emoji: '🚙' },
    car_taxi:      { cost: 200, income: 0,  population: 0, label: 'Taxi',          emoji: '🚕' },
    truck:         { cost: 300, income: 0,  population: 0, label: 'Truck',         emoji: '🚚' },
    van:           { cost: 250, income: 0,  population: 0, label: 'Van',           emoji: '🚐' },
    firetruck:     { cost: 500, income: 30, population: 0, label: 'Fire Station',  emoji: '🚒' },
    police:        { cost: 500, income: 30, population: 0, label: 'Police Car',    emoji: '🚓' },
    ambulance:     { cost: 500, income: 30, population: 0, label: 'Ambulance',     emoji: '🚑' },
    garbage_truck: { cost: 300, income: 20, population: 0, label: 'Garbage Truck', emoji: '🚛' }
  }
};

let sceneRef, gridMgr, econMgr, uiMgr, assetMapRef;

const RANDOM_ROTATIONS = [0, Math.PI / 2, Math.PI, (3 * Math.PI) / 2];

export function init(scene, gridManager, economyManager, uiManager, assetMap) {
  sceneRef = scene;
  gridMgr = gridManager;
  econMgr = economyManager;
  uiMgr = uiManager;
  assetMapRef = assetMap;
}

export function placeBuilding(row, col, typeKey, category) {
  // Check bounds
  if (!gridMgr.isInBounds(row, col)) {
    uiMgr.showMessage('Out of bounds!', '#ff6666');
    return false;
  }

  // Check occupied
  if (gridMgr.isTileOccupied(row, col)) {
    uiMgr.showMessage('Tile already occupied!', '#ff6666');
    return false;
  }

  // Get config
  const catConfig = BUILDING_CONFIG[category];
  if (!catConfig || !catConfig[typeKey]) {
    uiMgr.showMessage('Unknown building type!', '#ff6666');
    return false;
  }
  const config = catConfig[typeKey];

  // Check can afford
  if (!econMgr.canAfford(config.cost)) {
    uiMgr.showMessage(`Not enough money! Need $${config.cost}`, '#ff6666');
    return false;
  }

  // Clone model
  const assetKey = `${category}/${typeKey}`;
  if (!assetMapRef.has(assetKey)) {
    uiMgr.showMessage(`Model not found: ${assetKey}`, '#ff6666');
    return false;
  }

  const original = assetMapRef.get(assetKey);
  const clone = original.clone();

  // Enable shadows on all meshes
  clone.traverse((child) => {
    if (child.isMesh) {
      child.castShadow = true;
      child.receiveShadow = true;
    }
  });

  // Auto-scale to fit within 1.7 units
  const box = new THREE.Box3().setFromObject(clone);
  const size = new THREE.Vector3();
  box.getSize(size);
  const maxDim = Math.max(size.x, size.y, size.z);
  if (maxDim > 0) {
    const scale = 1.7 / maxDim;
    if (maxDim > 1.7) {
      clone.scale.multiplyScalar(scale);
    }
  }

  // Recompute bounding box after scaling to position correctly
  const scaledBox = new THREE.Box3().setFromObject(clone);
  const center = getTileWorldCenter(row, col);

  // Position so the bottom of the model sits at y=0
  clone.position.set(
    center.x - (scaledBox.min.x + scaledBox.max.x) / 2,
    -scaledBox.min.y,
    center.z - (scaledBox.min.z + scaledBox.max.z) / 2
  );

  // Random rotation for variety
  const randomRot = RANDOM_ROTATIONS[Math.floor(Math.random() * RANDOM_ROTATIONS.length)];
  clone.rotation.y = randomRot;

  sceneRef.add(clone);

  // Economy
  econMgr.spend(config.cost);
  if (config.income > 0) econMgr.addIncome(config.income);
  if (config.population > 0) econMgr.addPopulation(config.population);

  // Occupy tile
  gridMgr.occupyTile(row, col, typeKey, category, clone);

  uiMgr.showMessage(`Built ${config.label}! 💰 -$${config.cost}`, '#66ff88');
  return true;
}

function getTileWorldCenter(row, col) {
  return { x: col * 2 + 1, z: row * 2 + 1 };
}

export function demolishBuilding(row, col) {
  if (!gridMgr.isInBounds(row, col)) return false;
  if (!gridMgr.isTileOccupied(row, col)) {
    uiMgr.showMessage('Nothing to demolish here!', '#ff6666');
    return false;
  }

  const tileData = gridMgr.getTileData(row, col);
  const catConfig = BUILDING_CONFIG[tileData.category];
  const config = catConfig ? catConfig[tileData.type] : null;

  // Remove from scene
  if (tileData.object3d) {
    sceneRef.remove(tileData.object3d);
  }

  // Refund and adjust economy
  if (config) {
    const refundAmount = Math.floor(config.cost * 0.5);
    econMgr.refund(refundAmount);
    if (config.income > 0) econMgr.removeIncome(config.income);
    if (config.population > 0) econMgr.removePopulation(config.population);
    uiMgr.showMessage(`Demolished! Refunded $${refundAmount}`, '#ffcc44');
  } else {
    uiMgr.showMessage('Demolished!', '#ffcc44');
  }

  gridMgr.freeTile(row, col);
  return true;
}
