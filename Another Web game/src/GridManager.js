import * as THREE from 'three';

const GRID_ROWS = 20;
const GRID_COLS = 20;
const TILE_SIZE = 2;

let grid = [];
let gridHelper;
let hoverPlane;
let parentScene;

export function init(scene) {
  parentScene = scene;

  // Initialize grid data
  grid = [];
  for (let r = 0; r < GRID_ROWS; r++) {
    grid[r] = [];
    for (let c = 0; c < GRID_COLS; c++) {
      grid[r][c] = { occupied: false, type: null, category: null, object3d: null };
    }
  }

  // Grid visual helper
  gridHelper = new THREE.GridHelper(40, 20, 0xffffff, 0xffffff);
  gridHelper.position.set(20, 0.02, 20);
  gridHelper.material.opacity = 0.25;
  gridHelper.material.transparent = true;
  scene.add(gridHelper);

  // Hover highlight
  const hoverGeo = new THREE.PlaneGeometry(1.85, 1.85);
  const hoverMat = new THREE.MeshBasicMaterial({
    color: 0xffff00,
    transparent: true,
    opacity: 0.35,
    side: THREE.DoubleSide
  });
  hoverPlane = new THREE.Mesh(hoverGeo, hoverMat);
  hoverPlane.rotation.x = -Math.PI / 2;
  hoverPlane.position.y = 0.03;
  hoverPlane.visible = false;
  scene.add(hoverPlane);
}

export function getTileFromWorldPos(x, z) {
  const col = Math.floor(x / TILE_SIZE);
  const row = Math.floor(z / TILE_SIZE);
  if (!isInBounds(row, col)) return null;
  return { row, col };
}

export function isInBounds(row, col) {
  return row >= 0 && row < GRID_ROWS && col >= 0 && col < GRID_COLS;
}

export function isTileOccupied(row, col) {
  if (!isInBounds(row, col)) return true;
  return grid[row][col].occupied;
}

export function occupyTile(row, col, type, category, object3d) {
  if (!isInBounds(row, col)) return;
  grid[row][col] = { occupied: true, type, category, object3d };
}

export function freeTile(row, col) {
  if (!isInBounds(row, col)) return null;
  const obj = grid[row][col].object3d;
  grid[row][col] = { occupied: false, type: null, category: null, object3d: null };
  return obj;
}

export function getTileWorldCenter(row, col) {
  return new THREE.Vector3(col * TILE_SIZE + 1, 0, row * TILE_SIZE + 1);
}

export function showHover(row, col) {
  if (!isInBounds(row, col)) {
    hoverPlane.visible = false;
    return;
  }
  const center = getTileWorldCenter(row, col);
  hoverPlane.position.set(center.x, 0.03, center.z);
  hoverPlane.visible = true;

  // Color red if occupied, yellow if free
  if (grid[row][col].occupied) {
    hoverPlane.material.color.setHex(0xff4444);
  } else {
    hoverPlane.material.color.setHex(0xffff00);
  }
}

export function hideHover() {
  hoverPlane.visible = false;
}

export function getOccupiedCount() {
  let count = 0;
  for (let r = 0; r < GRID_ROWS; r++) {
    for (let c = 0; c < GRID_COLS; c++) {
      if (grid[r][c].occupied) count++;
    }
  }
  return count;
}

export function getTileData(row, col) {
  if (!isInBounds(row, col)) return null;
  return grid[row][col];
}
