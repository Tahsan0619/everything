import * as THREE from 'three';

let raycaster, mouse, groundPlane;
let sceneRef, cameraRef, rendererRef, gridMgr, buildMgr, uiMgr;

export function initInput(scene, camera, renderer, gridManager, buildingManager, uiManager) {
  sceneRef = scene;
  cameraRef = camera;
  rendererRef = renderer;
  gridMgr = gridManager;
  buildMgr = buildingManager;
  uiMgr = uiManager;

  raycaster = new THREE.Raycaster();
  mouse = new THREE.Vector2();

  // Invisible ground plane for raycasting
  const planeGeo = new THREE.PlaneGeometry(44, 44);
  const planeMat = new THREE.MeshBasicMaterial({ visible: false });
  groundPlane = new THREE.Mesh(planeGeo, planeMat);
  groundPlane.rotation.x = -Math.PI / 2;
  groundPlane.position.set(20, 0, 20);
  scene.add(groundPlane);

  // Mouse move — hover highlight
  renderer.domElement.addEventListener('mousemove', onMouseMove);

  // Click — place or demolish
  renderer.domElement.addEventListener('click', onClick);

  // Right click — deselect
  renderer.domElement.addEventListener('contextmenu', onRightClick);
}

function isOverUI(event) {
  const el = document.elementFromPoint(event.clientX, event.clientY);
  if (!el) return false;
  return !!el.closest('#ui-overlay');
}

function getWorldPosFromMouse(event) {
  const rect = rendererRef.domElement.getBoundingClientRect();
  mouse.x = ((event.clientX - rect.left) / rect.width) * 2 - 1;
  mouse.y = -((event.clientY - rect.top) / rect.height) * 2 + 1;

  raycaster.setFromCamera(mouse, cameraRef);
  const intersects = raycaster.intersectObject(groundPlane);
  if (intersects.length > 0) {
    return intersects[0].point;
  }
  return null;
}

function onMouseMove(event) {
  if (isOverUI(event)) {
    gridMgr.hideHover();
    return;
  }

  const worldPos = getWorldPosFromMouse(event);
  if (!worldPos) {
    gridMgr.hideHover();
    return;
  }

  const tile = gridMgr.getTileFromWorldPos(worldPos.x, worldPos.z);
  if (tile) {
    gridMgr.showHover(tile.row, tile.col);
  } else {
    gridMgr.hideHover();
  }
}

function onClick(event) {
  if (isOverUI(event)) return;

  const worldPos = getWorldPosFromMouse(event);
  if (!worldPos) return;

  const tile = gridMgr.getTileFromWorldPos(worldPos.x, worldPos.z);
  if (!tile) return;

  if (uiMgr.isDemolish()) {
    buildMgr.demolishBuilding(tile.row, tile.col);
    return;
  }

  const type = uiMgr.getSelectedType();
  const category = uiMgr.getSelectedCategory();
  if (type && category) {
    buildMgr.placeBuilding(tile.row, tile.col, type, category);
  }
}

function onRightClick(event) {
  event.preventDefault();
  uiMgr.clearSelection();
}
